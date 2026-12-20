package a;

import java.lang.reflect.Field;
import java.util.Random;
import net.minecraft.client.gui.screens.ProgressScreen;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ServerboundPongPacket;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.StatusOnly;
import sun.misc.Unsafe;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "Disabler",
   d = ModuleCategory.MISC,
   c = "Disables some checks of the anti cheat."
)
public class DisablerModule extends Module {
   public cl__636c m = cI__6349.a(this, "Grim Bad PacketsA").a(true).a().c();
   public cl__636c o = cI__6349.a(this, "Grim Duplicate RotPlace").a(true).a().c();
   public cl__636c p = cI__6349.a(this, "ACA Fast Switch").a(true).a().c();
   public cl__636c q = cI__6349.a(this, "ACA Inventory Frequency").a(false).a().c();
   public cl__636c r = cI__6349.a(this, "ACA Aim Step").a(true).a().c();
   public cl__636c s = cI__6349.a(this, "ACA Perfect Rotation").a(true).a().c();
   public cl__636c t = cI__6349.a(this, "Themis Blink").a(true).a().c();
   public cl__636c u = cI__6349.a(this, "Only Remote Server").a(false).a().c();
   public cl__636c v = cI__6349.a(this, "Logging").a(false).a().c();
   private int w = -1;
   private long x;
   private boolean y;
   private long z;
   private Packet<?> A;
   private long B;
   private long C;
   private int D;
   private float E;
   private float F;
   private float G;
   private float H;
   private float I;
   private float J;
   private float K;
   private float L;
   private boolean M;
   private boolean N;
   private final Random O = new Random();
   private static final double[] P = new double[]{
      0.0, 5.625, 11.25, 16.875, 22.5, 28.125, 33.75, 39.375, 45.0, 50.625, 56.25, 61.875, 67.5, 73.125, 78.75, 84.375, 90.0
   };
   private static final double Q = 1.0E-10;
   private static final Unsafe R;

   private void d(String var1) {
      if (this.m()) {
         if (this.v.l()) {
            bU__6255.a("[Disabler] " + var1);
         }
      }
   }

   private void c() {
      this.w = -1;
      this.x = 0L;
      this.y = false;
      this.A = null;
      this.B = 0L;
      this.E = 0.0F;
      this.F = 0.0F;
      this.G = 0.0F;
      this.H = 0.0F;
      this.I = 0.0F;
      this.J = 0.0F;
      this.K = 0.0F;
      this.L = 0.0F;
      this.M = false;
   }

   @Override
   public void e() {
      this.c();
   }

   @Override
   public void f() {
      this.c();
      this.N = false;
   }

   private void a(Packet<?> var1) {
      if (b.player != null && b.getConnection() != null) {
         bk__626b.a(var1);
      }
   }

   private boolean q() {
      if (b.player == null) {
         return false;
      } else {
         return !b.player.isSpectator() && b.player.isAlive() && !b.player.isDeadOrDying() ? b.screen instanceof ProgressScreen : true;
      }
   }

   private static float a(float var0) {
      if (var0 > 90.0F) {
         return 90.0F;
      } else {
         return var0 < -90.0F ? -90.0F : var0;
      }
   }

   private static float b(float var0) {
      while (var0 > 180.0F) {
         var0 -= 360.0F;
      }

      while (var0 < -180.0F) {
         var0 += 360.0F;
      }

      return var0;
   }

   private static boolean a(double var0, double var2) {
      if (var0 == 0.0) {
         return Math.abs(var2) <= 1.0E-10;
      } else {
         double var4 = var2 / var0;
         return Math.abs(var4 - (double)Math.round(var4)) <= 1.0E-10;
      }
   }

   private static boolean a(double var0) {
      return Math.abs(var0) <= 1.0E-10 || a(360.0, var0);
   }

