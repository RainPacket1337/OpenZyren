package a;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import org.slf4j.Logger;

public class BlurRenderer {
   private static final Logger logger = LogUtils.getLogger();
   private static final MillisTimer timer = new MillisTimer();
   private static FramebufferHandle c;
   private static FramebufferHandle d;
   private static final PostProcessMask e = new PostProcessMask();
   private static ShaderProgram f;
   private static int g = -1;
   private static int h = -1;
   private static boolean i = false;

   public static void a(PoseStack paramPoseStack, float paramFloat) {
      if (!i && paramPoseStack != null) {
         Minecraft localMinecraft = Minecraft.getInstance();
         if (localMinecraft.level != null) {
            RenderTarget localRenderTarget = localMinecraft.getMainRenderTarget();
            int localInt = Math.max(1, localRenderTarget.width);
            int localInt2 = Math.max(1, localRenderTarget.height);
            int localInt3 = OpenGlState.i();
            if (localInt3 > 0 && a() && e.a(localInt, localInt2)) {
               OpenGlStateSnapshot localOpenGlStateSnapshot = OpenGlState.h();
               boolean localBoolean = false;

               try {
                  OpenGlState.t();
                  OpenGlState.b(false);
                  OpenGlState.a(true, true, true, true);
                  if (g != localInt || h != localInt2) {
                     c.a(localInt, localInt2);
                     d.a(localInt, localInt2);
                     g = localInt;
                     h = localInt2;
                  }

                  boolean localBoolean2 = false;
                  if (timer.a((double)(1000.0F / Math.max(1.0F, paramFloat)))) {
                     localBoolean2 = true;
                     timer.a();
                  }

                  OpenGlState.o();
                  f.a();
                  f.a("u_Size", (double)localInt, (double)localInt2);
                  SharedMeshBuilder.a(paramPoseStack);
                  localBoolean = true;
                  if (localBoolean2) {
                     e.a(paramPoseStack, EventPhase.SHADOW);
                     int localInt4 = e.a();
                     if (localInt4 <= 0) {
                        localInt4 = 0;
                     }

                     c.d();
                     c.e();
                     OpenGlState.s(localInt4);
                     f.a("u_Direction", 1.0, 0.0);
                     SharedMeshBuilder.b(paramPoseStack);
                     d.d();
                     d.e();
                     OpenGlState.s(c.c);
                     f.a("u_Direction", 0.0, 1.0);
                     SharedMeshBuilder.b(paramPoseStack);
                     c.d();
                     c.e();
                     OpenGlState.s(d.c);
                     f.a("u_Direction", 1.0, 0.0);
                     SharedMeshBuilder.b(paramPoseStack);
                  }

                  OpenGlState.l(localInt3);
                  OpenGlState.a(0, 0, localInt, localInt2);
                  OpenGlState.n();
                  OpenGlState.a(false);
                  f.a();
                  f.a("u_Size", (double)localInt, (double)localInt2);
                  OpenGlState.s(c.c);
                  f.a("u_Direction", 0.0, 1.0);
                  SharedMeshBuilder.b(paramPoseStack);
               } catch (Throwable caughtThrowable) {
                  i = true;
                  logger.error("HUD shadow/glow pass failed and has been disabled for this session", caughtThrowable);
               } finally {
                  try {
                     OpenGlState.p();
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
      if (f != null) {
         return true;
      } else {
         try {
            f = new ShaderProgram("shadow.vert", "shadow.frag");
            c = new FramebufferHandle();
            d = new FramebufferHandle();
            SharedMeshBuilder.a();
            return true;
         } catch (Throwable caughtThrowable) {
            f = null;
            i = true;
            logger.error("Could not initialise the shadow shaders; effect disabled", caughtThrowable);
            return false;
         }
      }
   }
}
