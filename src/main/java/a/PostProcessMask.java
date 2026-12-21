package a;

import com.mojang.blaze3d.ProjectionType;
import com.mojang.blaze3d.opengl.GlTexture;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.ScissorState;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.CachedOrthoProjectionMatrixBuffer;
import org.joml.Matrix4fStack;

public final class PostProcessMask {
   private static final CachedOrthoProjectionMatrixBuffer a = new CachedOrthoProjectionMatrixBuffer("naven post-process mask", 1000.0F, 11000.0F, true);
   private static final float b = -11000.0F;
   private GpuTexture c;
   private GpuTextureView d;
   private int e = -1;
   private int f = -1;

   public boolean a(int paramInt, int paramInt2) {
      int localInt = Math.max(1, paramInt);
      int localInt2 = Math.max(1, paramInt2);
      if (this.c != null && this.e == localInt && this.f == localInt2) {
         return true;
      } else {
         this.d();
         byte localByte = 13;
         this.c = RenderSystem.getDevice().createTexture("Naven post-process mask", localByte, TextureFormat.RGBA8, localInt, localInt2, 1, 1);
         this.d = RenderSystem.getDevice().createTextureView(this.c);
         this.e = localInt;
         this.f = localInt2;
         return true;
      }
   }

   public void a(PoseStack paramPoseStack, EventPhase paramEventPhase) {
      RenderSystem.assertOnRenderThread();
      CommandEncoder localCommandEncoder = RenderSystem.getDevice().createCommandEncoder();
      localCommandEncoder.clearColorTexture(this.c, 0);
      GpuTextureView localGpuTextureView = RenderSystem.outputColorTextureOverride;
      ScissorState localScissorState = RenderSystem.getScissorStateForRenderTypeDraws();
      boolean localBoolean = localScissorState.enabled();
      int localInt = localScissorState.x();
      int localInt2 = localScissorState.y();
      int localInt3 = localScissorState.width();
      int localInt4 = localScissorState.height();
      RenderSystem.backupProjectionMatrix();
      Matrix4fStack localMatrix4fStack = RenderSystem.getModelViewStack();
      localMatrix4fStack.pushMatrix();

      try {
         RenderSystem.outputColorTextureOverride = this.d;
         Minecraft localMinecraft = Minecraft.getInstance();
         RenderSystem.setProjectionMatrix(
            a.getBuffer(
               (float)localMinecraft.getWindow().getWidth() / (float)localMinecraft.getWindow().getGuiScale(),
               (float)localMinecraft.getWindow().getHeight() / (float)localMinecraft.getWindow().getGuiScale()
            ),
            ProjectionType.ORTHOGRAPHIC
         );
         localMatrix4fStack.identity();
         localMatrix4fStack.translate(0.0F, 0.0F, -11000.0F);
         if (localBoolean) {
            RenderSystem.disableScissorForRenderTypeDraws();
         }

         NavenClient.getInstance().getEventBus().post((Event)(new PostProcessMaskEvent(paramPoseStack, paramEventPhase)));
      } finally {
         if (localBoolean) {
            RenderSystem.enableScissorForRenderTypeDraws(localInt, localInt2, localInt3, localInt4);
         }

         localMatrix4fStack.popMatrix();
         RenderSystem.outputColorTextureOverride = localGpuTextureView;
         RenderSystem.restoreProjectionMatrix();
      }
   }

   public int a() {
      GlTexture localGlTexture = OpenGlState.a(this.c);
      return localGlTexture != null ? localGlTexture.glId() : -1;
   }

   public int b() {
      return this.e;
   }

   public int c() {
      return this.f;
   }

   public void d() {
      if (this.d != null) {
         this.d.close();
         this.d = null;
      }

      if (this.c != null) {
         this.c.close();
         this.c = null;
      }

      this.e = -1;
      this.f = -1;
   }
}
