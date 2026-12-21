package a;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ServerboundPongPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "Stuck",
   description = "Stuck in air!",
   category = ModuleCategory.MOVEMENT
)
public class StuckModule extends Module {
   int m = 0;
   Packet<?> o;
   float p;
   float q;
   boolean r = false;
   Queue<ServerboundPongPacket> s = new ConcurrentLinkedQueue<>();

   @Override
   public void onEnable() {
      this.m = 0;
      this.o = null;
      this.p = RotationManager.c.x;
      this.q = RotationManager.c.y;
      this.r = false;
   }

   @Override
   public void setEnabled(boolean paramBoolean) {
      if (minecraft.player != null) {
         if (paramBoolean) {
            super.setEnabled(true);
         } else if (this.m == 3) {
            super.setEnabled(false);
         } else {
            this.r = true;
         }
      }
   }

   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      Module localModule = NavenClient.getInstance().getModuleManager().getModule(ScaffoldModule.class);
      if (localModule.isEnabled()) {
         localModule.toggle();
      } else if (paramMovementPacketEvent.getPhase() == EventPhase.PRE) {
         minecraft.player.setDeltaMovement(0.0, 0.0, 0.0);
         if (this.m == 1) {
            this.m = 2;
            float localFloat = minecraft.player.getYRot();
            float localFloat2 = minecraft.player.getXRot();
            if (this.c() && (this.p != localFloat || this.q != localFloat2)) {
               PacketMonitor.a(new Rot(localFloat, localFloat2, minecraft.player.onGround(), minecraft.player.horizontalCollision));

               while (!this.s.isEmpty()) {
                  PacketMonitor.a((Packet<?>)this.s.poll());
               }

               this.p = localFloat;
               this.q = localFloat2;
            }

            PacketMonitor.a(this.o);
         }

         if (this.r) {
            PacketMonitor.a(new Pos(minecraft.player.getX() + 1337.0, minecraft.player.getY(), minecraft.player.getZ() + 1337.0, minecraft.player.onGround(), minecraft.player.horizontalCollision));

            while (!this.s.isEmpty()) {
               PacketMonitor.a((Packet<?>)this.s.poll());
            }

            this.r = false;
         }
      }
   }

   private static boolean a(ItemStack paramItemStack) {
      return paramItemStack.is(Items.MUSHROOM_STEW) || paramItemStack.is(Items.RABBIT_STEW) || paramItemStack.is(Items.BEETROOT_SOUP) || paramItemStack.is(Items.SUSPICIOUS_STEW);
   }

   private boolean c() {
      if (this.o instanceof ServerboundUseItemPacket localServerboundUseItemPacket) {
         ItemStack localItemStack = minecraft.player.getItemInHand(localServerboundUseItemPacket.getHand());
         return !a(localItemStack) && !(localItemStack.getItem() instanceof BowItem);
      } else {
         return this.o instanceof ServerboundPlayerActionPacket localServerboundPlayerActionPacket
            ? localServerboundPlayerActionPacket.getAction() == Action.RELEASE_USE_ITEM && minecraft.player.getUseItem().getItem() instanceof BowItem
            : false;
      }
   }

   @Subscribe
   public void onMoveInput(MoveInputEvent paramMoveInputEvent) {
      paramMoveInputEvent.setForward(0.0F);
      paramMoveInputEvent.setStrafe(0.0F);
      paramMoveInputEvent.setJumping(false);
      paramMoveInputEvent.setSneaking(false);
   }

   @Subscribe
   public void onWorldChange(WorldChangeEvent paramWorldChangeEvent) {
      this.m = 3;
      this.o = null;
      this.toggle();
   }

   @Subscribe(1)
   public void onMonitoredPacket(MonitoredPacketEvent paramMonitoredPacketEvent) {
      if (paramMonitoredPacketEvent.getPacket() instanceof ServerboundMovePlayerPacket) {
         paramMonitoredPacketEvent.setCancelled(true);
      } else if (paramMonitoredPacketEvent.getPacket() instanceof ServerboundPongPacket) {
         this.s.offer((ServerboundPongPacket)paramMonitoredPacketEvent.getPacket());
         paramMonitoredPacketEvent.setCancelled(true);
      } else if (paramMonitoredPacketEvent.getPacket() instanceof ServerboundUseItemPacket || paramMonitoredPacketEvent.getPacket() instanceof ServerboundPlayerActionPacket) {
         this.o = paramMonitoredPacketEvent.getPacket();
         this.m = 1;
         paramMonitoredPacketEvent.setCancelled(true);
      } else if (paramMonitoredPacketEvent.getPacket() instanceof ClientboundPlayerPositionPacket) {
         while (!this.s.isEmpty()) {
            PacketMonitor.a((Packet<?>)this.s.poll());
         }

         this.m = 3;
         this.toggle();
      }
   }
}
