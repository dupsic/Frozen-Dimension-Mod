package com.example.item.custom;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.*;

import java.util.*;

import static com.example.item.custom.CryoniteStaff.CryoniteStaffLogic.shouldRemoveIce;

// Realizē Cryonite zizļa spējas un režīmu pārslēgšanu.
public class CryoniteStaff extends Item {

    public CryoniteStaff(Properties properties) {
        super(properties);
    }

    // Saglabā katra spēlētāja aktīvo zizļa režīmu.
    private static final Map<UUID, Integer> playerModes = new HashMap<>();
    // Ledus sienas pastāvēšanas ilgums – 100 taktis (5 sekundes).
    private static final int ICE_DURATION = 100;
    // Sniega lāzera maksimālais darbības attālums blokos.
    private static final double RANGE = 32.0;
    // Sniega lāzera sitiena stiprums.
    private static final float DAMAGE = 10.0F;
    // Sniega lāzera sitiena stipruma rādiuss blokos.
    private static final double SPLASH_RADIUS = 3.0;
    // Spēju atdzišanas laiks – 60 taktis (3 sekundes).
    private static final int COOLDOWN = 60;


    // Saglabā ledus bloka dimensiju, pozīciju un noņemšanas laiku.
    private record IceTask(
            ServerLevel level,
            BlockPos pos,
            long removeAt
    ) {}

    // Saglabā izveidoto ledus bloku sarakstu.
    private static final List<IceTask> iceTasks = new ArrayList<>();


    // Reģistrē ledus sienas automātiskās izzušanas funkciju.
    public static void register() {

        ServerTickEvents.END_SERVER_TICK.register(server -> {


            // Katrā servera taktī pārbauda izveidotos ledus blokus.
            iceTasks.removeIf(task -> {

                // Pārbauda, vai ir beidzies ledus bloka pastāvēšanas ilgums.
                if (!shouldRemoveIce(task.level().getGameTime(), task.removeAt())) {
                    return false;
                }

                // Noņem bloku, ja norādītajā pozīcijā joprojām atrodas ledus.
                if (task.level().getBlockState(task.pos()).is(Blocks.ICE)) {
                    task.level().removeBlock(task.pos(), false);
                }

                return true;
            });
        });
    }

    // Izolētu loģika vienībtestēšanai.
    public class CryoniteStaffLogic {

        // Pārbauda, vai ledus bloki ir jānoņem.
        public static boolean shouldRemoveIce(long currentTime, long removeAt) {
            return currentTime >= removeAt;
        }

        // Aprēķina nākamo zizļa režīmu.
        public static int nextMode(int currentMode, int modeCount) {
            return (currentMode + 1) % modeCount;
        }
    }


    // Apstrādā zizļa izmantošanu un aktivizē izvēlēto spēju.
    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        // Nodrošina spēju izpildi tikai servera pusē.
        if (!(level instanceof ServerLevel serverLevel)) {
            return InteractionResult.SUCCESS;
        }

        // Pārbauda, vai spējas atdzišanas laiks ir beidzies.
        if (player.getCooldowns().isOnCooldown(stack)) {
            return InteractionResult.FAIL;
        }


        UUID playerId = player.getUUID();

        // Nosaka ledus sienas mērķa bloku līdz 6 bloku attālumam.
        BlockHitResult hit = (BlockHitResult) player.pick(6, 0.0F, false);
        BlockPos pos = hit.getBlockPos();

        // Iegūst spēlētāja aktīvo zizļa režīmu.
        int mode = playerModes.getOrDefault(playerId, 0);


        // Pārslēdz zizļa režīmu, ja spēlētājs tur nospiestu Shift taustiņu.
        if (player.isShiftKeyDown()) {

            mode = CryoniteStaffLogic.nextMode(mode, 2);
            playerModes.put(playerId, mode);

            // Informē spēlētāju par izvēlēto režīmu.
            if (mode == 0) player.sendSystemMessage(Component.literal("Mode: Ice Wall"));
            if (mode == 1) player.sendSystemMessage(Component.literal("Mode: Snow Laser"));

            return InteractionResult.SUCCESS;
        }

        // Izpilda izvēlētā režīma spēju.
        switch (mode) {
            case 0 -> {

                // Pārbauda, vai spēlētājs ir norādījis mērķa bloku.
                if (hit.getType() == HitResult.Type.MISS) {
                    return InteractionResult.FAIL;
                }

                // Izveido ledus sienu.
                iceWall(serverLevel, player, pos);
                level.playSound(
                        null,
                        player.getX(),
                        player.getY(),
                        player.getZ(),
                        SoundEvents.GLASS_PLACE,
                        SoundSource.PLAYERS,
                        1.0F,
                        0.8F
                );
                player.getCooldowns().addCooldown(stack, COOLDOWN);

            }
            case 1 -> {

                // Nosaka sniega lāzera sākuma un beigu pozīciju.
                Vec3 start = player.getEyePosition();
                Vec3 end = findLaserEnd(serverLevel, player, start);

                // Attēlo sniega lāzera daļiņu efektus.
                spawnParticles(serverLevel, start, end);

                level.playSound(
                        null,
                        player.getX(),
                        player.getY(),
                        player.getZ(),
                        SoundEvents.GLASS_BREAK,
                        SoundSource.PLAYERS,
                        1.0F,
                        0.8F
                );
                player.getCooldowns().addCooldown(stack, COOLDOWN);

            }

        }

