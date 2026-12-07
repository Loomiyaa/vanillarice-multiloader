package com.loomiyaa.vanillarice;

import net.fabricmc.api.ModInitializer;
import com.loomiyaa.vanillarice.block.ModBlocks;
import com.loomiyaa.vanillarice.item.ModItemGrouper;
import com.loomiyaa.vanillarice.item.ModItems;
import com.loomiyaa.vanillarice.util.ModLootTableModifiers;

public class FabricEntry implements ModInitializer
{
	@Override
	public void onInitialize()
	{
		ModItems.initialize();
		ModBlocks.initialize();
		ModItemGrouper.registerItemGroups();

		ModLootTableModifiers.modifyLootTables();

		ModConstants.LOG.debug(ModConstants.MOD_ID + ": Initialization done!");
	}
}
