package a;

import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.JsonOps;
import java.io.BufferedReader;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelTargetBundle;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.client.renderer.PostChainConfig;
import net.minecraft.client.renderer.PostPass;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.ShaderManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.util.Mth;
import net.minecraft.util.StrictJsonParser;
import org.slf4j.Logger;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "MotionBlur",
   c = "Make your game smoother.",
   d = ModuleCategory.RENDER
)
public class MotionBlurModule extends Module {
   private static final Logger m = LogUtils.getLogger();
   private static final ResourceLocation o = ResourceLocation.withDefaultNamespace("motion_blur");
   private static final ResourceLocation p = ResourceLocation.withDefaultNamespace("post_effect/motion_blur.json");
   private static final ResourceLocation q = ResourceLocation.withDefaultNamespace("core/screenquad");
   private static final ResourceLocation r = ResourceLocation.withDefaultNamespace("post/motion_blur");
   private static final ResourceLocation s = ResourceLocation.withDefaultNamespace("post/motion_blur_probe");
   private static final ResourceLocation t = ResourceLocation.withDefaultNamespace("history");
   private static final String u = "SamplerInfo";
   private static final String v = "MotionBlurConfig";
   private static final String w = "CurrSampler";
   private static final String x = "PrevSampler";
   private static final int y = 4;
   private static final float z = 10.0F;
   private static final Field A = a(PostChain.class, "passes");
   private static final Field B = a(PostChain.class, "persistentTargets");
   private static final Field C = a(PostPass.class, "customUniforms");
   private static final Field D = a(ShaderManager.class, "compilationCache");
   public static MotionBlurModule E;
   private final cm__636d F = cI__6349.a(this, "Strength").d(0.1F).a(7.0F).b(0.0F).c(10.0F).a().d();
   @Deprecated
   public PostChain G;
   private PostChain H;
   private PostChain I;
   private GpuBuffer J;
   private float K = Float.NaN;
   private final ByteBuffer L = ByteBuffer.allocateDirect(4).order(ByteOrder.nativeOrder());
   private boolean M;
   private boolean N;
   private boolean O = true;
   private boolean P;
   private Object Q;

   public MotionBlurModule() {
      E = this;
   }

   @Override
   public void e() {
      this.q();
      this.M = false;
      this.N = false;
   }

   @b
   public void a(dQ__6451 var1) {
   }

   public void b(boolean var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (this.m() && var1 && var2.level != null && !var2.noRender) {
         Object var3 = this.d(var2);
         if (var3 != this.Q) {
            this.Q = var3;
            this.M = false;
            this.N = false;
         }

         if (!this.N) {
            if (!this.M) {
               this.M = true;
               if (!this.a(var2)) {
                  this.N = true;
                  this.d("the motion blur post effect is unavailable, see the errors above; toggle the module to retry");
                  return;
               }
            }

            PostChain var4 = var2.getShaderManager().getPostChain(o, LevelTargetBundle.MAIN_TARGETS);
            if (var4 == null) {
               this.N = true;
               this.d("the motion blur post effect could not be loaded; toggle the module to retry");
            } else {
               try {
                  this.a(var4);
                  var4.process(var2.getMainRenderTarget(), GraphicsResourceAllocator.UNPOOLED);
                  this.H = var4;
               } catch (Exception var6) {
                  this.N = true;
                  m.error("[MotionBlur] failed to apply the post effect", var6);
               }
            }
         }
      }
   }

   private boolean a(Minecraft var1) {
      return this.b(var1) && this.c(var1);
   }

   private boolean b(Minecraft var1) {
      Optional var2 = var1.getResourceManager().getResource(p);
      if (var2.isEmpty()) {
         m.error("[MotionBlur] post effect {} is missing from the mod resources", p);
         return false;
      } else {
         try {
            boolean var5;
            try (BufferedReader var3 = ((Resource)var2.get()).openAsReader()) {
               JsonElement var4 = StrictJsonParser.parse(var3);
               PostChainConfig.CODEC.parse(JsonOps.INSTANCE, var4).getOrThrow(JsonSyntaxException::new);
               var5 = true;
            }

            return var5;
         } catch (Exception var8) {
            m.error("[MotionBlur] post effect {} is invalid", p, var8);
            return false;
         }
      }
   }

