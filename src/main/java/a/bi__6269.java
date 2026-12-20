package a;

import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL30;

public class bi__6269 {
   private int b;
   public int c;
   public double d = 1.0;
   public int e;
   public int f;
   private boolean h;
   private int i;
   private int j;

   public bi__6269(double var1) {
      this.d = var1;
      this.b();
   }

   public bi__6269() {
      this(1.0);
   }

   public bi__6269(int var1, int var2) {
      this.h = true;
      this.i = var1;
      this.j = var2;
      this.b();
   }

   private void b() {
      bS__6253 var1 = bQ__6251.h();

      try {
         this.b = bQ__6251.d();
         int var2 = Minecraft.getInstance().getWindow().getWidth();
         int var3 = Minecraft.getInstance().getWindow().getHeight();
         if (var1.a[2] > 1 && var1.a[3] > 1) {
            var2 = var1.a[2];
            var3 = var1.a[3];
         }

         if (this.h) {
            this.e = Math.max(1, this.i);
            this.f = Math.max(1, this.j);
         } else {
            this.e = Math.max(1, (int)((double)var2 * this.d));
            this.f = Math.max(1, (int)((double)var3 * this.d));
         }

         bQ__6251.l(this.b);
         this.c = bQ__6251.c();
         bQ__6251.s(this.c);
         bQ__6251.l();
         bQ__6251.c(3553, 10242, 33071);
         bQ__6251.c(3553, 10243, 33071);
         bQ__6251.c(3553, 10241, 9729);
         bQ__6251.c(3553, 10240, 9729);
         bQ__6251.a(3553, 0, 32856, this.e, this.f, 0, 6408, 5121, null);
         bQ__6251.a(36160, 36064, 3553, this.c, 0);
         if (GL30.glCheckFramebufferStatus(36160) != 36053) {
            throw new IllegalStateException("Framebuffer " + this.b + " is not complete");
         }
      } finally {
         bQ__6251.a(var1);
      }
   }

   public int c() {
      return this.b;
   }

   public void d() {
      bQ__6251.l(this.b);
   }

   public void e() {
      bQ__6251.a(0, 0, this.e, this.f);
   }

   public void f() {
      bQ__6251.l(bQ__6251.i());
      RenderTarget var1 = Minecraft.getInstance().getMainRenderTarget();
      bQ__6251.a(0, 0, var1.width, var1.height);
   }

   public void g() {
      bQ__6251.g(this.b);
      bQ__6251.f(this.c);
      this.b();
   }

   public void a(int var1, int var2) {
      this.h = true;
      if (this.i != var1 || this.j != var2) {
         this.i = var1;
         this.j = var2;
         this.g();
      }
   }

   public void h() {
      this.d();
      this.e();
      bQ__6251.a(0.0F, 0.0F, 0.0F, 0.0F);
      bQ__6251.a(16640);
   }
}
