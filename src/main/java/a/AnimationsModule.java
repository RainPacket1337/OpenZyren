package a;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.RenderHandEvent;
import net.neoforged.neoforge.common.NeoForge;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "Animations",
   description = "Old versions hitting animations with multiple styles",
   category = ModuleCategory.RENDER
)
public class AnimationsModule extends Module {
   public final FloatValue settingPositionX = ValueBuilder.create(this, "Position X").defaultValue(0.0F).minimum(-1.0F).maximum(1.0F).increment(0.01F).build().asFloat();
   public final FloatValue settingPositionY = ValueBuilder.create(this, "Position Y").defaultValue(0.0F).minimum(-1.0F).maximum(1.0F).increment(0.01F).build().asFloat();
   public final FloatValue settingPositionZ = ValueBuilder.create(this, "Position Z").defaultValue(0.0F).minimum(-1.0F).maximum(1.0F).increment(0.01F).build().asFloat();
   public final BooleanValue settingCustomEquippedProgress = ValueBuilder.create(this, "Custom Equipped Progress").defaultValue(false).build().asBoolean();
   public final FloatValue settingEquippedProgress = ValueBuilder.create(this, "Equipped Progress").defaultValue(1.0F).increment(0.01F).minimum(0.0F).maximum(1.0F).visibleWhen(this::s).build().asFloat();
   public final BooleanValue settingOnlyKillAura = ValueBuilder.create(this, "Only KillAura").defaultValue(false).build().asBoolean();
   private static final int t = 4;
   private boolean u;
   private int v;
   private float w;
   private float x;
   private boolean y;

   @Override
   public void onEnable() {
      this.u = false;
      this.v = 0;
      this.w = 0.0F;
      this.x = 0.0F;
      if (!this.y) {
         NeoForge.EVENT_BUS.register(this);
         this.y = true;
      }
   }

   @Override
   public void onDisable() {
      this.v = 0;
      if (this.y) {
         NeoForge.EVENT_BUS.unregister(this);
         this.y = false;
      }
   }

