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
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "Disabler",
   category = ModuleCategory.MISC,
   description = "Disables some checks of the anti cheat."
)
public class DisablerModule extends Module {
   public BooleanValue settingGrimBadPacketsA = ValueBuilder.create(this, "Grim Bad PacketsA").defaultValue(true).build().asBoolean();
   public BooleanValue settingGrimDuplicateRotPlace = ValueBuilder.create(this, "Grim Duplicate RotPlace").defaultValue(true).build().asBoolean();
   public BooleanValue settingACAFastSwitch = ValueBuilder.create(this, "ACA Fast Switch").defaultValue(true).build().asBoolean();
   public BooleanValue settingACAInventoryFrequency = ValueBuilder.create(this, "ACA Inventory Frequency").defaultValue(false).build().asBoolean();
   public BooleanValue settingACAAimStep = ValueBuilder.create(this, "ACA Aim Step").defaultValue(true).build().asBoolean();
   public BooleanValue settingACAPerfectRotation = ValueBuilder.create(this, "ACA Perfect Rotation").defaultValue(true).build().asBoolean();
   public BooleanValue settingThemisBlink = ValueBuilder.create(this, "Themis Blink").defaultValue(true).build().asBoolean();
   public BooleanValue settingOnlyRemoteServer = ValueBuilder.create(this, "Only Remote Server").defaultValue(false).build().asBoolean();
   public BooleanValue settingLogging = ValueBuilder.create(this, "Logging").defaultValue(false).build().asBoolean();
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
   private final Random random = new Random();
   private static final double[] P = new double[]{
      0.0, 5.625, 11.25, 16.875, 22.5, 28.125, 33.75, 39.375, 45.0, 50.625, 56.25, 61.875, 67.5, 73.125, 78.75, 84.375, 90.0
   };
   private static final double Q = 1.0E-10;
   private static final Unsafe R;

