package net.clockwork.cannibal.level.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Items;

public class ModFoods {
    public static final FoodProperties FRESH_FLESH = (new FoodProperties.Builder()).nutrition(4).saturationModifier(0.5F).build(); //TODO ADD MEAT TAG
    public static final FoodProperties FRESH_CHILI = (new FoodProperties.Builder()).nutrition(10).saturationModifier(1.0F).usingConvertsTo(Items.BOWL).build();
}