package a;

import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL30;

public class FramebufferHandle {
   private int b;
   public int c;
   public double d = 1.0;
   public int e;
   public int f;
   private boolean h;
   private int i;
   private int j;

   public FramebufferHandle(double paramDouble) {
      this.d = paramDouble;
      this.b();
   }

   public FramebufferHandle() {
      this(1.0);
   }

   public FramebufferHandle(int paramInt, int paramInt2) {
      this.h = true;
      this.i = paramInt;
      this.j = paramInt2;
      this.b();
   }

   private void b() {
      OpenGlStateSnapshot localOpenGlStateSnapshot = OpenGlState.h();

      try {
         this.b = OpenGlState.d();
         int localInt = Minecraft.getInstance().getWindow().getWidth();
         int localInt2 = Minecraft.getInstance().getWindow().getHeight();
         if (localOpenGlStateSnapshot.a[2] > 1 && localOpenGlStateSnapshot.a[3] > 1) {
            localInt = localOpenGlStateSnapshot.a[2];
            localInt2 = localOpenGlStateSnapshot.a[3];
         }

         if (this.h) {
            this.e = Math.max(1, this.i);
            this.f = Math.max(1, this.j);
         } else {
            this.e = Math.max(1, (int)((double)localInt * this.d));
            this.f = Math.max(1, (int)((double)localInt2 * this.d));
         }

         OpenGlState.l(this.b);
         this.c = OpenGlState.c();
         OpenGlState.s(this.c);
         OpenGlState.l();
         OpenGlState.c(3553, 10242, 33071);
         OpenGlState.c(3553, 10243, 33071);
         OpenGlState.c(3553, 10241, 9729);
         OpenGlState.c(3553, 10240, 9729);
         OpenGlState.a(3553, 0, 32856, this.e, this.f, 0, 6408, 5121, null);
         OpenGlState.a(36160, 36064, 3553, this.c, 0);
         if (GL30.glCheckFramebufferStatus(36160) != 36053) {
            throw new IllegalStateException("Framebuffer " + this.b + " is not complete");
         }
      } finally {
         OpenGlState.a(localOpenGlStateSnapshot);
      }
   }

   public int c() {
      return this.b;
   }

   public void d() {
      OpenGlState.l(this.b);
   }

   public void e() {
      OpenGlState.a(0, 0, this.e, this.f);
   }

   public void f() {
      OpenGlState.l(OpenGlState.i());
      RenderTarget localRenderTarget = Minecraft.getInstance().getMainRenderTarget();
      OpenGlState.a(0, 0, localRenderTarget.width, localRenderTarget.height);
   }

   public void g() {
      OpenGlState.g(this.b);
      OpenGlState.f(this.c);
      this.b();
   }

   public void a(int paramInt, int paramInt2) {
      this.h = true;
      if (this.i != paramInt || this.j != paramInt2) {
         this.i = paramInt;
         this.j = paramInt2;
         this.g();
      }
   }

   public void h() {
      this.d();
      this.e();
      OpenGlState.a(0.0F, 0.0F, 0.0F, 0.0F);
      OpenGlState.a(16640);
   }
}
