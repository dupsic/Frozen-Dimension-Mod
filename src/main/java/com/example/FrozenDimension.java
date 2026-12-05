package com.example;

import com.example.block.ModBlocks;
import com.example.block.custom.FrozenPortalIgnition;
import com.example.creativemodetab.ModCreativeModeTab;
import com.example.entity.ModEntities;
import com.example.entity.custom.FrozenZombieEntity;
import com.example.item.ModItems;
import com.example.item.custom.*;
import com.example.registries.ModFlammableBlocks;
import com.example.registries.ModFuels;
import com.example.registries.ModStrippedableBlocks;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.registry.TillableBlockRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Paplašinājuma galvenā inicializācijas klase
public class FrozenDimension implements ModInitializer {

	public static final String MOD_ID = "frozen-dimension";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	// Inicializē paplašinājuma komponentus
	@Override
	public void onInitialize() {

		// Reģistrē paplašinājuma priekšmetus un blokus
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();

		// Reģistrē burvju rīku spējas
		CryonitePickaxe.register();
		CryoniteShovel.register();
		CryoniteAxe.register();
		CryoniteHoe.register();
		CryoniteStaff.register();

		// Reģistrē radošā režīma cilni
		ModCreativeModeTab.registerModCreativeModeTabs();

		// Reģistrē kurināmā, uzliesmojamības un mizošanas īpašības.
		ModFuels.registerFuels();
		ModFlammableBlocks.registerFlammableBlocks();
		ModStrippedableBlocks.registerStrippableBlocks();

		// Reģistrē radījumus un to atribūtus.
		ModEntities.registerModEntities();
		FabricDefaultAttributeRegistry.register(
				ModEntities.FROZENZOMBIE,
				FrozenZombieEntity.createAttributes());





		// Nodrošina sasalušās zāles un augsnes kaplēšanas iespēju, ja virs bloka atrodas gaiss.
		TillableBlockRegistry.register(
				ModBlocks.FROZEN_GRASS,
				HoeItem::onlyIfAirAbove,
				Blocks.FARMLAND.defaultBlockState()
		);

		TillableBlockRegistry.register(
				ModBlocks.FROZEN_DIRT,
				HoeItem::onlyIfAirAbove,
				Blocks.FARMLAND.defaultBlockState()
		);


		// Reģistrē portāla aktivizēšanas notikuma apstrādi.
		UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {

			// Pārbauda, vai darbība tiek veikta servera pusē.
			if (world.isClientSide()) {
				return InteractionResult.PASS;
			}

			// Pārbauda, vai spēlētājs izmanto šķiltavas.
			if (!player.getItemInHand(hand).is(Items.FLINT_AND_STEEL)) {
				return InteractionResult.PASS;
			}

			if (!(world instanceof ServerLevel serverLevel)) {
				return InteractionResult.PASS;
			}


			// Nosaka blakus esošā bloka pozīciju atbilstoši izvēlētajai bloka skaldnei.
			BlockPos targetPos = hitResult.getBlockPos().relative(hitResult.getDirection());

			// Meģina aktivizēt portālu.
			if (FrozenPortalIgnition.tryActivate(serverLevel, targetPos)) {
				return InteractionResult.SUCCESS;
			}

			return InteractionResult.PASS;
		});

	}

	// Izveido identifikatoru, izmantojot paplašinājuma identifikatoru un norādīto ceļu.
	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
