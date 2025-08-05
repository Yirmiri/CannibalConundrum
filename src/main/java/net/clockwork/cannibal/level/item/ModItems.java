package net.clockwork.cannibal.level.item;

import net.clockwork.cannibal.CannibalConundrum;
import net.clockwork.cannibal.level.block.ModBlocks;
import net.clockwork.cannibal.level.entity.ModEntity;
import net.clockwork.cannibal.level.item.custom.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.awt.*;
import java.util.function.Supplier;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, CannibalConundrum.MOD_ID);

    //MISC
    public static final Supplier<Item> BONE_TRAP = ITEMS.register("bone_trap", () -> new BoneTrapItem(ModBlocks.BONE_TRAP.get(), new Item.Properties()));

    //TOOLS
    public static final Supplier<Item> BONE_SWORD = ITEMS.register("bone_sword", () -> new SwordItem(Tiers.GOLD, 5, -2.4F, new Item.Properties().rarity(Rarity.RARE)));
    public static final Supplier<Item> BONE_MASK = ITEMS.register("bone_mask", () -> new BoneMaskItem(ModArmorMaterials.BONE, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final Supplier<Item> STONE_SAW = ITEMS.register("stone_saw", () -> new StoneSawItem(Tiers.DIAMOND, 9, -3.5F, new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    //FOODS
    public static final Supplier<Item> FRESH_FLESH = ITEMS.register("fresh_flesh", () -> new FleshItem(new Item.Properties().food(ModFoods.FRESH_FLESH)));
    public static final Supplier<Item> FRESH_CHILI = ITEMS.register("fresh_chili", () -> new FreshChili(new Item.Properties().food(ModFoods.FRESH_CHILI)));

    //SPAWN EGGS
    public static final Supplier<Item> CANNIBAL_SPAWN_EGG = registerSpawnEgg("cannibal_spawn_egg", ModEntity.CANNIBAL, new Color(174, 160, 149), new Color(171, 32, 46));
    public static final Supplier<Item> CANNIBAL_BUTCHER_SPAWN_EGG = registerSpawnEgg("cannibal_butcher_spawn_egg", ModEntity.CANNIBAL_BUTCHER, new Color(213, 210, 198), new Color(216, 168, 92));

    public static Supplier<Item> registerSpawnEgg(String id, Supplier<? extends EntityType<? extends Mob>> entityType, Color backgroundColor, Color highlightColor) {
        return ITEMS.register(id, () -> new DeferredSpawnEggItem(entityType, backgroundColor.getRGB(), highlightColor.getRGB(), new Item.Properties().stacksTo(16)));
    }
}
