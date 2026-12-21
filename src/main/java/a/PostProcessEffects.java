package a;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.EnumMap;
import net.minecraft.client.Minecraft;

public class PostProcessEffects {
   private static final EnumMap<EventPhase, PostProcessEffectState> a = new EnumMap<>(EventPhase.class);
   private static ShaderProgram b;
   private static ShaderProgram c;
   private static boolean d = false;

   public static void a(PoseStack paramPoseStack, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, EventPhase paramEventPhase) {
      if (!d && paramPoseStack != null) {
         Minecraft localMinecraft = Minecraft.getInstance();
         if (localMinecraft.level != null) {
            RenderTarget localRenderTarget = localMinecraft.getMainRenderTarget();
            int localInt = OpenGlState.i();
            if (localInt > 0 && a()) {
               int localInt2 = Math.max(1, localRenderTarget.width);
               int localInt3 = Math.max(1, localRenderTarget.height);
               OpenGlStateSnapshot localOpenGlStateSnapshot = OpenGlState.h();
               boolean localBoolean = false;

               try {
                  try {
                     OpenGlState.t();
                     OpenGlState.b(false);
                     OpenGlState.a(true, true, true, true);
                     PostProcessEffectState localPostProcessEffectState = a.computeIfAbsent(paramEventPhase, PostProcessEffects::a);
                     double localDouble = a(paramFloat2);
                     boolean localBoolean2 = localPostProcessEffectState.a((int)Math.round((double)localInt2 * localDouble), (int)Math.round((double)localInt3 * localDouble));
                     boolean localBoolean3 = localBoolean2;
                     if (!localBoolean2 && localPostProcessEffectState.timer.a((double)(1000.0F / Math.max(1.0F, paramFloat)))) {
                        localBoolean3 = true;
                     }

                     if (localBoolean3) {
                        localPostProcessEffectState.timer.a();
                     }

                     SharedMeshBuilder.a(paramPoseStack);
                     localBoolean = true;
                     if (localBoolean3) {
                        localPostProcessEffectState.d.a(paramPoseStack, paramEventPhase);
                        int localInt4 = localPostProcessEffectState.d.a();
                        if (localInt4 <= 0) {
                           return;
                        }

                        OpenGlState.o();
                        b.a();
                        b.a("uTexture", 0);
                        b.a("uDirection", 1.0, 0.0);
                        b.a("uRadius", Math.max(1.0, (double)paramFloat2 * localDouble));
                        b.a("uSigma", 0.0);
                        localPostProcessEffectState.b.d();
                        localPostProcessEffectState.b.e();
                        OpenGlState.s(localInt4);
                        SharedMeshBuilder.b(paramPoseStack);
                        b.a("uDirection", 0.0, 1.0);
                        localPostProcessEffectState.c.d();
                        localPostProcessEffectState.c.e();
                        OpenGlState.s(localPostProcessEffectState.b.c);
                        SharedMeshBuilder.b(paramPoseStack);
                     }

                     OpenGlState.l(localInt);
                     OpenGlState.a(0, 0, localInt2, localInt3);
                     OpenGlState.n();
                     OpenGlState.a(false);
                     OpenGlState.o();
                     GlStateManager._blendFuncSeparate(770, 1, 770, 1);
                     float localFloat = (float)((double)(System.currentTimeMillis() % 6000L) / 6000.0);
                     c.a();
                     c.a("uTexture", 0);
                     c.a("uMaskTexture", 1);
                     c.a("uColor", 1.0F, 1.0F, 1.0F);
                     c.a("uRainbow", 1);
                     c.a("uHueOffset", (double)localFloat);
                     c.a("uRainbowSaturation", 1.0);
                     c.a("uRainbowBands", 12.0);
                     c.a("uRainbowSteps", 4.0);
                     c.a("uIntensity", (double)paramFloat3);
                     c.a("uDepth", (double)paramFloat4);
                     OpenGlState.c(localPostProcessEffectState.c.c, 0);
                     OpenGlState.c(localPostProcessEffectState.d.a(), 1);
                     SharedMeshBuilder.b(paramPoseStack);
                     OpenGlState.w();
                  } catch (Throwable caughtThrowable) {
                     d = true;
                  }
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
            b = new ShaderProgram("blur.vert", "glow_blur.frag");
            c = new ShaderProgram("blur.vert", "glow_apply.frag");
            SharedMeshBuilder.a();
            return true;
         } catch (Throwable caughtThrowable) {
            b = null;
            d = true;
            return false;
         }
      }
   }

   private static double a(float paramFloat) {
      float localFloat = Math.max(1.0F, paramFloat);
      double localDouble = 24.0;
      double localDouble2 = localDouble / (double)localFloat;
      return localDouble2 > 1.0 ? 1.0 : Math.max(localDouble2, 0.25);
   }

   private static PostProcessEffectState a(EventPhase paramEventPhase) {
      return new PostProcessEffectState();
   }
}