        return InteractionResult.SUCCESS;
    }

    // Izveido ledus sienu 5x5 bloku apgabalā.
    private static void iceWall(ServerLevel level, Player player, BlockPos pos) {
        Direction wallDirection;

        // Aprēķina attālumu starp spēlētāju un mērķa bloku X un Z asīs.
        double dx = pos.getX() + 0.5 - player.getX();
        double dz = pos.getZ() + 0.5 - player.getZ();

        // Nosaka ledus sienas orientāciju atkarībā no spēlētāja pozīcijas.
        if (Math.abs(dx) > Math.abs(dz)) {

            if (dx > 0) {
                wallDirection = Direction.EAST;
            } else {
                wallDirection = Direction.WEST;
            }

        } else {

            if (dz > 0) {
                wallDirection = Direction.SOUTH;
            } else {
                wallDirection = Direction.NORTH;
            }
        }

        // Pārbauda visas pozīcijas 5x5 bloku apgabalā.
        for (int x = -2; x <= 2; x++) {
            for (int y = -2; y <= 2; y++) {

                BlockPos target = getTargetPos(pos, wallDirection, x, y);

                // Izlaiž pozīcijas, kurās jau atrodas bloki.
                if (!level.getBlockState(target).isAir()) {
                    continue;
                }

                // Izveido ledus bloku un saglabā tā noņemšanas laiku.
                level.setBlockAndUpdate(target, Blocks.ICE.defaultBlockState());

                iceTasks.add(new IceTask(level, target.immutable(), level.getGameTime() + ICE_DURATION));
            }
        }
    }

    // Aprēķina ledus bloka pozīciju atkarībā no sienas orientācijas.
    private static BlockPos getTargetPos(BlockPos pos, Direction face, int x, int y) {

        return switch (face.getAxis()) {
            case X -> pos.offset(0, y+2, x);
            case Z -> pos.offset(x, y+2, 0);
            case Y -> pos.offset(x, y+2, 0);
        };
    }

    // Nosaka sniega lāzera beigu pozīciju un apstrādā mērķi.
    private Vec3 findLaserEnd(ServerLevel level, Player player, Vec3 start) {

        // Aprēķina lāzera virzienu un maksimālo beigu pozīciju.
        Vec3 direction = player.getLookAngle();
        Vec3 end = start.add(direction.scale(RANGE));


        // Pārbauda, vai lāzera ceļā atrodas bloks.
        BlockHitResult blockHit = level.clip(new ClipContext(start, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));

        // Saīsina lāzera darbības attālumu līdz šķērslim.
        if (blockHit.getType() != HitResult.Type.MISS) {
            end = blockHit.getLocation();
        }

        // Nosaka radījumu meklēšanas apgabalu lāzera ceļā.
        Vec3 ray = end.subtract(start);
        AABB searchBox = player.getBoundingBox().expandTowards(ray).inflate(1.0);

        // Meklē dzīvu būtni lāzera ceļā.
        EntityHitResult entityHit = ProjectileUtil.getEntityHitResult(
                level,
                player,
                start,
                end,
                searchBox,
                entity -> entity instanceof LivingEntity && entity != player && entity.isPickable(), 0.3F);

        // Trāpījuma gadījumā nodara bojājumus mērķim un apkārtējām būtnēm.
        if (entityHit != null) {

            Entity target = entityHit.getEntity();

            applyDamage(level, target);
            applySplashDamage(level, player, target);

            end = entityHit.getLocation();
        }

        return end;
    }

    // Nodara bojājumus lāzera mērķim.
    private void applyDamage(ServerLevel level, Entity target) {

        target.hurtServer(level, level.damageSources().magic(), DAMAGE);

        // Piemēro II līmeņa palēnināšanas efektu uz 3 sekundēm.
        if (target instanceof LivingEntity livingTarget) {
            livingTarget.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 60, 1));
        }
    }

    // Nodara apgabala bojājumus būtnēm mērķa tuvumā.
    private void applySplashDamage(ServerLevel level, Player player, Entity hitTarget) {

        // Nosaka apgabala centru un bojājumu rādiusu.
        Vec3 center = hitTarget.position();
        AABB area = hitTarget.getBoundingBox().inflate(SPLASH_RADIUS);

        // Meklē tuvumā esošās būtnes, izslēdzot spēlētāju un tiešo mērķi.
        for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class, area)) {

            if (target == player) {
                continue;
            }

            if (target == hitTarget) {
                continue;
            }


            // Izlaiž būtnes, kas atrodas ārpus bojājumu rādiusa.
            if (target.distanceToSqr(center) > SPLASH_RADIUS * SPLASH_RADIUS) {
                continue;
            }

            // Nodara bojājumus un piemēro II līmeņa palēnināšanas efektu uz 3 sekundēm.
            target.hurtServer(level, level.damageSources().magic(), DAMAGE);
            target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 60, 0));
        }
    }

    // Attēlo sniega lāzeru, izmantojot sniegpārslu daļiņas.
    private void spawnParticles(ServerLevel level, Vec3 start, Vec3 end) {

        // Aprēķina lāzera garumu.
        Vec3 beam = end.subtract(start);
        double length = beam.length();

        // Pārtrauc daļiņu ģenerēšanu, ja lāzera garums ir nulle.
        if (length == 0) {
            return;
        }

        Vec3 direction = beam.normalize();

        // Ģenerē sniegpārslu daļiņas ik pēc 0,5 blokiem visā lāzera garumā.
        for (double distance = 0; distance < length; distance += 0.5) {

            Vec3 point = start.add(direction.scale(distance));

            level.sendParticles(
                    ParticleTypes.SNOWFLAKE,
                    point.x,
                    point.y,
                    point.z,
                    10,
                    0.05,
                    0.05,
                    0.05,
                    0.001
            );
        }
    }


}


