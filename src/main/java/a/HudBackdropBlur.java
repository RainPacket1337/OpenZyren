package a;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.IntDoubleImmutablePair;
import net.minecraft.client.Minecraft;
import org.slf4j.Logger;

public class HudBackdropBlur {
   private static final Logger logger = LogUtils.getLogger();
   private static ShaderProgram b;
   private static ShaderProgram c;
   private static ShaderProgram d;
   private static final MillisTimer timer = new MillisTimer();
   private static final FramebufferHandle[] f = new FramebufferHandle[6];
   private static final PostProcessMask g = new PostProcessMask();
   private static final IntDoubleImmutablePair[] h = new IntDoubleImmutablePair[]{
      IntDoubleImmutablePair.of(1, 1.25),
      IntDoubleImmutablePair.of(1, 2.25),
      IntDoubleImmutablePair.of(2, 2.0),
      IntDoubleImmutablePair.of(2, 3.0),
      IntDoubleImmutablePair.of(2, 4.25),
      IntDoubleImmutablePair.of(3, 2.5),
      IntDoubleImmutablePair.of(3, 3.25),
      IntDoubleImmutablePair.of(3, 4.25),
      IntDoubleImmutablePair.of(3, 5.5),
      IntDoubleImmutablePair.of(4, 3.25),
      IntDoubleImmutablePair.of(4, 4.0),
      IntDoubleImmutablePair.of(4, 5.0),
      IntDoubleImmutablePair.of(4, 6.0),
      IntDoubleImmutablePair.of(4, 7.25),
      IntDoubleImmutablePair.of(4, 8.25),
      IntDoubleImmutablePair.of(5, 4.5),
      IntDoubleImmutablePair.of(5, 5.25),
      IntDoubleImmutablePair.of(5, 6.25),
      IntDoubleImmutablePair.of(5, 7.25),
      IntDoubleImmutablePair.of(5, 8.5)
   };
   private static int i = -1;
   private static int j = -1;
   private static boolean k = false;

   public static void a(PoseStack paramPoseStack, float paramFloat, int paramInt) {
      if (!k && paramPoseStack != null) {
         Minecraft localMinecraft = Minecraft.getInstance();
         if (localMinecraft.level != null) {
            RenderTarget localRenderTarget = localMinecraft.getMainRenderTarget();
            int localInt = Math.max(1, localRenderTarget.width);
            int localInt2 = Math.max(1, localRenderTarget.height);
            int localInt3 = OpenGlState.i();
            int localInt4 = OpenGlState.j();
            if (localInt3 > 0 && localInt4 > 0 && a() && g.a(localInt, localInt2)) {
               IntDoubleImmutablePair localIntDoubleImmutablePair = h[Math.max(0, Math.min(h.length - 1, paramInt))];
               int localInt5 = localIntDoubleImmutablePair.leftInt();
               double localDouble = localIntDoubleImmutablePair.rightDouble();
               OpenGlStateSnapshot localOpenGlStateSnapshot = OpenGlState.h();
               boolean localBoolean = false;

               try {
                  OpenGlState.t();
                  OpenGlState.b(false);
                  OpenGlState.a(true, true, true, true);
                  if (i != localInt || j != localInt2) {
                     for (int index = 0; index < f.length; index++) {
                        f[index].a(Math.max(1, localInt >> index), Math.max(1, localInt2 >> index));
                     }

                     i = localInt;
                     j = localInt2;
                  }

                  SharedMeshBuilder.a(paramPoseStack);
                  localBoolean = true;
                  if (timer.a((double)(1000.0F / Math.max(1.0F, paramFloat)))) {
                     a(paramPoseStack, f[0], localInt4, b, localDouble);

                     for (int index2 = 0; index2 < localInt5; index2++) {
                        a(paramPoseStack, f[index2 + 1], f[index2].c, b, localDouble);
                     }

                     for (int index3 = localInt5; index3 >= 1; index3--) {
                        a(paramPoseStack, f[index3 - 1], f[index3].c, c, localDouble);
                     }

                     timer.a();
                  }

                  a(localInt3, localInt, localInt2);
                  OpenGlState.n();
                  OpenGlState.a(false);
                  OpenGlState.o();
                  OpenGlState.g();
                  a(paramPoseStack, localInt3, localInt, localInt2, EventPhase.BLUR, f[0], 1.0F);
                  a(paramPoseStack, localInt3, localInt, localInt2, EventPhase.BLUR_TARGETHUD, f[0], 1.0F);
               } catch (Throwable caughtThrowable) {
                  k = true;
                  logger.error("HUD backdrop blur failed and has been disabled for this session", caughtThrowable);
               } finally {
                  try {
                     OpenGlState.p();
                     OpenGlState.g();
                     if (localBoolean) {
                        SharedMeshBuilder.c();
                     }
                  } catch (Throwable caughtThrowable2) {
                  }

                  try {
                     OpenGlState.a(localOpenGlStateSnapshot);
                     OpenGlState.w();
                  } catch (Throwable caughtThrowable3) {
                  }
               }
            }
         }
      }
   }

   private static boolean a() {
      if (b != null) {
         return true;
      } else {
         try {
            b = new ShaderProgram("blur.vert", "blur_down.frag");
            c = new ShaderProgram("blur.vert", "blur_up.frag");
            d = new ShaderProgram("blur.vert", "blur_apply.frag");

            for (int index = 0; index < f.length; index++) {
               f[index] = new FramebufferHandle();
            }

            SharedMeshBuilder.a();
            return true;
         } catch (Throwable caughtThrowable) {
            b = null;
            k = true;
            logger.error("Could not initialise the HUD backdrop blur shaders; effect disabled", caughtThrowable);
            return false;
         }
      }
   }

   private static void a(int paramInt, int paramInt2, int paramInt3) {
      OpenGlState.l(paramInt);
      OpenGlState.a(0, 0, paramInt2, paramInt3);
   }

   private static void a(PoseStack paramPoseStack, int paramInt, int paramInt2, int paramInt3, EventPhase paramEventPhase, FramebufferHandle paramFramebufferHandle, float paramFloat) {
      g.a(paramPoseStack, paramEventPhase);
      int localInt = g.a();
      if (localInt > 0) {
         a(paramInt, paramInt2, paramInt3);
         OpenGlState.o();
         OpenGlState.g();
         OpenGlState.n();
         OpenGlState.a(false);
         d.a();
         d.a("uTexture", 0);
         d.a("uMaskTexture", 1);
         d.a("uAlpha", (double)paramFloat);
         OpenGlState.c(paramFramebufferHandle.c, 0);
         OpenGlState.c(localInt, 1);
         SharedMeshBuilder.b(paramPoseStack);
         OpenGlState.w();
      }
   }

   private static void a(PoseStack paramPoseStack, FramebufferHandle paramFramebufferHandle, int paramInt, ShaderProgram paramShaderProgram, double paramDouble) {
      paramFramebufferHandle.d();
      paramFramebufferHandle.e();
      paramShaderProgram.a();
      OpenGlState.s(paramInt);
      paramShaderProgram.a("uTexture", 0);
      paramShaderProgram.a("uHalfTexelSize", 0.5 / (double)paramFramebufferHandle.e, 0.5 / (double)paramFramebufferHandle.f);
      paramShaderProgram.a("uOffset", paramDouble);
      if (paramShaderProgram == c) {
         paramShaderProgram.a("uAlpha", 1.0);
      }

      SharedMeshBuilder.b(paramPoseStack);
   }
}
