package com.thenightmare.client.model;

import com.thenightmare.entity.MawEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class MawModel extends HierarchicalModel<MawEntity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart frontLeft;
    private final ModelPart frontRight;
    private final ModelPart rearLeft;
    private final ModelPart rearRight;

    public MawModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.frontLeft = root.getChild("front_left");
        this.frontRight = root.getChild("front_right");
        this.rearLeft = root.getChild("rear_left");
        this.rearRight = root.getChild("rear_right");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-7, -4, -10, 14, 8, 20)
                .texOffs(0, 29).addBox(-5, -6, -7, 10, 3, 14),
                PartPose.offset(0, 17, 1));
        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 46)
                .addBox(-5, -4, -7, 10, 7, 8)
                .texOffs(36, 46).addBox(-4, 1, -9, 8, 3, 5)
                .texOffs(36, 54).addBox(-3, -1, -10, 6, 2, 2),
                PartPose.offset(0, 16, -10));
        root.addOrReplaceChild("front_left", limb(), PartPose.offset(6, 17, -7));
        root.addOrReplaceChild("front_right", limb(), PartPose.offset(-6, 17, -7));
        root.addOrReplaceChild("rear_left", limb(), PartPose.offset(6, 17, 8));
        root.addOrReplaceChild("rear_right", limb(), PartPose.offset(-6, 17, 8));
        return LayerDefinition.create(mesh, 64, 64);
    }

    private static CubeListBuilder limb() {
        return CubeListBuilder.create().texOffs(38, 0)
                .addBox(-1.5F, -1, -1.5F, 3, 8, 3)
                .texOffs(50, 0).addBox(-2, 5, -2, 4, 3, 4);
    }

    @Override public ModelPart root() { return root; }

    @Override
    public void setupAnim(MawEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        head.xRot = headPitch * Mth.DEG_TO_RAD + 0.08F;
        float swing = Mth.cos(limbSwing * 0.8F) * 0.55F * limbSwingAmount;
        frontLeft.xRot = swing;
        rearRight.xRot = swing;
        frontRight.xRot = -swing;
        rearLeft.xRot = -swing;
    }
}