   private void d(String paramString) {
      if (this.isEnabled()) {
         if (this.settingLogging.getValue()) {
            ChatMessages.a("[Disabler] " + paramString);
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
   public void onEnable() {
      this.c();
   }

   @Override
   public void onDisable() {
      this.c();
      this.N = false;
   }

   private void a(Packet<?> paramPacket) {
      if (minecraft.player != null && minecraft.getConnection() != null) {
         PacketMonitor.a(paramPacket);
      }
   }

   private boolean q() {
      if (minecraft.player == null) {
         return false;
      } else {
         return !minecraft.player.isSpectator() && minecraft.player.isAlive() && !minecraft.player.isDeadOrDying() ? minecraft.screen instanceof ProgressScreen : true;
      }
   }

   private static float a(float paramFloat) {
      if (paramFloat > 90.0F) {
         return 90.0F;
      } else {
         return paramFloat < -90.0F ? -90.0F : paramFloat;
      }
   }

   private static float b(float paramFloat) {
      while (paramFloat > 180.0F) {
         paramFloat -= 360.0F;
      }

      while (paramFloat < -180.0F) {
         paramFloat += 360.0F;
      }

      return paramFloat;
   }

   private static boolean a(double paramDouble, double paramDouble2) {
      if (paramDouble == 0.0) {
         return Math.abs(paramDouble2) <= 1.0E-10;
      } else {
         double localDouble = paramDouble2 / paramDouble;
         return Math.abs(localDouble - (double)Math.round(localDouble)) <= 1.0E-10;
      }
   }

   private static boolean a(double paramDouble) {
      return Math.abs(paramDouble) <= 1.0E-10 || a(360.0, paramDouble);
   }

   private static boolean b(double paramDouble) {
      if (!Double.isInfinite(paramDouble) && !Double.isNaN(paramDouble)) {
         for (double localDouble : P) {
            if (a(localDouble, paramDouble)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean a(float paramFloat, float paramFloat2) {
      if (this.E == 0.0F && this.F == 0.0F) {
         return false;
      } else {
         double localDouble = (double)Math.abs(b(paramFloat - this.E));
         double localDouble2 = (double)Math.abs(paramFloat2 - this.F);
         boolean localBoolean = localDouble < 1.0E-5 && localDouble2 > 1.0;
         boolean localBoolean2 = localDouble2 < 1.0E-5 && localDouble > 1.0;
         return localBoolean || localBoolean2;
      }
   }

   private float[] b(float paramFloat, float paramFloat2) {
      double localDouble = (double)Math.abs(b(paramFloat - this.E));
      double localDouble2 = (double)Math.abs(paramFloat2 - this.F);
      float localFloat = paramFloat;
      float localFloat2 = paramFloat2;
      if (localDouble < 1.0E-5 && localDouble2 > 1.0) {
         localFloat = this.E + (float)(this.random.nextGaussian() * 0.001);
      }

      if (localDouble2 < 1.0E-5 && localDouble > 1.0) {
         localFloat2 = this.F + (float)(this.random.nextGaussian() * 0.001);
      }

      return new float[]{localFloat, localFloat2};
   }

   private float[] c(float paramFloat, float paramFloat2) {
      if (this.E == 0.0F && this.F == 0.0F) {
         return new float[]{paramFloat, paramFloat2};
      } else {
         double localDouble = (double)Math.abs(b(paramFloat - this.E));
         double localDouble2 = (double)Math.abs(paramFloat2 - this.F);
         float localFloat = paramFloat;
         float localFloat2 = paramFloat2;
         if (!a(localDouble) && b(localDouble)) {
            localFloat = paramFloat + (float)(this.random.nextGaussian() * 0.005);
         }

         if (!a(localDouble2) && b(localDouble2)) {
            localFloat2 = paramFloat2 + (float)(this.random.nextGaussian() * 0.005);
         }

         return new float[]{localFloat, localFloat2};
      }
   }

   private boolean r() {
      return minecraft.player == null ? false : minecraft.player.getDeltaMovement().lengthSqr() > 0.001;
   }

   private static boolean a(int paramInt, int paramInt2) {
      return paramInt == 0 && paramInt2 == 8 || paramInt == 8 && paramInt2 == 0;
   }

   private void b(int paramInt, int paramInt2) {
      int localInt = Math.abs(paramInt - paramInt2);
      if (localInt > 1 && !a(paramInt, paramInt2)) {
         int localInt2 = paramInt > paramInt2 ? -1 : 1;

         for (int index = paramInt + localInt2; index != paramInt2; index += localInt2) {
            if (index >= 0 && index <= 8) {
               this.a(new ServerboundSetCarriedItemPacket(index));
               this.d("Sent intermediate slot: " + index);
            }
         }
      }
   }

   @Subscribe(3)
   public void onMonitoredPacket(MonitoredPacketEvent paramMonitoredPacketEvent) {
      if (this.isEnabled()) {
         if (minecraft.player != null) {
            if (!minecraft.isSingleplayer() || !this.settingOnlyRemoteServer.getValue()) {
               Packet localPacket = paramMonitoredPacketEvent.getPacket();
               if (localPacket instanceof ClientboundLoginPacket) {
                  this.c();
               } else if (this.q()) {
                  this.c();
               } else {
                  if (this.A != null && System.currentTimeMillis() - this.z > this.B) {
                     Packet localPacket2 = this.A;
                     this.a(localPacket2);
                     this.d("InventoryFrequency: Released stored close packet");
                     this.A = null;
                  }

                  if (localPacket instanceof ClientboundOpenScreenPacket) {
                     this.x = System.currentTimeMillis();
                     this.y = true;
                     this.d("Inventory opened at: " + this.x);
                  }

                  if (localPacket instanceof ServerboundSetCarriedItemPacket) {
                     int localInt = ((ServerboundSetCarriedItemPacket)localPacket).getSlot();
                     if (this.settingGrimBadPacketsA.getValue() && localInt == this.w && localInt != -1) {
                        this.d("BadPacketsA: Cancelled duplicate slot packet: " + localInt);
                        paramMonitoredPacketEvent.setCancelled(true);
                        return;
                     }

                     if (this.settingACAFastSwitch.getValue() && this.w != -1 && localInt != this.w) {
                        this.b(this.w, localInt);
                     }

                     this.w = localInt;
                     this.d("Processed slot switch: " + this.w + " -> " + localInt);
                  }

                  if (this.settingACAInventoryFrequency.getValue() && localPacket instanceof ServerboundContainerClosePacket && this.y) {
                     long localLong = System.currentTimeMillis() - this.x;
                     if (localLong <= 150L) {
                        this.A = localPacket;
                        this.B = 151L - localLong;
                        this.z = System.currentTimeMillis();
                        this.y = false;
                        this.d("InventoryFrequency: Storing close packet, will send after " + this.B + "ms");
                        paramMonitoredPacketEvent.setCancelled(true);
                        return;
                     }

                     this.y = false;
                     this.d("InventoryFrequency: Allowed close packet after " + localLong + "ms");
                  }

                  if (this.settingThemisBlink.getValue()) {
                     if (System.currentTimeMillis() - this.C > 200L) {
                        if (this.D == 0) {
                           this.a(new ServerboundPongPacket(0));
                        }

                        this.C = System.currentTimeMillis();
                        this.D = 0;
                     }

                     if (localPacket instanceof StatusOnly || localPacket instanceof ServerboundPongPacket) {
                        this.D++;
                     }
                  }

                  if (localPacket instanceof ServerboundUseItemOnPacket && this.M) {
                     this.K = this.G;
                     this.L = this.H;
                     this.M = false;
                  }

                  if (paramMonitoredPacketEvent.getPhase() == EventPhase.SEND && localPacket instanceof ServerboundMovePlayerPacket localServerboundMovePlayerPacket && localServerboundMovePlayerPacket.hasRotation()) {
                     this.b(localServerboundMovePlayerPacket);
                  }
               }
            }
         }
      }
   }

   private void b(ServerboundMovePlayerPacket paramServerboundMovePlayerPacket) {
      float localFloat = paramServerboundMovePlayerPacket.getYRot(0.0F);
      float localFloat2 = paramServerboundMovePlayerPacket.getXRot(0.0F);
      boolean localBoolean = false;
      if (this.settingGrimDuplicateRotPlace.getValue()) {
         float localFloat3 = this.I;
         float localFloat4 = this.J;
         this.I = localFloat;
         this.J = localFloat2;
         this.G = Math.abs(this.I - localFloat3);
         this.H = Math.abs(this.J - localFloat4);
         this.M = true;
         if (this.G > 2.0F && (double)Math.abs(this.G - this.K) < 1.0E-4) {
            float localFloat5 = 0.001F + this.random.nextFloat() * 0.009F;
            localFloat = this.I - localFloat5;
            localBoolean = true;
            this.d("DuplicateRotPlace: Modified yaw from " + this.I + " to " + localFloat + " (yawDiff: " + Math.abs(this.G - this.K) + ")");
         }

         if (this.H > 2.0F && (double)Math.abs(this.H - this.L) < 1.0E-4) {
            float localFloat6 = 0.001F + this.random.nextFloat() * 0.009F;
            localFloat2 = a(this.J - localFloat6);
            localBoolean = true;
            this.d("DuplicateRotPlace: Modified pitch from " + this.J + " to " + localFloat2 + " (pitchDiff: " + Math.abs(this.H - this.L) + ")");
         }
      }

      if (this.settingACAAimStep.getValue() && this.a(localFloat, localFloat2)) {
         float[] localFloatArray = this.b(localFloat, localFloat2);
         localFloat = localFloatArray[0];
         localFloat2 = localFloatArray[1];
         localBoolean = true;
      }

      if (this.settingACAPerfectRotation.getValue()) {
         float[] localFloatArray2 = this.c(localFloat, localFloat2);
         if (localFloatArray2[0] != localFloat || localFloatArray2[1] != localFloat2) {
            localFloat = localFloatArray2[0];
            localFloat2 = localFloatArray2[1];
            localBoolean = true;
            this.d("PerfectRotation: Modified rotation");
         }
      }

      if (localBoolean) {
         this.d(localFloat, localFloat2);
         a(paramServerboundMovePlayerPacket, localFloat);
         b(paramServerboundMovePlayerPacket, a(localFloat2));
      }

      this.E = paramServerboundMovePlayerPacket.getYRot(0.0F);
      this.F = paramServerboundMovePlayerPacket.getXRot(0.0F);
   }

   private void d(float paramFloat, float paramFloat2) {
      if (!this.N && this.settingLogging.getValue()) {
         KillAuraModule localKillAuraModule = (KillAuraModule)NavenClient.getInstance().getModuleManager().getModule(KillAuraModule.class);
         if (localKillAuraModule != null && localKillAuraModule.isEnabled() && KillAuraModule.r != null) {
            this.N = true;
            ChatMessages.a("[Disabler] KillAura rotation patched: yaw=" + paramFloat + " pitch=" + paramFloat2);
         }
      }
   }

   public static float c(ServerboundMovePlayerPacket paramServerboundMovePlayerPacket) {
      return paramServerboundMovePlayerPacket.getYRot(0.0F);
   }

   public static float d(ServerboundMovePlayerPacket paramServerboundMovePlayerPacket) {
      return paramServerboundMovePlayerPacket.getXRot(0.0F);
   }

   public static void a(ServerboundMovePlayerPacket paramServerboundMovePlayerPacket, float paramFloat) {
      a(paramServerboundMovePlayerPacket, "yRot", paramFloat);
   }

   public static void b(ServerboundMovePlayerPacket paramServerboundMovePlayerPacket, float paramFloat) {
      a(paramServerboundMovePlayerPacket, "xRot", paramFloat);
   }

   private static void a(ServerboundMovePlayerPacket paramServerboundMovePlayerPacket, String paramString, float paramFloat) {
      try {
         Field localField = a(paramServerboundMovePlayerPacket.getClass(), paramString);
         R.putFloat(paramServerboundMovePlayerPacket, R.objectFieldOffset(localField), paramFloat);
      } catch (Exception caughtException) {
         ConfigManager.logger.error("Failed to set " + paramString + " field", caughtException);
         caughtException.printStackTrace();
      }
   }

   private static Field a(Class<?> paramClass, String... paramStringArray) {
      if (paramClass != null && paramStringArray != null && paramStringArray.length != 0) {
         Exception localException = null;

         for (Class localClass = paramClass; localClass != null; localClass = localClass.getSuperclass()) {
            for (String localString : paramStringArray) {
               if (localString != null) {
                  try {
                     Field localField = localClass.getDeclaredField(localString);
                     localField.setAccessible(true);
                     if ((localField.getModifiers() & 16) != 0) {
                        R.putInt(localField, (long)R.arrayBaseOffset(boolean[].class), localField.getModifiers() & -17);
                     }

                     return localField;
                  } catch (Exception caughtException) {
                     localException = caughtException;
                  }
               }
            }
         }

         throw new WrappedException(localException);
      } else {
         throw new IllegalArgumentException("Class and fieldNames must not be null or empty");
      }
   }

   static {
      try {
         Field localField = Unsafe.class.getDeclaredField("theUnsafe");
         localField.setAccessible(true);
         R = (Unsafe)localField.get(null);
      } catch (Exception caughtException) {
         throw new RuntimeException(caughtException);
      }
   }
}
