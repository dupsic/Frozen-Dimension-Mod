package com.example.entity.client;

import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

// Definē ledus radījuma modeli un nodrošina tā animāciju attēlošanu.
public class FrozenZombieModel extends EntityModel<FrozenZombieRenderState> {

    // Saglabā radījuma modeļa ķermeņa daļas.
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart right_leg;
    private final ModelPart left_leg;
    private final ModelPart texture;

    // Saglabā radījuma pārvietošanās un dīkstāves animācijas.
    private final KeyframeAnimation walkingAnimation;
    private final KeyframeAnimation idlingAnimation;


    // Inicializē radījuma modeli un tā animācijas.
    public FrozenZombieModel(ModelPart root) {
        super(root);

        // Iegūst modeļa ķermeņa daļas.
        this.body = root.getChild("body");
        this.head = root.getChild("head");
        this.right_arm = root.getChild("right_arm");
        this.left_arm = root.getChild("left_arm");
        this.right_leg = root.getChild("right_leg");
        this.left_leg = root.getChild("left_leg");
        this.texture = root.getChild("texture");

        // Sagatavo pārvietošanās un dīkstāves animācijas izmantošanai modelī.
        this.walkingAnimation = FrozenZombieAnimations.WALK.bake(root);
        this.idlingAnimation = FrozenZombieAnimations.IDLE.bake(root);

    }

    // Izveido radījuma modeļa ģeometriju un definē tekstūras izmērus.
    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        // Definē ķermeņa un galvas ģeometriju.
        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(16, 16).addBox(-4.0F, -12.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 12.0F, 0.0F));

        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(29, 0).addBox(-1.0F, -9.0F, -3.0F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(36, 0).addBox(3.0F, -9.0F, -2.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));


        // Definē roku ģeometriju, pozīcijas un pagrieziena leņķus.
        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(5.0F, 2.0F, 0.0F));

        PartDefinition right_frozen_sleeve_r1 = right_arm.addOrReplaceChild("right frozen sleeve_r1", CubeListBuilder.create().texOffs(40, 16).addBox(0.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, -1.5708F, 0.0F, 0.0F));

        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(-5.0F, 2.0F, 0.0F));

        PartDefinition left_frozen_sleeve_r1 = left_arm.addOrReplaceChild("left frozen sleeve_r1", CubeListBuilder.create().texOffs(40, 16).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, -1.5708F, 0.0F, 0.0F));


        // Definē kāju ģeometriju un pozīcijas.
        PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 16).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, 12.0F, 0.0F));

        PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 16).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 12.0F, 0.0F));

        PartDefinition texture = partdefinition.addOrReplaceChild("texture", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        // Izveido modeļa slāni ar 64x64 pikseļu tekstūru.
        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    // Atjaunina radījuma modeļa animācijas.
    @Override
    public void setupAnim(FrozenZombieRenderState state) {

        // Atjauno visu modeļa daļu sākotnējo stāvokli.
        this.root().getAllParts().forEach(ModelPart::resetPose);


        // Piemēro pārvietošanās animāciju atkarībā no kustības ātruma.
        this.walkingAnimation.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, 2F, 2.5f);

        // Piemēro radījuma dīkstāves animāciju.
        this.idlingAnimation.apply(state.idleAnimationState, state.ageInTicks, 1F);
        }



}
