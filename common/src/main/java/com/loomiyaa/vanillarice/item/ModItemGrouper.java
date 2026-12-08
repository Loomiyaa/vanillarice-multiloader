package com.loomiyaa.vanillarice.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.ItemLike;
import java.util.function.Consumer;

public class ModItemGrouper
{
    public static final ResourceKey<CreativeModeTab> NATURAL_BLOCKS = vanillaTab("natural_blocks");
    public static final ResourceKey<CreativeModeTab> INGREDIENTS = vanillaTab("ingredients");
    public static final ResourceKey<CreativeModeTab> FOOD_AND_DRINKS = vanillaTab("food_and_drinks");

    private static ResourceKey<CreativeModeTab> vanillaTab(String name)
    {
        return ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.withDefaultNamespace(name));
    }

    public static void addToTab(ResourceKey<CreativeModeTab> tab, Consumer<ItemLike> output)
    {
        if (tab == NATURAL_BLOCKS)
        {
            output.accept(ModItems.RICE_SEEDS);
        }
        else if (tab == INGREDIENTS)
        {
            output.accept(ModItems.RICE_GRAIN);
            output.accept(ModItems.RICE_BAG);
        }
        else if (tab == FOOD_AND_DRINKS)
        {
            output.accept(ModItems.RICE_BOWL);
            output.accept(ModItems.FRIED_RICE);
            output.accept(ModItems.MAKI_SUSHI);
            output.accept(ModItems.MOCHI);
        }
    }
}