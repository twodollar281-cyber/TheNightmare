package com.thenightmare.client.model;

import com.thenightmare.entity.WatcherEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class WatcherModel extends HierarchicalModel<WatcherEntity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart leftArm;
    private final ModelPart rightArm;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;

    public WatcherModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.leftArm = root.getChild("left_arm");
        this.rightArm = root.getChild("right_arm");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("torso",
                CubeListBuilder.create().texOffs(16, 16)
                        .addBox(-4.0F, -8.0F, -2.5F, 8.0F, 15.0F, 5.0F)
                        .texOffs(40, 16).addBox(-2.5F, -6.0F, -3.0F, 5.0F, 12.0F, 1.0F),
                PartPose.offset(0.0F, -10.0F, 0.0F));

        root.addOrReplaceChild("neck",
                CubeListBuilder.create().texOffs(0, 16)
                        .addBox(-1.5F, -9.0F, -1.5F, 3.0F, 11.0F, 3.0F),
                PartPose.offset(0.0F, -16.0F, 0.0F));

        root.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(0, 0)
                        .addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                        .texOffs(32, 0).addBox(-4.0F, 2.0F, -5.0F, 8.0F, 2.0F, 3.0F)
                        .texOffs(48, 0).addBox(2.5F, -7.0F, -1.0F, 2.0F, 4.0F, 2.0F),
                PartPose.offset(0.0F, -27.0F, 0.0F));

        root.addOrReplaceChild("left_arm",
                CubeListBuilder.create().texOffs(0, 32)
                        .addBox(-1.5F, 0.0F, -1.5F, 3.0F, 19.0F, 3.0F)
                        .texOffs(12, 32).addBox(-2.0F, 16.0F, -2.0F, 4.0F, 5.0F, 4.0F),
                PartPose.offset(5.0F, -15.0F, 0.0F));

        root.addOrReplaceChild("right_arm",
                CubeListBuilder.create().texOffs(0, 32)
                        .addBox(-1.5F, 0.0F, -1.5F, 3.0F, 19.0F, 3.0F)
                        .texOffs(12, 32).addBox(-2.0F, 16.0F, -2.0F, 4.0F, 5.0F, 4.0F),
                PartPose.offset(-5.0F, -15.0F, 0.0F));

        root.addOrReplaceChild("left_leg",
                CubeListBuilder.create().texOffs(24, 32)
                        .addBox(-1.5F, 0.0F, -1.5F, 3.0F, 14.0F, 3.0F),
                PartPose.offset(2.0F, 5.0F, 0.0F));

        root.addOrReplaceChild("right_leg",
                CubeListBuilder.create().texOffs(24, 32)
                        .addBox(-1.5F, 0.0F, -1.5F, 3.0F, 14.0F, 3.0F),
                PartPose.offset(-2.0F, 5.0F, 0.0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(WatcherEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        this.head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        this.head.xRot = headPitch * Mth.DEG_TO_RAD + Mth.sin(ageInTicks * 0.045F) * 0.035F;
        float walk = Mth.cos(limbSwing * 0.55F) * 0.35F * limbSwingAmount;
        this.leftArm.xRot = -0.12F - walk;
        this.rightArm.xRot = -0.12F + walk;
        this.leftLeg.xRot = walk;
        this.rightLeg.xRot = -walk;
        this.leftArm.zRot = 0.08F;
        this.rightArm.zRot = -0.08F;
    }
}
