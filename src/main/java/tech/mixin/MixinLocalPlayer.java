package tech.mixin;

import a.NavenClient;
import a.MovementPacketEvent;
import a.PlayerUpdateEvent;
import a.Event;
import a.PlayerTickEvent;
import a.SlowdownEvent;
import a.EventPhase;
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

   public MixinLocalPlayer(ClientLevel paramClientLevel, GameProfile paramGameProfile) {
      super(paramClientLevel, paramGameProfile);
   }

   @Inject(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/AbstractClientPlayer;tick()V",
         shift = Shift.BEFORE
      )}
   )
   public void injectUpdateEvent(CallbackInfo paramCallbackInfo) {
      NavenClient.getInstance().getEventBus().post((Event)(new PlayerUpdateEvent()));
      NavenClient.getInstance().getEventBus().post((Event)(new PlayerTickEvent()));
   }

   @Overwrite
   private void sendPosition() {
      MovementPacketEvent localMovementPacketEvent = new MovementPacketEvent(EventPhase.PRE, this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot(), this.onGround());
      NavenClient.getInstance().getEventBus().post((Event)localMovementPacketEvent);
      if (localMovementPacketEvent.isCancelled()) {
         NavenClient.getInstance().getEventBus().post((Event)(new MovementPacketEvent(EventPhase.POST, localMovementPacketEvent.getYaw(), localMovementPacketEvent.getPitch())));
      } else {
         this.sendIsSprintingIfNeeded();
         if (this.isControlledCamera()) {
            double localDouble = localMovementPacketEvent.getX() - this.xLast;
            double localDouble2 = localMovementPacketEvent.getY() - this.yLast;
            double localDouble3 = localMovementPacketEvent.getZ() - this.zLast;
            double localDouble4 = (double)(localMovementPacketEvent.getYaw() - this.yRotLast);
            double localDouble5 = (double)(localMovementPacketEvent.getPitch() - this.xRotLast);
            this.positionReminder++;
            boolean localBoolean = Mth.lengthSquared(localDouble, localDouble2, localDouble3) > Mth.square(2.0E-4) || this.positionReminder >= 20;
            boolean localBoolean2 = localDouble4 != 0.0 || localDouble5 != 0.0;
            if (this.isPassenger()) {
               Vec3 localVec3 = this.getDeltaMovement();
               this.connection.send(new PosRot(localVec3.x, -999.0, localVec3.z, localMovementPacketEvent.getYaw(), localMovementPacketEvent.getPitch(), localMovementPacketEvent.isOnGround(), this.horizontalCollision));
               localBoolean = false;
            } else if (localBoolean && localBoolean2) {
               this.connection.send(new PosRot(localMovementPacketEvent.getX(), localMovementPacketEvent.getY(), localMovementPacketEvent.getZ(), localMovementPacketEvent.getYaw(), localMovementPacketEvent.getPitch(), localMovementPacketEvent.isOnGround(), this.horizontalCollision));
            } else if (localBoolean) {
               this.connection.send(new Pos(localMovementPacketEvent.getX(), localMovementPacketEvent.getY(), localMovementPacketEvent.getZ(), localMovementPacketEvent.isOnGround(), this.horizontalCollision));
            } else if (localBoolean2) {
               this.connection.send(new Rot(localMovementPacketEvent.getYaw(), localMovementPacketEvent.getPitch(), localMovementPacketEvent.isOnGround(), this.horizontalCollision));
            } else if (this.lastOnGround != localMovementPacketEvent.isOnGround()) {
               this.connection.send(new StatusOnly(localMovementPacketEvent.isOnGround(), this.horizontalCollision));
            }

            if (localBoolean) {
               this.xLast = localMovementPacketEvent.getX();
               this.yLast = localMovementPacketEvent.getY();
               this.zLast = localMovementPacketEvent.getZ();
               this.positionReminder = 0;
            }

            if (localBoolean2) {
               this.yRotLast = localMovementPacketEvent.getYaw();
               this.xRotLast = localMovementPacketEvent.getPitch();
            }

            this.lastOnGround = localMovementPacketEvent.isOnGround();
            this.autoJumpEnabled = (Boolean)this.minecraft.options.autoJump().get();
         }

         NavenClient.getInstance().getEventBus().post((Event)(new MovementPacketEvent(EventPhase.POST, localMovementPacketEvent.getYaw(), localMovementPacketEvent.getPitch())));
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
   public boolean onSlowdown(LocalPlayer paramLocalPlayer) {
      SlowdownEvent localSlowdownEvent = new SlowdownEvent(paramLocalPlayer.isUsingItem());
      NavenClient.getInstance().getEventBus().post((Event)localSlowdownEvent);
      return localSlowdownEvent.isSlowdown();
   }
}