   @Subscribe
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
      if (paramClientTickEvent.getPhase() == EventPhase.PRE && minecraft.player != null) {
         if (this.v > 0) {
            this.v--;
         }

         this.c();
         this.q();
      }
   }

   @Subscribe
   public void onAttackEntity(AttackEntityEvent paramAttackEntityEvent) {
      if (paramAttackEntityEvent.getPhase() == EventPhase.POST && minecraft.player != null && paramAttackEntityEvent.getEntity() != null) {
         KillAuraModule localKillAuraModule = (KillAuraModule)NavenClient.getInstance().getModuleManager().getModule(KillAuraModule.class);
         if (localKillAuraModule != null && localKillAuraModule.isEnabled() && KillAuraModule.r == paramAttackEntityEvent.getEntity()) {
            this.v = 4;
         }
      }
   }

   @SubscribeEvent
   public void onRenderHand(RenderHandEvent paramRenderHandEvent) {
      if (this.isEnabled() && minecraft.player != null && minecraft.level != null) {
         if (paramRenderHandEvent.getHand() == InteractionHand.MAIN_HAND && this.r()) {
            paramRenderHandEvent.setCanceled(true);
            this.a(
               paramRenderHandEvent.getPartialTick(),
               paramRenderHandEvent.getEquipProgress(),
               paramRenderHandEvent.getSwingProgress(),
               paramRenderHandEvent.getItemStack(),
               paramRenderHandEvent.getPoseStack(),
               paramRenderHandEvent.getSubmitNodeCollector(),
               paramRenderHandEvent.getPackedLight()
            );
         }
      }
   }

   private void a(float paramFloat, float paramFloat2, float paramFloat3, ItemStack paramItemStack, PoseStack paramPoseStack, SubmitNodeCollector paramSubmitNodeCollector, int paramInt) {
      LocalPlayer localLocalPlayer = minecraft.player;
      if (localLocalPlayer != null && !paramItemStack.isEmpty()) {
         HumanoidArm localHumanoidArm = localLocalPlayer.getMainArm();
         int localInt = localHumanoidArm == HumanoidArm.RIGHT ? 1 : -1;
         boolean localBoolean = localHumanoidArm != HumanoidArm.RIGHT;
         paramPoseStack.pushPose();
         this.a(paramPoseStack, paramFloat, paramFloat2, paramFloat3, localInt);
         this.a(localLocalPlayer, paramItemStack, localBoolean, paramPoseStack, paramSubmitNodeCollector, paramInt);
         paramPoseStack.popPose();
      }
   }

   private void a(AbstractClientPlayer paramAbstractClientPlayer, ItemStack paramItemStack, boolean paramBoolean, PoseStack paramPoseStack, SubmitNodeCollector paramSubmitNodeCollector, int paramInt) {
      if (!paramItemStack.isEmpty()) {
         ItemStackRenderState localItemStackRenderState = new ItemStackRenderState();
         ItemDisplayContext localItemDisplayContext = paramBoolean ? ItemDisplayContext.FIRST_PERSON_LEFT_HAND : ItemDisplayContext.FIRST_PERSON_RIGHT_HAND;
         minecraft.getItemModelResolver().updateForLiving(localItemStackRenderState, paramItemStack, localItemDisplayContext, paramAbstractClientPlayer);
         localItemStackRenderState.submit(paramPoseStack, paramSubmitNodeCollector, paramInt, OverlayTexture.NO_OVERLAY, 0);
      }
   }

   private void c() {
      if (minecraft.player != null) {
         boolean localBoolean = minecraft.options.keyUse.isDown();
         if (this.v > 0) {
            localBoolean = true;
         }

         if (this.settingOnlyKillAura.getValue()) {
            localBoolean = this.v > 0;
         }

         this.u = localBoolean;
      }
   }

   private void q() {
      this.x = this.w;
      float localFloat = this.r() ? 1.0F : 0.0F;
      this.w = this.w + Mth.clamp(localFloat - this.w, -0.4F, 0.4F);
   }

   private boolean r() {
      if (!this.isEnabled()) {
         return false;
      } else {
         LocalPlayer localLocalPlayer = minecraft.player;
         if (localLocalPlayer == null) {
            return false;
         } else if (!InventoryItemUtils.a(localLocalPlayer.getMainHandItem())) {
            return false;
         } else {
            boolean localBoolean = false;
            if (localLocalPlayer.isUsingItem() && localLocalPlayer.getUsedItemHand() == InteractionHand.OFF_HAND && !localLocalPlayer.getOffhandItem().is(Items.SHIELD)) {
               localBoolean = true;
            }

            boolean localBoolean2 = this.v > 0;
            if (this.settingOnlyKillAura.getValue()) {
               return localBoolean2;
            } else if (localBoolean2) {
               return true;
            } else {
               return localBoolean ? false : minecraft.options.keyUse.isDown() || this.u;
            }
         }
      }
   }

   private void a(PoseStack paramPoseStack, float paramFloat, float paramFloat2, float paramFloat3, int paramInt) {
      float localFloat = Mth.lerp(paramFloat, this.x, this.w);
      if (this.settingCustomEquippedProgress.getValue()) {
         paramFloat2 *= this.settingEquippedProgress.getValue();
         localFloat *= this.settingEquippedProgress.getValue();
      }

      paramPoseStack.translate(this.settingPositionX.getValue(), this.settingPositionY.getValue(), this.settingPositionZ.getValue());
      paramPoseStack.translate((float)paramInt * 0.56F, -0.52F + paramFloat2 * -0.6F, -0.72F);
      float localFloat2 = Mth.sin(paramFloat3 * paramFloat3 * (float) Math.PI);
      float localFloat3 = Mth.sin(Mth.sqrt(paramFloat3) * (float) Math.PI);
      paramPoseStack.mulPose(Axis.YP.rotation((float)paramInt * (45.0F + localFloat2 * -20.0F) * (float) Math.PI / 180.0F));
      paramPoseStack.mulPose(Axis.ZP.rotation((float)paramInt * localFloat3 * -10.0F * (float) Math.PI / 180.0F));
      paramPoseStack.mulPose(Axis.XP.rotation(localFloat3 * -80.0F * (float) Math.PI / 180.0F));
      paramPoseStack.mulPose(Axis.YP.rotation((float)paramInt * -45.0F * (float) Math.PI / 180.0F));
      paramPoseStack.scale(0.9F, 0.9F, 0.9F);
      paramPoseStack.translate(-0.2F, 0.126F, 0.2F);
      paramPoseStack.mulPose(Axis.XP.rotation(-1.7845992F));
      paramPoseStack.mulPose(Axis.YP.rotation((float)paramInt * 15.0F * (float) Math.PI / 180.0F));
      paramPoseStack.mulPose(Axis.ZP.rotation((float)paramInt * 80.0F * (float) Math.PI / 180.0F));
   }

   private Boolean s() {
      return this.settingCustomEquippedProgress.getValue();
   }
}
