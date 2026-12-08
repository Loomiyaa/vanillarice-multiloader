package com.loomiyaa.vanillarice;

import net.fabricmc.api.ModInitializer;
import com.loomiyaa.vanillarice.block.ModBlocks;
import com.loomiyaa.vanillarice.item.ModItemGrouper;
import com.loomiyaa.vanillarice.item.ModItems;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;

import java.util.List;

public class FabricEntry implements ModInitializer
{
	@Override
	public void onInitialize()
	{
		ModItems.initialize();
		ModBlocks.initialize();
		registerItemGroups();

		FabricModLootTableModifiers.modifyLootTables();

		ModConstants.LOG.debug(ModConstants.MOD_ID + ": Initialization done!");
	}

	public static void registerItemGroups()
	{
		for (ResourceKey<CreativeModeTab> tab : List.of(
				ModItemGrouper.NATURAL_BLOCKS,
				ModItemGrouper.INGREDIENTS,
				ModItemGrouper.FOOD_AND_DRINKS))
		{
			CreativeModeTabEvents.modifyOutputEvent(tab)
					.register(output -> ModItemGrouper.addToTab(tab, output::accept));
		}
	}
}
