package com.example.block.custom;

import com.example.block.ModBlocks;
import com.example.worldgen.dimension.ModDimensions;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Portal;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

// Realizē dimensijas portāla darbību un pārvietošanos starp dimensijām.
public class FrozenPortalBlock extends Block implements Portal {

    // Definē portāla horizontālo orientāciju.
    public static final EnumProperty<Direction.Axis> AXIS = BlockStateProperties.HORIZONTAL_AXIS;

    // Definē portāla bloka formu atkarībā no tā orientācijas.
    private static final VoxelShape X_SHAPE = Block.box(0, 0, 7, 16, 16, 9);
    private static final VoxelShape Z_SHAPE = Block.box(7, 0, 0, 9, 16, 16);

    public FrozenPortalBlock(Properties properties) {
        super(properties);

        // Nosaka portāla noklusējuma orientāciju X ass virzienā.
        this.registerDefaultState(this.stateDefinition.any().setValue(AXIS, Direction.Axis.X)
        );

    }


    // Pievieno portāla orientācijas īpašību bloka stāvoklim.
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AXIS);
    }


    // Nosaka pārvietošanās gaidīšanas laiku portālā – 80 spēles taktis (4 sekundes).
    @Override
    public int getPortalTransitionTime(ServerLevel level, Entity entity) {
        return 80;
    }


    // Atgriež portāla bloka formu atbilstoši tā orientācijai.
    @Override
    protected VoxelShape getShape(
            BlockState state,
            BlockGetter level,
            BlockPos pos,
            CollisionContext context
    ) {
        if (state.getValue(AXIS) == Direction.Axis.X) {
            return X_SHAPE;
        } else {
            return Z_SHAPE;
        }
    }

    // Apstrādā būtnes atrašanos portālā.
    @Override
    protected void entityInside(
            BlockState state,
            Level level,
            BlockPos pos,
            Entity entity,
            InsideBlockEffectApplier effectApplier,
            boolean isPrecise
    ) {

        // Pārbauda, vai būtne var izmantot portālu.
        if (!entity.canUsePortal(false)) {
            return;
        }

        // Reģistrē būtnes atrašanos portālā.
        entity.setAsInsidePortal(this, pos);


        // Nodrošina daļiņu un skaņas efektu apstrādi servera pusē.
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }

        // Izveido sniegpārslu daļiņas ap būtni.
        if (serverLevel.getRandom().nextFloat() < 0.35F) {
            serverLevel.sendParticles(
                    ParticleTypes.SNOWFLAKE,
                    entity.getX(),
                    entity.getY() + entity.getBbHeight() / 2,
                    entity.getZ(),
                    5,
                    0.4,
                    0.7,
                    0.4,
                    0.02
            );
        }

        // Atskaņo portāla skaņu.
        if (serverLevel.getRandom().nextFloat() < 0.05F) {
            serverLevel.playSound(
                    null,
                    entity.blockPosition(),
                    SoundEvents.BEACON_AMBIENT,
                    SoundSource.BLOCKS,
                    0.4F,
                    1.5F
            );
        }
    }

    // Nosaka mērķa dimensiju un pārvietošanās galamērķi.
    @Override
    public @Nullable TeleportTransition getPortalDestination(
            ServerLevel currentLevel,
            Entity entity,
            BlockPos portalEntryPos
    ) {

        // Pārbauda, vai būtne atrodas sasalušajā dimensijā.
        boolean inFrozen = currentLevel.dimension() == ModDimensions.FROZEN_LEVEL_KEY;

        ServerLevel targetLevel;

        // Nosaka mērķa dimensiju atkarībā no pašreizējās dimensijas.
        if (inFrozen) {
            targetLevel = currentLevel.getServer().getLevel(Level.OVERWORLD);
        } else {
            targetLevel = currentLevel.getServer().getLevel(ModDimensions.FROZEN_LEVEL_KEY);
        }

        // Pārbauda, vai mērķa dimensija ir pieejama.
        if (targetLevel == null) {
            return null;
        }


        // Meklē esošu portālu mērķa dimensijā būtnes koordinātu tuvumā.
        BlockPos targetPos = entity.blockPosition();
        BlockPos portalPos = findPortal(targetLevel, targetPos);

        // Ja portāls nav atrasts, izveido jaunu portālu virs pasaules virsmas.
        if (portalPos == null) {

            BlockPos surfacePos = targetLevel.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, targetPos);

            BlockPos origin = surfacePos.above();

            portalPos = FrozenPortalIgnition.createPortal(targetLevel, origin);
        }

        // Nosaka būtnes pārvietošanās galamērķa koordinātas.
        Vec3 destination = Vec3.atBottomCenterOf(portalPos);


        // Izveido pārvietošanās datus, saglabājot būtnes skatiena virzienu.
        return new TeleportTransition(
                targetLevel,
                destination,
                Vec3.ZERO,
                entity.getYRot(),
                entity.getXRot(),
                Relative.DELTA,
                TeleportTransition.PLAY_PORTAL_SOUND
        );
    }


    // Meklē esošu portālu norādītās pozīcijas tuvumā.
    public static BlockPos findPortal(ServerLevel level, BlockPos center) {
        return FrozenPortalLogic.findPortal(
                center,
                pos -> level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, pos),
                pos -> level.getBlockState(pos).is(ModBlocks.FROZEN_PORTAL)
        );
    }

    // Izolēta portāla meklēšanas loģika vienībtestēšanai bez servera.
    public static class FrozenPortalLogic {
        public static BlockPos findPortal(
                BlockPos center,
                java.util.function.Function<BlockPos, BlockPos> getSurface,
                java.util.function.Predicate<BlockPos> isPortal
        ) {
            // Pārbauda 33x33 bloku apgabalu horizontālā plaknē.
            for (int x = -16; x <= 16; x++) {
                for (int z = -16; z <= 16; z++) {

                    // Nosaka pasaules virsmas augstumu attiecīgajā pozīcijā.
                    BlockPos surface = getSurface.apply(center.offset(x, 0, z));

                    // Pārbauda blokus 8 blokus virs un zem virsmas.
                    for (int y = -8; y <= 8; y++) {

                        BlockPos check = surface.above(y);

                        // Ja portāla bloks ir atrasts, atgriež tā pozīciju.
                        if (isPortal.test(check)) {
                            return check;
                        }
                    }
                }
            }

            // Ja portāls nav atrasts, atgriež null.
            return null;
        }
    }

}


