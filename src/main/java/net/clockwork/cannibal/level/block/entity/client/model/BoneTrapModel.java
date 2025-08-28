package net.clockwork.cannibal.level.block.entity.client.model;

import net.clockwork.cannibal.CannibalConundrum;
import net.clockwork.cannibal.level.block.entity.custom.BoneTrapEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.DefaultedBlockGeoModel;

public class BoneTrapModel extends DefaultedBlockGeoModel<BoneTrapEntity> {

    public BoneTrapModel() {
        super(ResourceLocation.fromNamespaceAndPath(CannibalConundrum.MOD_ID, "bone_trap"));
    }

}
