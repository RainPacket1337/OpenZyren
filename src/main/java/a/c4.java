package a;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import java.util.HashMap;
import java.util.Map;
import java.util.OptionalDouble;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.RenderStateShard.LineStateShard;
import net.minecraft.client.renderer.RenderType.CompositeState;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent;

public final class c4 {
   public static final RenderPipeline a = RenderPipeline.builder(new Snippet[]{RenderPipelines.DEBUG_FILLED_SNIPPET})
      .withLocation(ResourceLocation.fromNamespaceAndPath("naven", "pipeline/esp_filled_box"))
      .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, Mode.TRIANGLE_STRIP)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withDepthWrite(false)
      .withCull(false)
      .build();
   public static final RenderPipeline b = RenderPipeline.builder(new Snippet[]{RenderPipelines.LINES_SNIPPET})
      .withLocation(ResourceLocation.fromNamespaceAndPath("naven", "pipeline/esp_outlined_box"))
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withDepthWrite(false)
      .build();
   public static final RenderPipeline c = RenderPipeline.builder(new Snippet[]{RenderPipelines.MATRICES_PROJECTION_SNIPPET})
      .withLocation(ResourceLocation.fromNamespaceAndPath("naven", "pipeline/esp_line_strip"))
      .withVertexShader("core/position_color")
      .withFragmentShader("core/position_color")
      .withBlend(BlendFunction.TRANSLUCENT)
      .withCull(false)
      .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, Mode.DEBUG_LINE_STRIP)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withDepthWrite(false)
      .build();
   private static final Map<Double, RenderType> d = new HashMap<>();
   private static RenderType e;
   private static RenderType f;

   private c4() {
   }

   public static void a(RegisterRenderPipelinesEvent var0) {
      var0.registerPipeline(a);
      var0.registerPipeline(b);
      var0.registerPipeline(c);
   }

   public static RenderType a() {
      Object var0 = e;
      if (var0 == null) {
         e = (RenderType)(var0 = RenderType.create("naven_esp_filled_box", 1536, false, true, a, CompositeState.builder().createCompositeState(false)));
      }

      return (RenderType)var0;
   }

   public static RenderType b() {
      Object var0 = f;
      if (var0 == null) {
         f = (RenderType)(var0 = RenderType.create(
            "naven_esp_outlined_box", 1536, b, CompositeState.builder().setLineState(new LineStateShard(OptionalDouble.of(2.0))).createCompositeState(false)
         ));
      }

      return (RenderType)var0;
   }

   public static RenderType a(double var0) {
      return d.computeIfAbsent(var0, c4::a);
   }

   private static RenderType a(Double var0) {
      return RenderType.create(
         "naven_esp_line_strip", 1536, c, CompositeState.builder().setLineState(new LineStateShard(OptionalDouble.of(var0))).createCompositeState(false)
      );
   }
}
