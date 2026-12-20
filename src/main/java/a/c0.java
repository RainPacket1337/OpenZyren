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
import tech.naven.c.a.b;

final class c0 {
   @b
   public void a(R__52 var1) {
      if (VelocityModule.v.player != null && VelocityModule.v.level != null) {
         try {
            VelocityModule.v();
            Packet var2 = var1.c();
            if (var2 instanceof ClientboundSetEntityMotionPacket var3) {
               if (var3.getId() == VelocityModule.v.player.getId()) {
                  VelocityModule.B = (long)VelocityModule.v.player.tickCount;
               }
            } else if (var2 instanceof ClientboundExplodePacket var4) {
               Optional var5 = var4.playerKnockback();
               if (var5.isPresent()) {
                  Vec3 var6 = (Vec3)var5.get();
                  if (var6.x != 0.0 && var6.y != 0.0 && var6.z != 0.0) {
                     VelocityModule.B = (long)VelocityModule.v.player.tickCount;
                  }
               }
            }
         } catch (Throwable var7) {
            VelocityModule.d(var7);
         }
      }
   }

   @b
   public void a(V__56 var1) {
      if (var1.c() == n__6e.SEND && VelocityModule.v.player != null && VelocityModule.v.level != null) {
         try {
            VelocityModule.v();
            Packet var2 = var1.e();
            if (var2 instanceof ServerboundSetCarriedItemPacket) {
               VelocityModule.D = true;
            } else if (var2 instanceof ServerboundSwingPacket) {
               VelocityModule.F = true;
            } else if (var2 instanceof ServerboundInteractPacket) {
               VelocityModule.E = true;
            } else if (var2 instanceof ServerboundUseItemOnPacket || var2 instanceof ServerboundUseItemPacket || var2 instanceof ServerboundPlayerActionPacket) {
               VelocityModule.G = true;
            } else {
               label38:
               if (!(var2 instanceof ServerboundContainerClickPacket) && !(var2 instanceof ServerboundContainerClosePacket)) {
                  if (var2 instanceof ServerboundPlayerCommandPacket var3 && var3.getAction() == Action.OPEN_INVENTORY) {
                     break label38;
                  }

                  if (var2 instanceof ServerboundMovePlayerPacket) {
                     VelocityModule.t();
                  }

                  return;
               }

               VelocityModule.H = true;
            }
         } catch (Throwable var4) {
            VelocityModule.d(var4);
         }
      }
   }

   @b
   public void a(df__6466 var1) {
      VelocityModule.s();
      VelocityModule.u();
   }
}
