package com.example.cdmod2;

import java.util.function.Supplier;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.JukeboxBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Food;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.MusicDiscItem;
import net.minecraft.potion.EffectInstance;
import net.minecraft.potion.Effects;
import net.minecraft.util.ActionResultType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

@Mod(CdMod2.MOD_ID)
public class CdMod2 {
    public static final String MOD_ID = "cdmod2";

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MOD_ID);

    // One creative tab that holds everything. Its icon is the CD Player item.
    public static final ItemGroup TAB = new ItemGroup("cdmod2") {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(CdMod2.CD_PLAYER.get());
        }
    };

    // ---- helpers ----
    // Plain Item (not a BlockItem): cannot be placed and does nothing when used.
    private static RegistryObject<Item> item(String name) {
        return ITEMS.register(name, () -> new Item(new Item.Properties().tab(TAB)));
    }

    // Drinkable with a number of sips (its durability) and a Nausea ("dizziness") effect per sip.
    private static RegistryObject<Item> drink(String name, int sips, int seconds, int amplifier) {
        return ITEMS.register(name,
                () -> new DrinkItem(new Item.Properties().tab(TAB).durability(sips), seconds, amplifier));
    }

    // Raw organ that can be eaten even when full. There are no cooking recipes, so it cannot be cooked.
    private static RegistryObject<Item> organ(String name, Supplier<EffectInstance> effect) {
        return ITEMS.register(name, () -> new Item(new Item.Properties().tab(TAB).food(
                new Food.Builder().nutrition(4).saturationMod(0.4F).meat().alwaysEat().effect(effect, 1.0F).build())));
    }

    // A jukebox-style block plus its block item.
    private static RegistryObject<Block> block(String name) {
        RegistryObject<Block> b = BLOCKS.register(name, RetroJukeboxBlock::new);
        ITEMS.register(name, () -> new BlockItem(b.get(), new Item.Properties().tab(TAB)));
        return b;
    }

    // ---- items ----
    public static final RegistryObject<Item> CALCULATOR_BLUE = item("calculator_blue");
    public static final RegistryObject<Item> CALCULATOR_BLACK = item("calculator_black");
    public static final RegistryObject<Item> LETS_TALK_ABOUT_FEELINGS_CD = item("lets_talk_about_feelings_cd");
    public static final RegistryObject<Item> ROMAN_COLOGNE = item("roman_cologne");
    public static final RegistryObject<Item> ROMAN_SHAMPOO_CLASSIC = item("roman_shampoo_classic");
    public static final RegistryObject<Item> ROMAN_SHAMPOO_GENTLEMAN = item("roman_shampoo_gentleman");
    public static final RegistryObject<Item> PINK_PERFUME = item("pink_perfume");
    public static final RegistryObject<Item> MISS_DOOR_PERFUME = item("miss_door_perfume");
    public static final RegistryObject<Item> PIGEON_SHAMPOO = item("pigeon_shampoo");
    public static final RegistryObject<Item> CD_PLAYER = item("cd_player");
    public static final RegistryObject<Item> ALL_I_WANT_FOR_CHRISTMAS_IS_YOU_CD = item("all_i_want_for_christmas_is_you_cd");
    public static final RegistryObject<Item> ANIME_FIGURE_1 = item("anime_figure_1");
    public static final RegistryObject<Item> ANIME_FIGURE_2 = item("anime_figure_2");
    public static final RegistryObject<Item> ANIME_FIGURE_3 = item("anime_figure_3");
    public static final RegistryObject<Item> ANIME_FIGURE_4 = item("anime_figure_4");
    public static final RegistryObject<Item> ANIME_FIGURE_5 = item("anime_figure_5");
    public static final RegistryObject<Item> ANIME_FIGURE_6 = item("anime_figure_6");
    public static final RegistryObject<Item> ANIME_FIGURE_7 = item("anime_figure_7");
    public static final RegistryObject<Item> ANIME_FIGURE_8 = item("anime_figure_8");
    public static final RegistryObject<Item> TRESSMESS_HAIRSPRAY = item("tressmess_hairspray");
    public static final RegistryObject<Item> BLUE_PEN_1 = item("blue_pen_1");
    public static final RegistryObject<Item> BLUE_PEN_2 = item("blue_pen_2");
    public static final RegistryObject<Item> BLACK_PEN = item("black_pen");
    public static final RegistryObject<Item> YELLOW_PENCIL = item("yellow_pencil");
    public static final RegistryObject<Item> GREEN_PENCIL = item("green_pencil");
    public static final RegistryObject<Item> ERASER = item("eraser");
    public static final RegistryObject<Item> NOTEBOOK = item("notebook");
    public static final RegistryObject<Item> MATH_BOOK = item("math_book");
    public static final RegistryObject<Item> PHYSICS_BOOK = item("physics_book");
    public static final RegistryObject<Item> ENGLISH_BOOK = item("english_book");
    public static final RegistryObject<Item> COMPASS = item("compass");
    public static final RegistryObject<Item> RULER = item("ruler");
    public static final RegistryObject<Item> LITERATURE_BOOK = item("literature_book");
    public static final RegistryObject<Item> GRAND_THEFT_AUTO_VI_DVD = item("grand_theft_auto_vi_dvd");
    public static final RegistryObject<Item> RED_DEAD_REDEMPTION_II_DVD = item("red_dead_redemption_ii_dvd");
    public static final RegistryObject<Item> LEFT_4_DEAD_2_DVD = item("left_4_dead_2_dvd");
    public static final RegistryObject<Item> YAKUZA_0_DVD = item("yakuza_0_dvd");
    public static final RegistryObject<Item> MORLEY_CIGARETTES = item("morley_cigarettes");
    public static final RegistryObject<Item> THANG_LONG_CIGARETTES = item("thang_long_cigarettes");
    public static final RegistryObject<Item> SOJU = drink("soju", 3, 5, 1);
    public static final RegistryObject<Item> HEINEKEN_BEER = drink("heineken_beer", 4, 4, 0);
    public static final RegistryObject<Item> HUDA_BEER = drink("huda_beer", 4, 4, 0);
    public static final RegistryObject<Item> CORONA_BEER = drink("corona_beer", 4, 4, 0);
    public static final RegistryObject<Item> RAW_LIVER = organ("raw_liver", () -> new EffectInstance(Effects.DAMAGE_BOOST, 600, 1)); // Strength II, 30 s
    public static final RegistryObject<Item> RAW_HEART = organ("raw_heart", () -> new EffectInstance(Effects.MOVEMENT_SPEED, 600, 2)); // Speed III, 30 s

    // ---- blocks (retextured jukeboxes) ----
    public static final RegistryObject<Block> CD_PLAYER_BLOCK = block("cd_player_block");
    public static final RegistryObject<Block> VINYL_PLAYER = block("vinyl_player");
    public static final RegistryObject<Block> CASSETTE_PLAYER = block("cassette_player");
    public static final RegistryObject<Block> STEREO = block("stereo");

    public CdMod2() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(bus);
        BLOCKS.register(bus);
        MinecraftForge.EVENT_BUS.addListener(this::onRightClickBlock);
    }

    // Vanilla music discs only check for the vanilla jukebox, so we insert them into our blocks ourselves.
    private void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        World world = event.getWorld();
        BlockPos pos = event.getPos();
        BlockState state = world.getBlockState(pos);
        if (!(state.getBlock() instanceof RetroJukeboxBlock)) return;
        ItemStack stack = event.getItemStack();
        if (!(stack.getItem() instanceof MusicDiscItem)) return;
        if (state.getValue(JukeboxBlock.HAS_RECORD)) return;
        if (!world.isClientSide) {
            ((JukeboxBlock) state.getBlock()).setRecord(world, pos, state, stack);
            world.levelEvent(null, 1010, pos, Item.getId(stack.getItem()));
            stack.shrink(1);
        }
        event.setCancellationResult(ActionResultType.sidedSuccess(world.isClientSide));
        event.setCanceled(true);
    }
}
