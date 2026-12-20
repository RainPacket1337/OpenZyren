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

public final class di__6469 {
   private static final CachedOrthoProjectionMatrixBuffer a = new CachedOrthoProjectionMatrixBuffer("naven post-process mask", 1000.0F, 11000.0F, true);
   private static final float b = -11000.0F;
   private GpuTexture c;
   private GpuTextureView d;
   private int e = -1;
   private int f = -1;

   public boolean a(int var1, int var2) {
      int var3 = Math.max(1, var1);
      int var4 = Math.max(1, var2);
      if (this.c != null && this.e == var3 && this.f == var4) {
         return true;
      } else {
         this.d();
         byte var5 = 13;
         this.c = RenderSystem.getDevice().createTexture("Naven post-process mask", var5, TextureFormat.RGBA8, var3, var4, 1, 1);
         this.d = RenderSystem.getDevice().createTextureView(this.c);
         this.e = var3;
         this.f = var4;
         return true;
      }
   }

   public void a(PoseStack var1, n__6e var2) {
      RenderSystem.assertOnRenderThread();
      CommandEncoder var3 = RenderSystem.getDevice().createCommandEncoder();
      var3.clearColorTexture(this.c, 0);
      GpuTextureView var4 = RenderSystem.outputColorTextureOverride;
      ScissorState var5 = RenderSystem.getScissorStateForRenderTypeDraws();
      boolean var6 = var5.enabled();
      int var7 = var5.x();
      int var8 = var5.y();
      int var9 = var5.width();
      int var10 = var5.height();
      RenderSystem.backupProjectionMatrix();
      Matrix4fStack var11 = RenderSystem.getModelViewStack();
      var11.pushMatrix();

      try {
         RenderSystem.outputColorTextureOverride = this.d;
         Minecraft var12 = Minecraft.getInstance();
         RenderSystem.setProjectionMatrix(
            a.getBuffer(
               (float)var12.getWindow().getWidth() / (float)var12.getWindow().getGuiScale(),
               (float)var12.getWindow().getHeight() / (float)var12.getWindow().getGuiScale()
            ),
            ProjectionType.ORTHOGRAPHIC
         );
         var11.identity();
         var11.translate(0.0F, 0.0F, -11000.0F);
         if (var6) {
            RenderSystem.disableScissorForRenderTypeDraws();
         }

         NavenClient.b().c().a((c2)(new dD__6444(var1, var2)));
      } finally {
         if (var6) {
            RenderSystem.enableScissorForRenderTypeDraws(var7, var8, var9, var10);
         }

         var11.popMatrix();
         RenderSystem.outputColorTextureOverride = var4;
         RenderSystem.restoreProjectionMatrix();
      }
   }

   public int a() {
      GlTexture var1 = bQ__6251.a(this.c);
      return var1 != null ? var1.glId() : -1;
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
