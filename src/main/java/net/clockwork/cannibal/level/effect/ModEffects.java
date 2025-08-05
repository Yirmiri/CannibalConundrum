package net.clockwork.cannibal.level.effect;

import net.clockwork.cannibal.CannibalConundrum;
import net.clockwork.cannibal.level.effect.custom.Cannibalism;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.awt.*;

public class ModEffects {
    public static final DeferredRegister<MobEffect> EFFECTS = DeferredRegister.create(Registries.MOB_EFFECT, CannibalConundrum.MOD_ID);

    public static final Holder<MobEffect> CANNIBALISM = EFFECTS.register("cannibalism", () -> new Cannibalism(MobEffectCategory.NEUTRAL, new Color(112, 18, 17, 255).getRGB()));
}
