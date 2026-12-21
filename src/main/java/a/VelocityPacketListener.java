package a;

import java.util.Optional;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.world.phys.Vec3;
import tech.naven.c.a.Subscribe;

final class VelocityPacketListener {
   @Subscribe
   public void onIncomingPacket(IncomingPacketEvent paramIncomingPacketEvent) {
      if (VelocityModule.client.player != null && VelocityModule.client.level != null) {
         try {
            VelocityModule.v();
            Packet localPacket = paramIncomingPacketEvent.getPacket();
            if (localPacket instanceof ClientboundSetEntityMotionPacket localClientboundSetEntityMotionPacket) {
               if (localClientboundSetEntityMotionPacket.getId() == VelocityModule.client.player.getId()) {
                  VelocityModule.B = (long)VelocityModule.client.player.tickCount;
               }
            } else if (localPacket instanceof ClientboundExplodePacket localClientboundExplodePacket) {
               Optional localOptional = localClientboundExplodePacket.playerKnockback();
               if (localOptional.isPresent()) {
                  Vec3 localVec3 = (Vec3)localOptional.get();
                  if (localVec3.x != 0.0 && localVec3.y != 0.0 && localVec3.z != 0.0) {
                     VelocityModule.B = (long)VelocityModule.client.player.tickCount;
                  }
               }
            }
         } catch (Throwable caughtThrowable) {
            VelocityModule.d(caughtThrowable);
         }
      }
   }

   @Subscribe
   public void onMonitoredPacket(MonitoredPacketEvent paramMonitoredPacketEvent) {
      if (paramMonitoredPacketEvent.getPhase() == EventPhase.SEND && VelocityModule.client.player != null && VelocityModule.client.level != null) {
         try {
            VelocityModule.v();
            Packet localPacket = paramMonitoredPacketEvent.getPacket();
            if (localPacket instanceof ServerboundSetCarriedItemPacket) {
               VelocityModule.D = true;
            } else if (localPacket instanceof ServerboundSwingPacket) {
               VelocityModule.F = true;
            } else if (localPacket instanceof ServerboundInteractPacket) {
               VelocityModule.E = true;
            } else if (localPacket instanceof ServerboundUseItemOnPacket || localPacket instanceof ServerboundUseItemPacket || localPacket instanceof ServerboundPlayerActionPacket) {
               VelocityModule.G = true;
            } else {
               label38:
               if (!(localPacket instanceof ServerboundContainerClickPacket) && !(localPacket instanceof ServerboundContainerClosePacket)) {
                  if (localPacket instanceof ServerboundPlayerCommandPacket localServerboundPlayerCommandPacket && localServerboundPlayerCommandPacket.getAction() == Action.OPEN_INVENTORY) {
                     break label38;
                  }

                  if (localPacket instanceof ServerboundMovePlayerPacket) {
                     VelocityModule.t();
                  }

                  return;
               }

               VelocityModule.H = true;
            }
         } catch (Throwable caughtThrowable) {
            VelocityModule.d(caughtThrowable);
         }
      }
   }

   @Subscribe
   public void onWorldChange(WorldChangeEvent paramWorldChangeEvent) {
      VelocityModule.s();
      VelocityModule.u();
   }
}
