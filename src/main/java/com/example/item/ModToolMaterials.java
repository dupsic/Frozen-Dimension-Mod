package com.example.item;

import com.example.tags.ModTags;
import net.minecraft.world.item.ToolMaterial;

// Definē paplašinājuma burvju rīku materiālus.
public class ModToolMaterials {


    // Nosaka Cryonite rīku izturību, rakšanas ātrumu, spēka bonusu, apburamību un remonta materiālu.
    public static final ToolMaterial CRYONITE = new ToolMaterial(ModTags.Blocks.INCORRECT_FOR_CRYONITE_TOOL,
            1200, 7f, 3f, 20, ModTags.Items.CRYONITE_REPAIR);
}