   private boolean c(Minecraft var1) {
      try {
         RenderPipeline var2 = RenderPipeline.builder(new Snippet[]{RenderPipelines.POST_PROCESSING_SNIPPET})
            .withLocation(s)
            .withVertexShader(q)
            .withFragmentShader(r)
            .withSampler("CurrSampler")
            .withSampler("PrevSampler")
            .withUniform("SamplerInfo", UniformType.UNIFORM_BUFFER)
            .withUniform("MotionBlurConfig", UniformType.UNIFORM_BUFFER)
            .build();
         boolean var3 = RenderSystem.getDevice().precompilePipeline(var2, var1.getShaderManager()::getShader).isValid();
         if (!var3) {
            m.error("[MotionBlur] the motion blur shader program failed to compile");
         }

         return var3;
      } catch (Exception var4) {
         m.error("[MotionBlur] could not validate the motion blur shader program", var4);
         return false;
      }
   }

   private float c() {
      return Mth.clamp(1.0F - this.F.p() / 10.0F, 0.0F, 1.0F);
   }

   private void a(PostChain var1) {
      GpuBuffer var2 = this.b(var1);
      if (var2 != null) {
         float var3 = this.c();
         if (Float.compare(var3, this.K) != 0) {
            try {
               this.L.clear();
               this.L.putFloat(var3);
               this.L.flip();
               RenderSystem.getDevice().createCommandEncoder().writeToBuffer(var2.slice(0, 4), this.L);
               this.K = var3;
            } catch (Exception var5) {
               this.O = false;
               this.J = null;
               this.I = null;
               m.warn("[MotionBlur] the Strength slider cannot be driven at runtime; using the fixed value from the post effect json", var5);
            }
         }
      }
   }

   private GpuBuffer b(PostChain var1) {
      if (!this.O) {
         return null;
      } else if (this.I == var1 && this.J != null && !this.J.isClosed()) {
         return this.J;
      } else if (A != null && C != null) {
         try {
            List var2 = (List)A.get(var1);
            if (var2 == null) {
               this.O = false;
               return null;
            } else {
               Map var3 = null;

               for (PostPass var5 : (Iterable<PostPass>)var2) {
                  Map var6 = (Map)C.get(var5);
                  if (var6 != null && var6.containsKey("MotionBlurConfig")) {
                     var3 = var6;
                     break;
                  }
               }

               if (var3 == null) {
                  this.O = false;
                  m.warn(
                     "[MotionBlur] no post pass declares the {} uniform block; the Strength slider is fixed to the post effect json value", "MotionBlurConfig"
                  );
                  return null;
               } else {
                  this.L.clear();
                  this.L.putFloat(this.c());
                  this.L.flip();
                  GpuBuffer var8 = RenderSystem.getDevice().createBuffer(MotionBlurModule::r, 136, this.L);
                  GpuBuffer var9 = (GpuBuffer)var3.put("MotionBlurConfig", var8);
                  if (var9 != null && var9 != var8) {
                     var9.close();
                  }

                  this.I = var1;
                  this.J = var8;
                  this.K = this.c();
                  return var8;
               }
            }
         } catch (Exception var7) {
            this.O = false;
            m.warn("[MotionBlur] could not install the writable strength uniform buffer; using the fixed value from the post effect json", var7);
            return null;
         }
      } else {
         this.O = false;
         m.warn("[MotionBlur] PostPass internals are not reachable; the Strength slider is fixed to the post effect json value");
         return null;
      }
   }

   private void q() {
      PostChain var1 = this.H;
      this.H = null;
      if (var1 != null && B != null) {
         try {
            Map var2 = (Map)B.get(var1);
            RenderTarget var3 = var2 == null ? null : (RenderTarget)var2.get(t);
            GpuTexture var4 = var3 == null ? null : var3.getColorTexture();
            if (var4 != null && !var4.isClosed()) {
               RenderSystem.getDevice().createCommandEncoder().clearColorTexture(var4, 0);
            }
         } catch (Exception var5) {
            m.warn("[MotionBlur] could not reset the motion blur history target", var5);
         }
      }
   }

   private void d(String var1) {
      if (!this.P) {
         this.P = true;
         m.warn("[MotionBlur] {}", var1);
      }
   }

   private static Field a(Class<?> var0, String var1) {
      try {
         Field var2 = var0.getDeclaredField(var1);
         var2.setAccessible(true);
         return var2;
      } catch (Exception var3) {
         return null;
      }
   }

   private Object d(Minecraft var1) {
      if (D == null) {
         return null;
      } else {
         try {
            return D.get(var1.getShaderManager());
         } catch (Exception var3) {
            return null;
         }
      }
   }

   private static String r() {
      return "Naven MotionBlur strength";
   }
}


