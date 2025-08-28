package net.clockwork.cannibal.level.item.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.clockwork.cannibal.CannibalConundrum;
import net.clockwork.cannibal.level.item.client.model.StoneSawModel;
import net.clockwork.cannibal.level.item.custom.StoneSawItem;
import net.clockwork.cannibal.level.sounds.ModSounds;
import net.clockwork.cannibal.level.sounds.custom.TickableChainsawSound;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.renderer.GeoItemRenderer;

import java.util.HashMap;

public class StoneSawRenderer extends GeoItemRenderer<StoneSawItem> {

    private ItemStack stack = ItemStack.EMPTY;
    private final ResourceLocation textureLocation1 = ResourceLocation.fromNamespaceAndPath(CannibalConundrum.MOD_ID, "textures/item/stone_saw_1.png");
    private final ResourceLocation textureLocation2 = ResourceLocation.fromNamespaceAndPath(CannibalConundrum.MOD_ID, "textures/item/stone_saw_2.png");
    public static HashMap<Player, TickableChainsawSound> sound = new HashMap<>();

    public StoneSawRenderer() {
        super(new StoneSawModel());
    }

    @Override
    public ResourceLocation getTextureLocation(StoneSawItem animatable) {
        if (stack.getItem() == animatable) {
            CompoundTag tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
            Level level = Minecraft.getInstance().level;
            if (level != null && tag.contains("player")) {
                Player player = level.getPlayerByUUID(tag.getUUID("player"));
                if (player != null && (sound.get(player) == null || sound.get(player).isStopped())) {
                    sound.put(player, new TickableChainsawSound(ModSounds.STONE_SAW_REVED_LOOP.value(), player, true));
                    Minecraft.getInstance().getSoundManager().queueTickingSound(sound.get(player));
                }
            }
            if (tag.contains("rev")) {
                if ((int) animatable.getTick(animatable) % 3 == 0) {
                    return this.textureLocation1;
                }
                return this.textureLocation2;
            }
        }
        return this.textureLocation1;
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext transformType, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        this.stack = stack;
        super.renderByItem(stack, transformType, poseStack, bufferSource, packedLight, packedOverlay);
    }

}
