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
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "MotionBlur",
   description = "Make your game smoother.",
   category = ModuleCategory.RENDER
)
public class MotionBlurModule extends Module {
   private static final Logger logger = LogUtils.getLogger();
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
   private final FloatValue settingStrength = ValueBuilder.create(this, "Strength").increment(0.1F).defaultValue(7.0F).minimum(0.0F).maximum(10.0F).build().asFloat();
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
   public void onEnable() {
      this.q();
      this.M = false;
      this.N = false;
   }

   @Subscribe
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
   }

   public void b(boolean paramBoolean) {
      Minecraft localMinecraft = Minecraft.getInstance();
      if (this.isEnabled() && paramBoolean && localMinecraft.level != null && !localMinecraft.noRender) {
         Object localObject = this.d(localMinecraft);
         if (localObject != this.Q) {
            this.Q = localObject;
            this.M = false;
            this.N = false;
         }

         if (!this.N) {
            if (!this.M) {
               this.M = true;
               if (!this.a(localMinecraft)) {
                  this.N = true;
                  this.d("the motion blur post effect is unavailable, see the errors above; toggle the module to retry");
                  return;
               }
            }

            PostChain localPostChain = localMinecraft.getShaderManager().getPostChain(o, LevelTargetBundle.MAIN_TARGETS);
            if (localPostChain == null) {
               this.N = true;
               this.d("the motion blur post effect could not be loaded; toggle the module to retry");
            } else {
               try {
                  this.a(localPostChain);
                  localPostChain.process(localMinecraft.getMainRenderTarget(), GraphicsResourceAllocator.UNPOOLED);
                  this.H = localPostChain;
               } catch (Exception caughtException) {
                  this.N = true;
                  logger.error("[MotionBlur] failed to apply the post effect", caughtException);
               }
            }
         }
      }
   }

   private boolean a(Minecraft paramMinecraft) {
      return this.b(paramMinecraft) && this.c(paramMinecraft);
   }

   private boolean b(Minecraft paramMinecraft) {
      Optional localOptional = paramMinecraft.getResourceManager().getResource(p);
      if (localOptional.isEmpty()) {
         logger.error("[MotionBlur] post effect {} is missing from the mod resources", p);
         return false;
      } else {
         try {
            boolean localBoolean;
            try (BufferedReader localBufferedReader = ((Resource)localOptional.get()).openAsReader()) {
               JsonElement localJsonElement = StrictJsonParser.parse(localBufferedReader);
               PostChainConfig.CODEC.parse(JsonOps.INSTANCE, localJsonElement).getOrThrow(JsonSyntaxException::new);
               localBoolean = true;
            }

            return localBoolean;
         } catch (Exception caughtException) {
            logger.error("[MotionBlur] post effect {} is invalid", p, caughtException);
            return false;
         }
      }
   }

   private boolean c(Minecraft paramMinecraft) {
      try {
         RenderPipeline localRenderPipeline = RenderPipeline.builder(new Snippet[]{RenderPipelines.POST_PROCESSING_SNIPPET})
            .withLocation(s)
            .withVertexShader(q)
            .withFragmentShader(r)
            .withSampler("CurrSampler")
            .withSampler("PrevSampler")
            .withUniform("SamplerInfo", UniformType.UNIFORM_BUFFER)
            .withUniform("MotionBlurConfig", UniformType.UNIFORM_BUFFER)
            .build();
         boolean localBoolean = RenderSystem.getDevice().precompilePipeline(localRenderPipeline, paramMinecraft.getShaderManager()::getShader).isValid();
         if (!localBoolean) {
            logger.error("[MotionBlur] the motion blur shader program failed to compile");
         }

         return localBoolean;
      } catch (Exception caughtException) {
         logger.error("[MotionBlur] could not validate the motion blur shader program", caughtException);
         return false;
      }
   }

   private float c() {
      return Mth.clamp(1.0F - this.settingStrength.getValue() / 10.0F, 0.0F, 1.0F);
   }

   private void a(PostChain paramPostChain) {
      GpuBuffer localGpuBuffer = this.b(paramPostChain);
      if (localGpuBuffer != null) {
         float localFloat = this.c();
         if (Float.compare(localFloat, this.K) != 0) {
            try {
               this.L.clear();
               this.L.putFloat(localFloat);
               this.L.flip();
               RenderSystem.getDevice().createCommandEncoder().writeToBuffer(localGpuBuffer.slice(0, 4), this.L);
               this.K = localFloat;
            } catch (Exception caughtException) {
               this.O = false;
               this.J = null;
               this.I = null;
               logger.warn("[MotionBlur] the Strength slider cannot be driven at runtime; using the fixed value from the post effect json", caughtException);
            }
         }
      }
   }

   private GpuBuffer b(PostChain paramPostChain) {
      if (!this.O) {
         return null;
      } else if (this.I == paramPostChain && this.J != null && !this.J.isClosed()) {
         return this.J;
      } else if (A != null && C != null) {
         try {
            List localList = (List)A.get(paramPostChain);
            if (localList == null) {
               this.O = false;
               return null;
            } else {
               Map localMap = null;

               for (PostPass localPostPass : (Iterable<PostPass>)localList) {
                  Map localMap2 = (Map)C.get(localPostPass);
                  if (localMap2 != null && localMap2.containsKey("MotionBlurConfig")) {
                     localMap = localMap2;
                     break;
                  }
               }

               if (localMap == null) {
                  this.O = false;
                  logger.warn(
                     "[MotionBlur] no post pass declares the {} uniform block; the Strength slider is fixed to the post effect json value", "MotionBlurConfig"
                  );
                  return null;
               } else {
                  this.L.clear();
                  this.L.putFloat(this.c());
                  this.L.flip();
                  GpuBuffer localGpuBuffer = RenderSystem.getDevice().createBuffer(MotionBlurModule::r, 136, this.L);
                  GpuBuffer localGpuBuffer2 = (GpuBuffer)localMap.put("MotionBlurConfig", localGpuBuffer);
                  if (localGpuBuffer2 != null && localGpuBuffer2 != localGpuBuffer) {
                     localGpuBuffer2.close();
                  }

                  this.I = paramPostChain;
                  this.J = localGpuBuffer;
                  this.K = this.c();
                  return localGpuBuffer;
               }
            }
         } catch (Exception caughtException) {
            this.O = false;
            logger.warn("[MotionBlur] could not install the writable strength uniform buffer; using the fixed value from the post effect json", caughtException);
            return null;
         }
      } else {
         this.O = false;
         logger.warn("[MotionBlur] PostPass internals are not reachable; the Strength slider is fixed to the post effect json value");
         return null;
      }
   }

   private void q() {
      PostChain localPostChain = this.H;
      this.H = null;
      if (localPostChain != null && B != null) {
         try {
            Map localMap = (Map)B.get(localPostChain);
            RenderTarget localRenderTarget = localMap == null ? null : (RenderTarget)localMap.get(t);
            GpuTexture localGpuTexture = localRenderTarget == null ? null : localRenderTarget.getColorTexture();
            if (localGpuTexture != null && !localGpuTexture.isClosed()) {
               RenderSystem.getDevice().createCommandEncoder().clearColorTexture(localGpuTexture, 0);
            }
         } catch (Exception caughtException) {
            logger.warn("[MotionBlur] could not reset the motion blur history target", caughtException);
         }
      }
   }

   private void d(String paramString) {
      if (!this.P) {
         this.P = true;
         logger.warn("[MotionBlur] {}", paramString);
      }
   }

   private static Field a(Class<?> paramClass, String paramString) {
      try {
         Field localField = paramClass.getDeclaredField(paramString);
         localField.setAccessible(true);
         return localField;
      } catch (Exception caughtException) {
         return null;
      }
   }

   private Object d(Minecraft paramMinecraft) {
      if (D == null) {
         return null;
      } else {
         try {
            return D.get(paramMinecraft.getShaderManager());
         } catch (Exception caughtException) {
            return null;
         }
      }
   }

   private static String r() {
      return "Naven MotionBlur strength";
   }
}


