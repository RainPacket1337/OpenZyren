package a;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.lwjgl.glfw.GLFW;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "LongJump",
   category = ModuleCategory.MOVEMENT,
   description = "Allows you to use fireball longjump"
)
public class LongJumpModule extends Module {
   public static Rotation rotation = null;
   private boolean o = false;
   private boolean p = false;
   private int q = 0;
   private int r = -1;
   private boolean s = false;
   private boolean t = false;
   private boolean u = false;
   private boolean v = false;
   private boolean w = false;
   private long x = 0L;
   private int y = 0;
   private int z = 0;
   private int A = 0;
   private int B = 0;
   private final List<Integer> C = new ArrayList<>();
   private final LinkedBlockingQueue<Packet<?>> D = new LinkedBlockingQueue<>();

   private void c() {
      while (!this.D.isEmpty()) {
         try {
            Packet localPacket = this.D.poll();
            if (localPacket != null && minecraft.getConnection() != null) {
               localPacket.handle(minecraft.getConnection());
            }
         } catch (Exception caughtException) {
            caughtException.printStackTrace();
         }
      }
   }

   private void c(int paramInt) {
      if (paramInt < this.C.size()) {
         int localInt = this.C.get(paramInt);
         int localInt2 = 0;

         while (!this.D.isEmpty() && localInt2 <= localInt) {
            try {
               Packet localPacket = this.D.poll();
               if (localPacket != null && minecraft.getConnection() != null) {
                  localPacket.handle(minecraft.getConnection());
               }

               localInt2++;
            } catch (Exception caughtException) {
               caughtException.printStackTrace();
            }
         }

         for (int index = paramInt + 1; index < this.C.size(); index++) {
            this.C.set(index, this.C.get(index) - (localInt + 1));
         }
      }
   }

   private int q() {
      for (int index = 0; index < 9; index++) {
         ItemStack localItemStack = minecraft.player.getInventory().getItem(index);
         if (!localItemStack.isEmpty() && localItemStack.getItem() == Items.FIRE_CHARGE) {
            return index;
         }
      }

      return -1;
   }

   private int r() {
      int localInt = 0;

      for (int index = 0; index < 9; index++) {
         ItemStack localItemStack = minecraft.player.getInventory().getItem(index);
         if (localItemStack.getItem() == Items.FIRE_CHARGE) {
            localInt += localItemStack.getCount();
         }
      }

      return localInt;
   }

   private int s() {
      int localInt = this.q();
      if (localInt == -1) {
         ChatMessages.a("§cNo FireBall!");
         this.setEnabled(false);
      }

      return localInt;
   }

   @Override
   public void onEnable() {
      this.c();
      this.q = 0;
      this.p = true;
      this.r = -1;
      this.o = false;
      this.s = false;
      this.u = false;
      rotation = null;
      this.t = false;
      this.v = false;
      this.w = false;
      this.x = 0L;
      this.y = 0;
      this.z = 0;
      this.A = 0;
      this.B = 0;
      this.C.clear();
      ChatMessages.a("§aLongJump enabled! Press Mouse4 to jump & use fireball, Mouse5 to release each knockback");
   }

   @Override
   public void onDisable() {
      this.c();
      if (this.r != -1 && minecraft.player != null) {
         InteractionUtils.b(minecraft.player.getInventory(), this.r);
      }

      minecraft.options.keyUse.setDown(false);
      minecraft.options.keyJump.setDown(false);
      rotation = null;
      this.u = false;
      this.t = false;
      this.v = false;
      this.w = false;
      this.x = 0L;
      this.y = 0;
      this.z = 0;
      this.A = 0;
      this.B = 0;
      this.C.clear();
      super.onDisable();
   }

   @Subscribe
   public void onPlayerUpdate(PlayerUpdateEvent paramPlayerUpdateEvent) {
      if (this.isEnabled()) {
         if (this.t) {
            this.setEnabled(false);
         } else {
            if (this.p) {
               if (!MovementDirectionUtils.a()) {
                  this.o = true;
               }

               this.p = false;
            }

            boolean localBoolean = GLFW.glfwGetMouseButton(minecraft.getWindow().handle(), 3) == 1;
            if (localBoolean && !this.v) {
               this.v = true;
               if (!this.u && this.q == 0) {
                  int localInt = this.s();
                  if (localInt != -1) {
                     this.r = minecraft.player.getInventory().getSelectedSlot();
                     InteractionUtils.b(minecraft.player.getInventory(), localInt);
                     this.q = 1;
                     ChatMessages.a("§eStarting fireball usage #" + (this.y + 1));
                  }
               }
            } else if (!localBoolean) {
               this.v = false;
            }

            boolean localBoolean2 = GLFW.glfwGetMouseButton(minecraft.getWindow().handle(), 4) == 1;
            if (localBoolean2 && !this.w) {
               this.w = true;
               if (this.s && this.B < this.z) {
                  ChatMessages.a("§aReleasing " + (this.B + 1) + "/" + this.z);
                  this.c(this.B);
                  this.B++;
                  if (this.B >= this.z) {
                     ChatMessages.a("§aAll released! Stopping LongJump.");
                     this.s = false;
                     this.setEnabled(false);
                  }
               } else if (!this.s) {
                  ChatMessages.a("§cNo intercepted packets");
                  this.setEnabled(false);
               } else {
                  ChatMessages.a("§cAll already released");
               }
            } else if (!localBoolean2) {
               this.w = false;
            }
         }
      }
   }

