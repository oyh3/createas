package com.oyh3.createas;

import net.createmod.ponder.foundation.PonderIndex;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

@Mod(CreateAS.MODID)
public class CreateAS {
    public static final String MODID = "createas";

    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, MODID);
    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(Registries.FLUID, MODID);
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(MODID);

    public static final DeferredHolder<FluidType, FluidType> OBSIDIAN_FLUID_TYPE = FLUID_TYPES.register(
            "obsidian_fluid",
            () -> new FluidType(FluidType.Properties.create()
                    .viscosity(2000)
                    .density(2000)
                    .canConvertToSource(false)
                    .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
                    .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)));

    public static final DeferredHolder<Fluid, FlowingFluid> OBSIDIAN_FLUID =
            FLUIDS.register("obsidian_fluid", () -> new BaseFlowingFluid.Source(obsidianFluidProperties()));

    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_OBSIDIAN_FLUID =
            FLUIDS.register("flowing_obsidian_fluid", () -> new BaseFlowingFluid.Flowing(obsidianFluidProperties()));

    public static final DeferredBlock<LiquidBlock> OBSIDIAN_FLUID_BLOCK =
            BLOCKS.register("obsidian_fluid_block",
                    () -> new LiquidBlock(OBSIDIAN_FLUID.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).noLootTable()));

    public static final DeferredItem<Item> FINE_OBSIDIAN_DUST =
            ITEMS.register("fine_obsidian_dust", () -> foilItem(new Item.Properties()));

    public static final DeferredItem<Item> VERY_FINE_OBSIDIAN_DUST =
            ITEMS.register("very_fine_obsidian_dust", () -> foilItem(new Item.Properties()));

    public static final DeferredItem<Item> OBSIDIAN_BUCKET =
            ITEMS.register("obsidian_bucket",
                    () -> new BucketItem(OBSIDIAN_FLUID.get(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)) {
                        @Override
                        public boolean isFoil(ItemStack stack) {
                            return true;
                        }
                    });

    public CreateAS(IEventBus modEventBus) {
        FLUID_TYPES.register(modEventBus);
        FLUIDS.register(modEventBus);
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        modEventBus.addListener(this::addCreative);
    }

    private static BaseFlowingFluid.Properties obsidianFluidProperties() {
        return new BaseFlowingFluid.Properties(OBSIDIAN_FLUID_TYPE, OBSIDIAN_FLUID, FLOWING_OBSIDIAN_FLUID)
                .block(OBSIDIAN_FLUID_BLOCK)
                .bucket(OBSIDIAN_BUCKET);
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

    @EventBusSubscriber(modid = MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientEvents {
        private static final ResourceLocation STILL = ResourceLocation.withDefaultNamespace("block/water_still");
        private static final ResourceLocation FLOWING = ResourceLocation.withDefaultNamespace("block/water_flow");
        private static final ResourceLocation OVERLAY = ResourceLocation.withDefaultNamespace("block/water_overlay");

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            event.enqueueWork(() -> PonderIndex.addPlugin(new CreateASPonderPlugin()));
        }

        @SubscribeEvent
        public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
            event.registerFluidType(new IClientFluidTypeExtensions() {
                @Override
                public ResourceLocation getStillTexture() {
                    return STILL;
                }

                @Override
                public ResourceLocation getFlowingTexture() {
                    return FLOWING;
                }

                @Override
                public ResourceLocation getOverlayTexture() {
                    return OVERLAY;
                }

                @Override
                public int getTintColor() {
                    return 0xFF3B1B54;
                }
            }, OBSIDIAN_FLUID_TYPE.get());
        }
    }
}
