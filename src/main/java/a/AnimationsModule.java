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
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "Animations",
   c = "Old versions hitting animations with multiple styles",
   d = ModuleCategory.RENDER
)
public class AnimationsModule extends Module {
   public final cm__636d m = cI__6349.a(this, "Position X").a(0.0F).b(-1.0F).c(1.0F).d(0.01F).a().d();
   public final cm__636d o = cI__6349.a(this, "Position Y").a(0.0F).b(-1.0F).c(1.0F).d(0.01F).a().d();
   public final cm__636d p = cI__6349.a(this, "Position Z").a(0.0F).b(-1.0F).c(1.0F).d(0.01F).a().d();
   public final cl__636c q = cI__6349.a(this, "Custom Equipped Progress").a(false).a().c();
   public final cm__636d r = cI__6349.a(this, "Equipped Progress").a(1.0F).d(0.01F).b(0.0F).c(1.0F).a(this::s).a().d();
   public final cl__636c s = cI__6349.a(this, "Only KillAura").a(false).a().c();
   private static final int t = 4;
   private boolean u;
   private int v;
   private float w;
   private float x;
   private boolean y;

   @Override
   public void e() {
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
   public void f() {
      this.v = 0;
      if (this.y) {
         NeoForge.EVENT_BUS.unregister(this);
         this.y = false;
      }
   }

   @b
   public void a(dQ__6451 var1) {
      if (var1.a() == n__6e.PRE && b.player != null) {
         if (this.v > 0) {
            this.v--;
         }

         this.c();
         this.q();
      }
   }

   @b
   public void a(W__57 var1) {
      if (var1.e() == n__6e.POST && b.player != null && var1.c() != null) {
         KillAuraModule var2 = (KillAuraModule)NavenClient.b().h().a(KillAuraModule.class);
         if (var2 != null && var2.m() && KillAuraModule.r == var1.c()) {
            this.v = 4;
         }
      }
   }

   @SubscribeEvent
   public void a(RenderHandEvent var1) {
      if (this.m() && b.player != null && b.level != null) {
         if (var1.getHand() == InteractionHand.MAIN_HAND && this.r()) {
            var1.setCanceled(true);
            this.a(
               var1.getPartialTick(),
               var1.getEquipProgress(),
               var1.getSwingProgress(),
               var1.getItemStack(),
               var1.getPoseStack(),
               var1.getSubmitNodeCollector(),
               var1.getPackedLight()
            );
         }
      }
   }

   private void a(float var1, float var2, float var3, ItemStack var4, PoseStack var5, SubmitNodeCollector var6, int var7) {
      LocalPlayer var8 = b.player;
      if (var8 != null && !var4.isEmpty()) {
         HumanoidArm var9 = var8.getMainArm();
         int var10 = var9 == HumanoidArm.RIGHT ? 1 : -1;
         boolean var11 = var9 != HumanoidArm.RIGHT;
         var5.pushPose();
         this.a(var5, var1, var2, var3, var10);
         this.a(var8, var4, var11, var5, var6, var7);
         var5.popPose();
      }
   }

   private void a(AbstractClientPlayer var1, ItemStack var2, boolean var3, PoseStack var4, SubmitNodeCollector var5, int var6) {
      if (!var2.isEmpty()) {
         ItemStackRenderState var7 = new ItemStackRenderState();
         ItemDisplayContext var8 = var3 ? ItemDisplayContext.FIRST_PERSON_LEFT_HAND : ItemDisplayContext.FIRST_PERSON_RIGHT_HAND;
         b.getItemModelResolver().updateForLiving(var7, var2, var8, var1);
         var7.submit(var4, var5, var6, OverlayTexture.NO_OVERLAY, 0);
      }
   }

   private void c() {
      if (b.player != null) {
         boolean var1 = b.options.keyUse.isDown();
         if (this.v > 0) {
            var1 = true;
         }

         if (this.s.l()) {
            var1 = this.v > 0;
         }

         this.u = var1;
      }
   }

   private void q() {
      this.x = this.w;
      float var1 = this.r() ? 1.0F : 0.0F;
      this.w = this.w + Mth.clamp(var1 - this.w, -0.4F, 0.4F);
   }

   private boolean r() {
      if (!this.m()) {
         return false;
      } else {
         LocalPlayer var1 = b.player;
         if (var1 == null) {
            return false;
         } else if (!b4.a(var1.getMainHandItem())) {
            return false;
         } else {
            boolean var2 = false;
            if (var1.isUsingItem() && var1.getUsedItemHand() == InteractionHand.OFF_HAND && !var1.getOffhandItem().is(Items.SHIELD)) {
               var2 = true;
            }

            boolean var3 = this.v > 0;
            if (this.s.l()) {
               return var3;
            } else if (var3) {
               return true;
            } else {
               return var2 ? false : b.options.keyUse.isDown() || this.u;
            }
         }
      }
   }

   private void a(PoseStack var1, float var2, float var3, float var4, int var5) {
      float var6 = Mth.lerp(var2, this.x, this.w);
      if (this.q.l()) {
         var3 *= this.r.p();
         var6 *= this.r.p();
      }

      var1.translate(this.m.p(), this.o.p(), this.p.p());
      var1.translate((float)var5 * 0.56F, -0.52F + var3 * -0.6F, -0.72F);
      float var7 = Mth.sin(var4 * var4 * (float) Math.PI);
      float var8 = Mth.sin(Mth.sqrt(var4) * (float) Math.PI);
      var1.mulPose(Axis.YP.rotation((float)var5 * (45.0F + var7 * -20.0F) * (float) Math.PI / 180.0F));
      var1.mulPose(Axis.ZP.rotation((float)var5 * var8 * -10.0F * (float) Math.PI / 180.0F));
      var1.mulPose(Axis.XP.rotation(var8 * -80.0F * (float) Math.PI / 180.0F));
      var1.mulPose(Axis.YP.rotation((float)var5 * -45.0F * (float) Math.PI / 180.0F));
      var1.scale(0.9F, 0.9F, 0.9F);
      var1.translate(-0.2F, 0.126F, 0.2F);
      var1.mulPose(Axis.XP.rotation(-1.7845992F));
      var1.mulPose(Axis.YP.rotation((float)var5 * 15.0F * (float) Math.PI / 180.0F));
      var1.mulPose(Axis.ZP.rotation((float)var5 * 80.0F * (float) Math.PI / 180.0F));
   }

   private Boolean s() {
      return this.q.l();
   }
}
