package a;

import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import tech.naven.c.a.Subscribe;

public class RotationManager {
   private static final Minecraft client = Minecraft.getInstance();
   public static ClientVector2 c;
   public static ClientVector2 d;
   public static ClientVector2 e;
   public static ClientVector2 f;
   public static boolean g = false;

   public static void a(ClientVector2 paramClientVector2) {
      c = paramClientVector2;
   }

   @Subscribe
   public void onWorldChange(WorldChangeEvent paramWorldChangeEvent) {
      d = null;
      c = null;
   }

   @Subscribe(4)
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
      if (paramClientTickEvent.getPhase() == EventPhase.PRE && client.player != null) {
         KillAuraModule localKillAuraModule = (KillAuraModule)NavenClient.getInstance().getModuleManager().getModule(KillAuraModule.class);
         ScaffoldModule localScaffoldModule = (ScaffoldModule)NavenClient.getInstance().getModuleManager().getModule(ScaffoldModule.class);
         CrystalAuraModule localCrystalAuraModule = (CrystalAuraModule)NavenClient.getInstance().getModuleManager().getModule(CrystalAuraModule.class);
         AutoMLGModule localAutoMLGModule = (AutoMLGModule)NavenClient.getInstance().getModuleManager().getModule(AutoMLGModule.class);

         AimAssistModule localAimAssistModule;
         try {
            localAimAssistModule = (AimAssistModule)NavenClient.getInstance().getModuleManager().getModule(AimAssistModule.class);
         } catch (ModuleNotFoundException caughtModuleNotFoundException) {
            localAimAssistModule = null;
         }

         LongJumpModule localLongJumpModule = (LongJumpModule)NavenClient.getInstance().getModuleManager().getModule(LongJumpModule.class);
         AutoThrowModule localAutoThrowModule = (AutoThrowModule)NavenClient.getInstance().getModuleManager().getModule(AutoThrowModule.class);
         HelperModule localHelperModule = (HelperModule)NavenClient.getInstance().getModuleManager().getModule(HelperModule.class);
         g = true;
         if (localAutoMLGModule.isEnabled() && localAutoMLGModule.o) {
            a(new ClientVector2(client.player.getYRot(), 90.0F));
         } else if (localLongJumpModule.isEnabled() && LongJumpModule.rotation != null) {
            a(LongJumpModule.rotation.a());
         } else if (localCrystalAuraModule.isEnabled() && CrystalAuraModule.screenPosition != null) {
            a(new ClientVector2(CrystalAuraModule.screenPosition.x, CrystalAuraModule.screenPosition.y));
         } else if (localScaffoldModule.isEnabled() && localScaffoldModule.p != null) {
            a(new ClientVector2(localScaffoldModule.p.x, localScaffoldModule.p.y));
         } else if (localHelperModule.isEnabled() && localHelperModule.screenPosition != null) {
            a(new ClientVector2(localHelperModule.screenPosition.x, localHelperModule.screenPosition.y));
         } else if (localAutoThrowModule.isEnabled() && localAutoThrowModule.screenPosition != null) {
            a(new ClientVector2(localAutoThrowModule.screenPosition.getX(), localAutoThrowModule.screenPosition.getY()));
         } else if (localKillAuraModule != null && localKillAuraModule.isEnabled() && KillAuraModule.r != null && KillAuraModule.screenPosition != null) {
            a(new ClientVector2(KillAuraModule.screenPosition.x, KillAuraModule.screenPosition.y));
         } else if (localAimAssistModule == null || !localAimAssistModule.isEnabled() || !localAimAssistModule.y) {
            g = false;
         } else if (localAimAssistModule.z) {
            a(new ClientVector2(localAimAssistModule.screenPosition.x, localAimAssistModule.screenPosition.y));
         }
      }
   }

   @Subscribe
   public void onLivingEntityRenderRotation(LivingEntityRenderRotationEvent paramLivingEntityRenderRotationEvent) {
      if (e != null && f != null) {
         paramLivingEntityRenderRotationEvent.setYaw(e.x);
         paramLivingEntityRenderRotationEvent.setPreviousYaw(f.x);
         paramLivingEntityRenderRotationEvent.setPitch(e.y);
         paramLivingEntityRenderRotationEvent.setPreviousPitch(f.y);
      }
   }

   @Subscribe(4)
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (paramMovementPacketEvent.getPhase() == EventPhase.PRE) {
         if (c == null || d == null) {
            c = d = new ClientVector2(client.player.getYRot(), client.player.getXRot());
         }

         f = e;
         float localFloat = c.x;
         float localFloat2 = c.y;
         if (!Float.isNaN(localFloat) && !Float.isNaN(localFloat2) && g) {
            paramMovementPacketEvent.setYaw(localFloat);
            paramMovementPacketEvent.setPitch(localFloat2);
         }

         ScaffoldModule localScaffoldModule;
         e = (localScaffoldModule = (ScaffoldModule)NavenClient.getInstance().getModuleManager().getModule(ScaffoldModule.class)).isEnabled() && localScaffoldModule.r.isMode("Normal") && localScaffoldModule.y.getValue() && localScaffoldModule.settingHideSnapRotation.getValue()
            ? localScaffoldModule.q
            : new ClientVector2(paramMovementPacketEvent.getYaw(), paramMovementPacketEvent.getPitch());
         d = new ClientVector2(paramMovementPacketEvent.getYaw(), paramMovementPacketEvent.getPitch());
      }
   }

   @Subscribe
   public void onMoveInput(MoveInputEvent paramMoveInputEvent) {
      if (g && c != null) {
         float localFloat = c.x;
         MovementDirectionUtils.a(paramMoveInputEvent, localFloat);
      }
   }

   @Subscribe
   public void onEntityRotation(EntityRotationEvent paramEntityRotationEvent) {
      if (c != null && paramEntityRotationEvent.entity == client.player && g) {
         paramEntityRotationEvent.setYaw(c.x);
         paramEntityRotationEvent.setPitch(c.y);
      }
   }

   @Subscribe
   public void onUseItemRayTrace(UseItemRayTraceEvent paramUseItemRayTraceEvent) {
      if (c != null && g) {
         paramUseItemRayTraceEvent.setYaw(c.x);
         paramUseItemRayTraceEvent.setPitch(c.y);
      }
   }

   @Subscribe
   public void onEntityMovementYaw(EntityMovementYawEvent paramEntityMovementYawEvent) {
      if (g && c != null) {
         paramEntityMovementYawEvent.setYaw(c.x);
      }
   }

   @Subscribe
   public void onJumpYaw(JumpYawEvent paramJumpYawEvent) {
      if (g && c != null) {
         paramJumpYawEvent.setYaw(c.x);
      }
   }

   @Subscribe(0)
   public void onUseItemPacket(UseItemPacketEvent paramUseItemPacketEvent) {
      if (g && c != null) {
         if (paramUseItemPacketEvent.getPacket() instanceof PosRot localPosRot) {
            paramUseItemPacketEvent.setPacket(new PosRot(localPosRot.getX(0.0), localPosRot.getY(0.0), localPosRot.getZ(0.0), c.getX(), c.getY(), localPosRot.isOnGround(), localPosRot.horizontalCollision()));
         } else if (paramUseItemPacketEvent.getPacket() instanceof ServerboundUseItemPacket localServerboundUseItemPacket) {
            paramUseItemPacketEvent.setPacket(new ServerboundUseItemPacket(localServerboundUseItemPacket.getHand(), localServerboundUseItemPacket.getSequence(), c.getX(), c.getY()));
         }
      }
   }

   @Subscribe
   public void onFallFlyingPitch(FallFlyingPitchEvent paramFallFlyingPitchEvent) {
      if (c != null) {
         paramFallFlyingPitchEvent.setPitch(c.y);
      }
   }

   @Subscribe
   public void onPlayerMovementYaw(PlayerMovementYawEvent paramPlayerMovementYawEvent) {
      if (c != null) {
         paramPlayerMovementYawEvent.setYaw(c.x);
      }
   }
}
