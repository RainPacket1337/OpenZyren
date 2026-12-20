package tech.mixin;

import a.NavenClient;
import a.Z__5a;
import a.bx__6278;
import a.c2;
import a.cy__6379;
import a.dI__6449;
import a.n__6e;
import com.mojang.authlib.GameProfile;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.StatusOnly;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({LocalPlayer.class})
public abstract class MixinLocalPlayer extends AbstractClientPlayer {
   @Shadow
   private boolean wasSprinting;
   @Shadow
   @Final
   public ClientPacketListener connection;
   @Shadow
   private double xLast;
   @Shadow
   private double yLast;
   @Shadow
   private double zLast;
   @Shadow
   private float yRotLast;
   @Shadow
   private float xRotLast;
   @Shadow
   private int positionReminder;
   @Shadow
   private boolean lastOnGround;
   @Shadow
   private boolean autoJumpEnabled;
   @Shadow
   @Final
   protected Minecraft minecraft;

   @Shadow
   protected abstract boolean isControlledCamera();

   @Shadow
   protected abstract void sendIsSprintingIfNeeded();

   public MixinLocalPlayer(ClientLevel var1, GameProfile var2) {
      super(var1, var2);
   }

   @Inject(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/AbstractClientPlayer;tick()V",
         shift = Shift.BEFORE
      )}
   )
   public void injectUpdateEvent(CallbackInfo var1) {
      NavenClient.b().c().a((c2)(new bx__6278()));
      NavenClient.b().c().a((c2)(new cy__6379()));
   }

   @Overwrite
   private void sendPosition() {
      Z__5a var1 = new Z__5a(n__6e.PRE, this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot(), this.onGround());
      NavenClient.b().c().a((c2)var1);
      if (var1.b()) {
         NavenClient.b().c().a((c2)(new Z__5a(n__6e.POST, var1.h(), var1.i())));
      } else {
         this.sendIsSprintingIfNeeded();
         if (this.isControlledCamera()) {
            double var2 = var1.e() - this.xLast;
            double var4 = var1.f() - this.yLast;
            double var6 = var1.g() - this.zLast;
            double var8 = (double)(var1.h() - this.yRotLast);
            double var10 = (double)(var1.i() - this.xRotLast);
            this.positionReminder++;
            boolean var12 = Mth.lengthSquared(var2, var4, var6) > Mth.square(2.0E-4) || this.positionReminder >= 20;
            boolean var13 = var8 != 0.0 || var10 != 0.0;
            if (this.isPassenger()) {
               Vec3 var14 = this.getDeltaMovement();
               this.connection.send(new PosRot(var14.x, -999.0, var14.z, var1.h(), var1.i(), var1.j(), this.horizontalCollision));
               var12 = false;
            } else if (var12 && var13) {
               this.connection.send(new PosRot(var1.e(), var1.f(), var1.g(), var1.h(), var1.i(), var1.j(), this.horizontalCollision));
            } else if (var12) {
               this.connection.send(new Pos(var1.e(), var1.f(), var1.g(), var1.j(), this.horizontalCollision));
            } else if (var13) {
               this.connection.send(new Rot(var1.h(), var1.i(), var1.j(), this.horizontalCollision));
            } else if (this.lastOnGround != var1.j()) {
               this.connection.send(new StatusOnly(var1.j(), this.horizontalCollision));
            }

            if (var12) {
               this.xLast = var1.e();
               this.yLast = var1.f();
               this.zLast = var1.g();
               this.positionReminder = 0;
            }

            if (var13) {
               this.yRotLast = var1.h();
               this.xRotLast = var1.i();
            }

            this.lastOnGround = var1.j();
            this.autoJumpEnabled = (Boolean)this.minecraft.options.autoJump().get();
         }

         NavenClient.b().c().a((c2)(new Z__5a(n__6e.POST, var1.h(), var1.i())));
      }
   }

   @Redirect(
      method = {"aiStep"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;isUsingItem()Z",
         ordinal = 0
      )
   )
   public boolean onSlowdown(LocalPlayer var1) {
      dI__6449 var2 = new dI__6449(var1.isUsingItem());
      NavenClient.b().c().a((c2)var2);
      return var2.a();
   }
}