   private static boolean b(double var0) {
      if (!Double.isInfinite(var0) && !Double.isNaN(var0)) {
         for (double var5 : P) {
            if (a(var5, var0)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean a(float var1, float var2) {
      if (this.E == 0.0F && this.F == 0.0F) {
         return false;
      } else {
         double var3 = (double)Math.abs(b(var1 - this.E));
         double var5 = (double)Math.abs(var2 - this.F);
         boolean var7 = var3 < 1.0E-5 && var5 > 1.0;
         boolean var8 = var5 < 1.0E-5 && var3 > 1.0;
         return var7 || var8;
      }
   }

   private float[] b(float var1, float var2) {
      double var3 = (double)Math.abs(b(var1 - this.E));
      double var5 = (double)Math.abs(var2 - this.F);
      float var7 = var1;
      float var8 = var2;
      if (var3 < 1.0E-5 && var5 > 1.0) {
         var7 = this.E + (float)(this.O.nextGaussian() * 0.001);
      }

      if (var5 < 1.0E-5 && var3 > 1.0) {
         var8 = this.F + (float)(this.O.nextGaussian() * 0.001);
      }

      return new float[]{var7, var8};
   }

   private float[] c(float var1, float var2) {
      if (this.E == 0.0F && this.F == 0.0F) {
         return new float[]{var1, var2};
      } else {
         double var3 = (double)Math.abs(b(var1 - this.E));
         double var5 = (double)Math.abs(var2 - this.F);
         float var7 = var1;
         float var8 = var2;
         if (!a(var3) && b(var3)) {
            var7 = var1 + (float)(this.O.nextGaussian() * 0.005);
         }

         if (!a(var5) && b(var5)) {
            var8 = var2 + (float)(this.O.nextGaussian() * 0.005);
         }

         return new float[]{var7, var8};
      }
   }

   private boolean r() {
      return b.player == null ? false : b.player.getDeltaMovement().lengthSqr() > 0.001;
   }

   private static boolean a(int var0, int var1) {
      return var0 == 0 && var1 == 8 || var0 == 8 && var1 == 0;
   }

   private void b(int var1, int var2) {
      int var3 = Math.abs(var1 - var2);
      if (var3 > 1 && !a(var1, var2)) {
         int var4 = var1 > var2 ? -1 : 1;

         for (int var5 = var1 + var4; var5 != var2; var5 += var4) {
            if (var5 >= 0 && var5 <= 8) {
               this.a(new ServerboundSetCarriedItemPacket(var5));
               this.d("Sent intermediate slot: " + var5);
            }
         }
      }
   }

   @b(3)
   public void a(V__56 var1) {
      if (this.m()) {
         if (b.player != null) {
            if (!b.isSingleplayer() || !this.u.l()) {
               Packet var2 = var1.e();
               if (var2 instanceof ClientboundLoginPacket) {
                  this.c();
               } else if (this.q()) {
                  this.c();
               } else {
                  if (this.A != null && System.currentTimeMillis() - this.z > this.B) {
                     Packet var3 = this.A;
                     this.a(var3);
                     this.d("InventoryFrequency: Released stored close packet");
                     this.A = null;
                  }

                  if (var2 instanceof ClientboundOpenScreenPacket) {
                     this.x = System.currentTimeMillis();
                     this.y = true;
                     this.d("Inventory opened at: " + this.x);
                  }

                  if (var2 instanceof ServerboundSetCarriedItemPacket) {
                     int var5 = ((ServerboundSetCarriedItemPacket)var2).getSlot();
                     if (this.m.l() && var5 == this.w && var5 != -1) {
                        this.d("BadPacketsA: Cancelled duplicate slot packet: " + var5);
                        var1.a(true);
                        return;
                     }

                     if (this.p.l() && this.w != -1 && var5 != this.w) {
                        this.b(this.w, var5);
                     }

                     this.w = var5;
                     this.d("Processed slot switch: " + this.w + " -> " + var5);
                  }

                  if (this.q.l() && var2 instanceof ServerboundContainerClosePacket && this.y) {
                     long var6 = System.currentTimeMillis() - this.x;
                     if (var6 <= 150L) {
                        this.A = var2;
                        this.B = 151L - var6;
                        this.z = System.currentTimeMillis();
                        this.y = false;
                        this.d("InventoryFrequency: Storing close packet, will send after " + this.B + "ms");
                        var1.a(true);
                        return;
                     }

                     this.y = false;
                     this.d("InventoryFrequency: Allowed close packet after " + var6 + "ms");
                  }

                  if (this.t.l()) {
                     if (System.currentTimeMillis() - this.C > 200L) {
                        if (this.D == 0) {
                           this.a(new ServerboundPongPacket(0));
                        }

                        this.C = System.currentTimeMillis();
                        this.D = 0;
                     }

                     if (var2 instanceof StatusOnly || var2 instanceof ServerboundPongPacket) {
                        this.D++;
                     }
                  }

                  if (var2 instanceof ServerboundUseItemOnPacket && this.M) {
                     this.K = this.G;
                     this.L = this.H;
                     this.M = false;
                  }

                  if (var1.c() == n__6e.SEND && var2 instanceof ServerboundMovePlayerPacket var7 && var7.hasRotation()) {
                     this.b(var7);
                  }
               }
            }
         }
      }
   }

   private void b(ServerboundMovePlayerPacket var1) {
      float var2 = var1.getYRot(0.0F);
      float var3 = var1.getXRot(0.0F);
      boolean var4 = false;
      if (this.o.l()) {
         float var5 = this.I;
         float var6 = this.J;
         this.I = var2;
         this.J = var3;
         this.G = Math.abs(this.I - var5);
         this.H = Math.abs(this.J - var6);
         this.M = true;
         if (this.G > 2.0F && (double)Math.abs(this.G - this.K) < 1.0E-4) {
            float var7 = 0.001F + this.O.nextFloat() * 0.009F;
            var2 = this.I - var7;
            var4 = true;
            this.d("DuplicateRotPlace: Modified yaw from " + this.I + " to " + var2 + " (yawDiff: " + Math.abs(this.G - this.K) + ")");
         }

         if (this.H > 2.0F && (double)Math.abs(this.H - this.L) < 1.0E-4) {
            float var10 = 0.001F + this.O.nextFloat() * 0.009F;
            var3 = a(this.J - var10);
            var4 = true;
            this.d("DuplicateRotPlace: Modified pitch from " + this.J + " to " + var3 + " (pitchDiff: " + Math.abs(this.H - this.L) + ")");
         }
      }

      if (this.r.l() && this.a(var2, var3)) {
         float[] var8 = this.b(var2, var3);
         var2 = var8[0];
         var3 = var8[1];
         var4 = true;
      }

      if (this.s.l()) {
         float[] var9 = this.c(var2, var3);
         if (var9[0] != var2 || var9[1] != var3) {
            var2 = var9[0];
            var3 = var9[1];
            var4 = true;
            this.d("PerfectRotation: Modified rotation");
         }
      }

      if (var4) {
         this.d(var2, var3);
         a(var1, var2);
         b(var1, a(var3));
      }

      this.E = var1.getYRot(0.0F);
      this.F = var1.getXRot(0.0F);
   }

   private void d(float var1, float var2) {
      if (!this.N && this.v.l()) {
         KillAuraModule var3 = (KillAuraModule)NavenClient.b().h().a(KillAuraModule.class);
         if (var3 != null && var3.m() && KillAuraModule.r != null) {
            this.N = true;
            bU__6255.a("[Disabler] KillAura rotation patched: yaw=" + var1 + " pitch=" + var2);
         }
      }
   }

   public static float c(ServerboundMovePlayerPacket var0) {
      return var0.getYRot(0.0F);
   }

   public static float d(ServerboundMovePlayerPacket var0) {
      return var0.getXRot(0.0F);
   }

   public static void a(ServerboundMovePlayerPacket var0, float var1) {
      a(var0, "yRot", var1);
   }

   public static void b(ServerboundMovePlayerPacket var0, float var1) {
      a(var0, "xRot", var1);
   }

   private static void a(ServerboundMovePlayerPacket var0, String var1, float var2) {
      try {
         Field var3 = a(var0.getClass(), var1);
         R.putFloat(var0, R.objectFieldOffset(var3), var2);
      } catch (Exception var4) {
         dg__6467.a.error("Failed to set " + var1 + " field", var4);
         var4.printStackTrace();
      }
   }

   private static Field a(Class<?> var0, String... var1) {
      if (var0 != null && var1 != null && var1.length != 0) {
         Exception var2 = null;

         for (Class var3 = var0; var3 != null; var3 = var3.getSuperclass()) {
            for (String var7 : var1) {
               if (var7 != null) {
                  try {
                     Field var8 = var3.getDeclaredField(var7);
                     var8.setAccessible(true);
                     if ((var8.getModifiers() & 16) != 0) {
                        R.putInt(var8, (long)R.arrayBaseOffset(boolean[].class), var8.getModifiers() & -17);
                     }

                     return var8;
                  } catch (Exception var9) {
                     var2 = var9;
                  }
               }
            }
         }

         throw new d_(var2);
      } else {
         throw new IllegalArgumentException("Class and fieldNames must not be null or empty");
      }
   }

   static {
      try {
         Field var0 = Unsafe.class.getDeclaredField("theUnsafe");
         var0.setAccessible(true);
         R = (Unsafe)var0.get(null);
      } catch (Exception var1) {
         throw new RuntimeException(var1);
      }
   }
}