   @Subscribe
   public void onRenderHud(RenderHudEvent paramRenderHudEvent) {
      if (this.isEnabled()) {
         int localInt = minecraft.getWindow().getGuiScaledWidth();
         int localInt2 = minecraft.getWindow().getGuiScaledHeight();
         String localString;
         if (this.s) {
            int localInt3 = this.D.size();
            long localLong = System.currentTimeMillis();
            long localLong2 = localLong - this.x;
            localString = String.format("§eIntercepting: %d packets | Time: %.1fs | Press Mouse5 (%d/%d)", localInt3, (float)localLong2 / 1000.0F, this.B, this.z);
         } else if (this.u) {
            localString = "§aUsing fireball #" + this.y;
         } else {
            localString = "§bWaiting for input | Mouse4: Jump & use fireball | Mouse5: Release";
         }

         float localFloat = (float)localInt / 2.0F - (float)minecraft.font.width(localString) / 2.0F;
         float localFloat2 = (float)localInt2 / 2.0F + 20.0F;
         paramRenderHudEvent.getGuiGraphics().drawString(minecraft.font, localString, (int)localFloat, (int)localFloat2, -1);
      }
   }

   @Subscribe
   public void onMonitoredPacket(MonitoredPacketEvent paramMonitoredPacketEvent) {
      if (this.isEnabled() && minecraft.level != null) {
         if (this.s && paramMonitoredPacketEvent.getPhase() == EventPhase.RECEIVE) {
            Packet localPacket = paramMonitoredPacketEvent.getPacket();
            if (localPacket instanceof ClientboundPlayerPositionPacket) {
               this.t = true;
               paramMonitoredPacketEvent.setCancelled(true);
            } else {
               if (localPacket instanceof ClientboundSetEntityMotionPacket localClientboundSetEntityMotionPacket && localClientboundSetEntityMotionPacket.getId() == minecraft.player.getId()) {
                  this.z++;
                  this.C.add(this.D.size());
                  minecraft.execute(this::w);
               }

               paramMonitoredPacketEvent.setCancelled(true);
               this.D.add(localPacket);
            }
         } else if (paramMonitoredPacketEvent.getPacket() instanceof ClientboundSetEntityMotionPacket localClientboundSetEntityMotionPacket2
            && paramMonitoredPacketEvent.getPhase() == EventPhase.RECEIVE
            && localClientboundSetEntityMotionPacket2.getId() == minecraft.player.getId()
            && this.y > 0
            && !this.s) {
            this.z++;
            this.C.add(this.D.size());
            minecraft.execute(this::v);
            paramMonitoredPacketEvent.setCancelled(true);
            this.D.add(paramMonitoredPacketEvent.getPacket());
            this.s = true;
            this.x = System.currentTimeMillis();
            minecraft.execute(LongJumpModule::u);
         }
      } else if (this.s) {
         minecraft.execute(this::t);
      }
   }

   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (this.isEnabled()) {
         if (paramMovementPacketEvent.getPhase() == EventPhase.PRE) {
            if (this.q > 0) {
               if (this.q == 1) {
                  this.y++;
                  ChatMessages.a("§aJumping for fireball #" + this.y);
                  minecraft.options.keyJump.setDown(true);
                  float localFloat;
                  float localFloat2;
                  if (!this.o) {
                     localFloat = minecraft.player.getYRot() - 180.0F;
                     localFloat2 = 88.0F;
                  } else {
                     localFloat = minecraft.player.getYRot();
                     localFloat2 = 90.0F;
                  }

                  rotation = new Rotation(localFloat, localFloat2);
               }

               if (this.q >= 2) {
                  this.q = 0;
                  int localInt = this.s();
                  if (localInt != -1) {
                     InteractionUtils.b(minecraft.player.getInventory(), localInt);
                     this.A = this.r();
                     minecraft.options.keyUse.setDown(true);
                     this.u = true;
                     ChatMessages.a("§eFireball #" + this.y + " started, initial count: " + this.A);
                  } else {
                     this.setEnabled(false);
                  }
               }

               if (this.q != 0) {
                  this.q++;
               }
            }
         } else if (this.u) {
            int localInt2 = this.r();
            if (localInt2 < this.A) {
               minecraft.options.keyUse.setDown(false);
               minecraft.options.keyJump.setDown(false);
               rotation = null;
               this.u = false;
               ChatMessages.a("§eFireball #" + this.y + " used! Count: " + this.A + " -> " + localInt2 + ", waiting for next input");
            } else if (this.q() == -1) {
               minecraft.options.keyUse.setDown(false);
               minecraft.options.keyJump.setDown(false);
               rotation = null;
               this.u = false;
               ChatMessages.a("§cNo more fireballs available!");
            }
         }
      }
   }

   private void t() {
      this.c();
      this.s = false;
   }

   private static void u() {
      ChatMessages.a("§ePacket interception started, press Mouse5 to release each");
   }

   private void v() {
      ChatMessages.a("§eReceived #" + this.z + ", starting packet interception");
   }

   private void w() {
      ChatMessages.a("§e" + this.z + " received");
   }
}
