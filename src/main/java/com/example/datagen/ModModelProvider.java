package com.example.datagen;

import com.example.block.ModBlocks;
import com.example.block.custom.FrozenBerriesBlock;
import com.example.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import static net.minecraft.client.data.models.BlockModelGenerators.plainVariant;


// Nodrošina paplašinājuma bloku un priekšmetu modeļu ģenerēšanu.
public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }



    // Ģenerē bloku modeļus un to stāvokļu definīcijas.
    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {

        // Ģenerē rūdu, akmens un resursu bloku kubveida modeļus.
        blockModelGenerators.createTrivialCube(ModBlocks.CRYONITE_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.DARK_BLUE_STONE);
        blockModelGenerators.createTrivialCube(ModBlocks.LIGHT_BLUE_STONE);
        blockModelGenerators.createTrivialCube(ModBlocks.FROZEN_DIRT);
        blockModelGenerators.createTrivialCube(ModBlocks.CRYONITE_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.FROZEN_REDSTONE_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.FROZEN_LAPIS_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.FROZEN_IRON_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.FROZEN_GOLD_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.FROZEN_EMERALD_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.FROZEN_DIAMOND_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.FROZEN_COPPER_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.FROZEN_COAL_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.RAW_CRYONITE_BLOCK);


        // Ģenerē sasalušās zāles bloka modeli.
        blockModelGenerators.createTrivialBlock(ModBlocks.FROZEN_GRASS, TexturedModel.CUBE_TOP_BOTTOM);

        // Ģenerē sasalušo ogu krūma modeļus četrām augšanas stadijām.
        blockModelGenerators.createCrossBlock(ModBlocks.FROZEN_BERRIES_BUSH, BlockModelGenerators.PlantType.NOT_TINTED, FrozenBerriesBlock.AGE, 0,1,2,3);


        // Ģenerē Icebloom koka bloku, lapu un stādu modeļus.
        blockModelGenerators.woodProvider(ModBlocks.ICEBLOOM_LOG).log(ModBlocks.ICEBLOOM_LOG).wood(ModBlocks.ICEBLOOM_WOOD);
        blockModelGenerators.woodProvider(ModBlocks.STRIPPED_ICEBLOOM_LOG).log(ModBlocks.STRIPPED_ICEBLOOM_LOG).wood(ModBlocks.STRIPPED_ICEBLOOM_WOOD);
        blockModelGenerators.createTrivialCube(ModBlocks.ICEBLOOM_PLANKS);
        blockModelGenerators.createTrivialBlock(ModBlocks.ICEBLOOM_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createPlantWithDefaultItem(ModBlocks.ICEBLOOM_SAPLING,ModBlocks.POTTED_ICEBLOOM_SAPLING, BlockModelGenerators.PlantType.NOT_TINTED);


        // Ģenerē Willow koka bloku, lapu un stādu modeļus.
        blockModelGenerators.woodProvider(ModBlocks.WILLOW_LOG).log(ModBlocks.WILLOW_LOG).wood(ModBlocks.WILLOW_WOOD);
        blockModelGenerators.woodProvider(ModBlocks.STRIPPED_WILLOW_LOG).log(ModBlocks.STRIPPED_WILLOW_LOG).wood(ModBlocks.STRIPPED_WILLOW_WOOD);
        blockModelGenerators.createTrivialCube(ModBlocks.WILLOW_PLANKS);
        blockModelGenerators.createTrivialBlock(ModBlocks.WILLOW_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createPlantWithDefaultItem(ModBlocks.WILLOW_SAPLING,ModBlocks.POTTED_WILLOW_SAPLING, BlockModelGenerators.PlantType.NOT_TINTED);


        // Ģenerē ziedu un puķupodos ievietoto ziedu modeļus.
        blockModelGenerators.createPlantWithDefaultItem(ModBlocks.ICEBLOOM_FLOWER,ModBlocks.POTTED_ICEBLOOM_FLOWER, BlockModelGenerators.PlantType.NOT_TINTED);
        blockModelGenerators.createPlantWithDefaultItem(ModBlocks.MAGIC_FLOWER,ModBlocks.POTTED_MAGIC_FLOWER, BlockModelGenerators.PlantType.NOT_TINTED);
        blockModelGenerators.createPlantWithDefaultItem(ModBlocks.WASTELAND_FLOWER,ModBlocks.POTTED_WASTELAND_FLOWER, BlockModelGenerators.PlantType.NOT_TINTED);


        // Ģenerē portāla bloka stāvokļu definīcijas.
        createFrozenPortalBlock(blockModelGenerators);
    }


    // Ģenerē paplašinājuma priekšmetu modeļus.
    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {

        // Ģenerē resursu priekšmetu divdimensiju modeļus
        itemModelGenerators.generateFlatItem(ModItems.RAW_CRYONITE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CRYONITE_INGOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.FROZEN_COAL, ModelTemplates.FLAT_ITEM);


        // Ģenerē Cryonite rīku un burvju rīku modeļus.
        itemModelGenerators.generateFlatItem(ModItems.CRYONITE_PICKAXE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CRYONITE_SWORD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CRYONITE_AXE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CRYONITE_SHOVEL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CRYONITE_HOE, ModelTemplates.FLAT_ITEM);

        // Ģenerē loka modeli un tā uzvilkšanas stāvokļus.
        itemModelGenerators.createFlatItemModel(ModItems.CRYONITE_BOW, ModelTemplates.BOW);
        itemModelGenerators.generateBow(ModItems.CRYONITE_BOW);


        // Ģenerē ledus radījuma izsaukšanas olas modeli.
        itemModelGenerators.generateFlatItem(ModItems.FROZEN_ZOMBIE_SPAWN_EGG, ModelTemplates.FLAT_ITEM);

        // Norāda, ka burvju zižļiem tiek izmantoti 3d izveidoti modeļi.
        itemModelGenerators.declareCustomModelItem(ModItems.CRYONITE_STAFF);
        itemModelGenerators.declareCustomModelItem(ModItems.EMBER_STAFF);
        itemModelGenerators.declareCustomModelItem(ModItems.RIFT_STAFF);


    }

    // Definē portāla bloka modeļa izvēli atkarībā no tā orientācijas.
    private void createFrozenPortalBlock(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.FROZEN_PORTAL).with(
                        PropertyDispatch.initial(BlockStateProperties.HORIZONTAL_AXIS)
                                .select(Direction.Axis.X, plainVariant(ModelLocationUtils.getModelLocation(ModBlocks.FROZEN_PORTAL, "_ns")))
                                .select(Direction.Axis.Z, plainVariant(ModelLocationUtils.getModelLocation(ModBlocks.FROZEN_PORTAL, "_ew")))
                )
        );
    }
}
