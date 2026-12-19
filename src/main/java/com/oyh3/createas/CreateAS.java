package com.oyh3.createas;

import java.util.function.Consumer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.common.SoundActions;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(CreateAS.MODID)
public class CreateAS {
    public static final String MODID = "createas";

    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(ForgeRegistries.Keys.FLUID_TYPES, MODID);
    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(ForgeRegistries.FLUIDS, MODID);
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MODID);

    public static final RegistryObject<FluidType> OBSIDIAN_FLUID_TYPE = FLUID_TYPES.register(
            "obsidian_fluid",
            () -> new FluidType(FluidType.Properties.create()
                    .viscosity(2000)
                    .density(2000)
                    .canConvertToSource(false)
                    .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
                    .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)) {
                @Override
                public void initializeClient(Consumer<IClientFluidTypeExtensions> consumer) {
                    consumer.accept(new IClientFluidTypeExtensions() {
                        private static final ResourceLocation STILL = new ResourceLocation("minecraft", "block/water_still");
                        private static final ResourceLocation FLOWING = new ResourceLocation("minecraft", "block/water_flow");
                        private static final ResourceLocation OVERLAY = new ResourceLocation("minecraft", "block/water_overlay");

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
                    });
                }
            });

    public static final RegistryObject<FlowingFluid> OBSIDIAN_FLUID =
            FLUIDS.register("obsidian_fluid", () -> new ForgeFlowingFluid.Source(obsidianFluidProperties()));

    public static final RegistryObject<FlowingFluid> FLOWING_OBSIDIAN_FLUID =
            FLUIDS.register("flowing_obsidian_fluid", () -> new ForgeFlowingFluid.Flowing(obsidianFluidProperties()));

    public static final RegistryObject<LiquidBlock> OBSIDIAN_FLUID_BLOCK =
            BLOCKS.register("obsidian_fluid_block",
                    () -> new LiquidBlock(OBSIDIAN_FLUID, BlockBehaviour.Properties.copy(Blocks.WATER).noLootTable()));

    public static final RegistryObject<Item> FINE_OBSIDIAN_DUST =
            ITEMS.register("fine_obsidian_dust", () -> foilItem(new Item.Properties()));

    public static final RegistryObject<Item> VERY_FINE_OBSIDIAN_DUST =
            ITEMS.register("very_fine_obsidian_dust", () -> foilItem(new Item.Properties()));

    public static final RegistryObject<Item> OBSIDIAN_BUCKET =
            ITEMS.register("obsidian_bucket",
                    () -> new BucketItem(OBSIDIAN_FLUID, new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)) {
                        @Override
                        public boolean isFoil(ItemStack stack) {
                            return true;
                        }
                    });

    // No-arg constructor keeps compatibility with Forge 47.1.x - 47.4.x on MC 1.20.1.
    @SuppressWarnings("removal")
    public CreateAS() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        FLUID_TYPES.register(modEventBus);
        FLUIDS.register(modEventBus);
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        modEventBus.addListener(this::addCreative);
    }

    private static ForgeFlowingFluid.Properties obsidianFluidProperties() {
        return new ForgeFlowingFluid.Properties(OBSIDIAN_FLUID_TYPE, OBSIDIAN_FLUID, FLOWING_OBSIDIAN_FLUID)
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
}
