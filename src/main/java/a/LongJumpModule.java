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
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "LongJump",
   d = ModuleCategory.MOVEMENT,
   c = "Allows you to use fireball longjump"
)
public class LongJumpModule extends Module {
   public static cA__6341 m = null;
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
            Packet var1 = this.D.poll();
            if (var1 != null && b.getConnection() != null) {
               var1.handle(b.getConnection());
            }
         } catch (Exception var2) {
            var2.printStackTrace();
         }
      }
   }

   private void c(int var1) {
      if (var1 < this.C.size()) {
         int var2 = this.C.get(var1);
         int var3 = 0;

         while (!this.D.isEmpty() && var3 <= var2) {
            try {
               Packet var4 = this.D.poll();
               if (var4 != null && b.getConnection() != null) {
                  var4.handle(b.getConnection());
               }

               var3++;
            } catch (Exception var5) {
               var5.printStackTrace();
            }
         }

         for (int var6 = var1 + 1; var6 < this.C.size(); var6++) {
            this.C.set(var6, this.C.get(var6) - (var2 + 1));
         }
      }
   }

   private int q() {
      for (int var1 = 0; var1 < 9; var1++) {
         ItemStack var2 = b.player.getInventory().getItem(var1);
         if (!var2.isEmpty() && var2.getItem() == Items.FIRE_CHARGE) {
            return var1;
         }
      }

      return -1;
   }

   private int r() {
      int var1 = 0;

      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = b.player.getInventory().getItem(var2);
         if (var3.getItem() == Items.FIRE_CHARGE) {
            var1 += var3.getCount();
         }
      }

      return var1;
   }

   private int s() {
      int var1 = this.q();
      if (var1 == -1) {
         bU__6255.a("§cNo FireBall!");
         this.a(false);
      }

      return var1;
   }

   @Override
   public void e() {
      this.c();
      this.q = 0;
      this.p = true;
      this.r = -1;
      this.o = false;
      this.s = false;
      this.u = false;
      m = null;
      this.t = false;
      this.v = false;
      this.w = false;
      this.x = 0L;
      this.y = 0;
      this.z = 0;
      this.A = 0;
      this.B = 0;
      this.C.clear();
      bU__6255.a("§aLongJump enabled! Press Mouse4 to jump & use fireball, Mouse5 to release each knockback");
   }

   @Override
   public void f() {
      this.c();
      if (this.r != -1 && b.player != null) {
         dT__6454.b(b.player.getInventory(), this.r);
      }

      b.options.keyUse.setDown(false);
      b.options.keyJump.setDown(false);
      m = null;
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
      super.f();
   }

   @b
   public void a(bx__6278 var1) {
      if (this.m()) {
         if (this.t) {
            this.a(false);
         } else {
            if (this.p) {
               if (!cO__634f.a()) {
                  this.o = true;
               }

               this.p = false;
            }

            boolean var2 = GLFW.glfwGetMouseButton(b.getWindow().handle(), 3) == 1;
            if (var2 && !this.v) {
               this.v = true;
               if (!this.u && this.q == 0) {
                  int var3 = this.s();
                  if (var3 != -1) {
                     this.r = b.player.getInventory().getSelectedSlot();
                     dT__6454.b(b.player.getInventory(), var3);
                     this.q = 1;
                     bU__6255.a("§eStarting fireball usage #" + (this.y + 1));
                  }
               }
            } else if (!var2) {
               this.v = false;
            }

            boolean var4 = GLFW.glfwGetMouseButton(b.getWindow().handle(), 4) == 1;
            if (var4 && !this.w) {
               this.w = true;
               if (this.s && this.B < this.z) {
                  bU__6255.a("§aReleasing " + (this.B + 1) + "/" + this.z);
                  this.c(this.B);
                  this.B++;
                  if (this.B >= this.z) {
                     bU__6255.a("§aAll released! Stopping LongJump.");
                     this.s = false;
                     this.a(false);
                  }
               } else if (!this.s) {
                  bU__6255.a("§cNo intercepted packets");
                  this.a(false);
               } else {
                  bU__6255.a("§cAll already released");
               }
            } else if (!var4) {
               this.w = false;
            }
         }
      }
   }

   @b
   public void a(dz__647a var1) {
      if (this.m()) {
         int var2 = b.getWindow().getGuiScaledWidth();
         int var3 = b.getWindow().getGuiScaledHeight();
         String var4;
         if (this.s) {
            int var5 = this.D.size();
            long var6 = System.currentTimeMillis();
            long var8 = var6 - this.x;
            var4 = String.format("§eIntercepting: %d packets | Time: %.1fs | Press Mouse5 (%d/%d)", var5, (float)var8 / 1000.0F, this.B, this.z);
         } else if (this.u) {
            var4 = "§aUsing fireball #" + this.y;
         } else {
            var4 = "§bWaiting for input | Mouse4: Jump & use fireball | Mouse5: Release";
         }

         float var10 = (float)var2 / 2.0F - (float)b.font.width(var4) / 2.0F;
         float var11 = (float)var3 / 2.0F + 20.0F;
         var1.b().drawString(b.font, var4, (int)var10, (int)var11, -1);
      }
   }

   @b
   public void a(V__56 var1) {
      if (this.m() && b.level != null) {
         if (this.s && var1.c() == n__6e.RECEIVE) {
            Packet var4 = var1.e();
            if (var4 instanceof ClientboundPlayerPositionPacket) {
               this.t = true;
               var1.a(true);
            } else {
               if (var4 instanceof ClientboundSetEntityMotionPacket var5 && var5.getId() == b.player.getId()) {
                  this.z++;
                  this.C.add(this.D.size());
                  b.execute(this::w);
               }

               var1.a(true);
               this.D.add(var4);
            }
         } else if (var1.e() instanceof ClientboundSetEntityMotionPacket var2
            && var1.c() == n__6e.RECEIVE
            && var2.getId() == b.player.getId()
            && this.y > 0
            && !this.s) {
            this.z++;
            this.C.add(this.D.size());
            b.execute(this::v);
            var1.a(true);
            this.D.add(var1.e());
            this.s = true;
            this.x = System.currentTimeMillis();
            b.execute(LongJumpModule::u);
         }
      } else if (this.s) {
         b.execute(this::t);
      }
   }

   @b
   public void a(Z__5a var1) {
      if (this.m()) {
         if (var1.c() == n__6e.PRE) {
            if (this.q > 0) {
               if (this.q == 1) {
                  this.y++;
                  bU__6255.a("§aJumping for fireball #" + this.y);
                  b.options.keyJump.setDown(true);
                  float var2;
                  float var3;
                  if (!this.o) {
                     var2 = b.player.getYRot() - 180.0F;
                     var3 = 88.0F;
                  } else {
                     var2 = b.player.getYRot();
                     var3 = 90.0F;
                  }

                  m = new cA__6341(var2, var3);
               }

               if (this.q >= 2) {
                  this.q = 0;
                  int var4 = this.s();
                  if (var4 != -1) {
                     dT__6454.b(b.player.getInventory(), var4);
                     this.A = this.r();
                     b.options.keyUse.setDown(true);
                     this.u = true;
                     bU__6255.a("§eFireball #" + this.y + " started, initial count: " + this.A);
                  } else {
                     this.a(false);
                  }
               }

               if (this.q != 0) {
                  this.q++;
               }
            }
         } else if (this.u) {
            int var5 = this.r();
            if (var5 < this.A) {
               b.options.keyUse.setDown(false);
               b.options.keyJump.setDown(false);
               m = null;
               this.u = false;
               bU__6255.a("§eFireball #" + this.y + " used! Count: " + this.A + " -> " + var5 + ", waiting for next input");
            } else if (this.q() == -1) {
               b.options.keyUse.setDown(false);
               b.options.keyJump.setDown(false);
               m = null;
               this.u = false;
               bU__6255.a("§cNo more fireballs available!");
            }
         }
      }
   }

   private void t() {
      this.c();
      this.s = false;
   }

   private static void u() {
      bU__6255.a("§ePacket interception started, press Mouse5 to release each");
   }

   private void v() {
      bU__6255.a("§eReceived #" + this.z + ", starting packet interception");
   }

   private void w() {
      bU__6255.a("§e" + this.z + " received");
   }
}
