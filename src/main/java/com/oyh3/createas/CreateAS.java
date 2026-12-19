package com.oyh3.createas;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(CreateAS.MODID)
public class CreateAS {
    public static final String MODID = "createas";

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MODID);

    public static final RegistryObject<Item> FINE_OBSIDIAN_DUST =
            ITEMS.register("fine_obsidian_dust", () -> foilItem(new Item.Properties()));

    public static final RegistryObject<Item> VERY_FINE_OBSIDIAN_DUST =
            ITEMS.register("very_fine_obsidian_dust", () -> foilItem(new Item.Properties()));

    public static final RegistryObject<Item> OBSIDIAN_BUCKET =
            ITEMS.register("obsidian_bucket", () -> foilItem(new Item.Properties().stacksTo(1)));

    // No-arg constructor keeps compatibility with Forge 47.1.x - 47.4.x on MC 1.20.1.
    @SuppressWarnings("removal")
    public CreateAS() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(modEventBus);
        modEventBus.addListener(this::addCreative);
    }

    private static Item foilItem(Item.Properties properties) {
        return new Item(properties) {
            @Override
            public boolean isFoil(ItemStack stack) {
                return true;
            }
        };
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(FINE_OBSIDIAN_DUST);
            event.accept(VERY_FINE_OBSIDIAN_DUST);
            event.accept(OBSIDIAN_BUCKET);
        }
    }
}
