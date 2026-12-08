package com.loomiyaa.vanillarice;

import com.loomiyaa.vanillarice.block.ModBlocks;
import com.loomiyaa.vanillarice.item.ModItemGrouper;
import com.loomiyaa.vanillarice.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(ModConstants.MOD_ID)
public class NeoforgeEntry {

    public NeoforgeEntry(IEventBus modBus) {}

    @EventBusSubscriber(modid = ModConstants.MOD_ID)
    public static class ModNeoforgeEventHandler {

        @SubscribeEvent
        public static void onRegister(RegisterEvent event) {
            event.register(Registries.BLOCK, helper -> ModBlocks.initialize());
            event.register(Registries.ITEM, helper -> ModItems.initialize());

            event.register(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS,
                    helper -> {
                        helper.register(
                                Identifier.fromNamespaceAndPath(ModConstants.MOD_ID, "rice_seeds_from_grass"),
                                NeoforgeLootTableModifier.CODEC);
                    });
        }

        @SubscribeEvent
        public static void onBuildCreativeTab(BuildCreativeModeTabContentsEvent event) {
            ModItemGrouper.addToTab(event.getTabKey(), event::accept);
        }
    }
}