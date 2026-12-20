package a;

import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.nio.ByteBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.system.MemoryUtil;

public class c7 {
   public boolean a = false;
   public double b = 1.0;
   private final k__6b c;
   private final int d;
   private final int e;
   private final int f;
   private final int g;
   private ByteBuffer h;
   private long i;
   private int j;
   private ByteBuffer k;
   private long l;
   private int m;
   private int n;
   private boolean o;
   private double p;
   private double q;
   private boolean r;

   public c7(k__6b var1, l__6c... var2) {
      int var3 = 0;

      for (l__6c var7 : var2) {
         var3 += var7.size * 4;
      }

      this.c = var1;
      this.d = var3 * var1.indicesCount;
      this.h = BufferUtils.createByteBuffer(this.d * 256 * 4);
      this.i = MemoryUtil.memAddress0(this.h);
      this.k = BufferUtils.createByteBuffer(var1.indicesCount * 512 * 4);
      this.l = MemoryUtil.memAddress0(this.k);
      this.e = bQ__6251.a();
      bQ__6251.i(this.e);
      this.f = bQ__6251.b();
      bQ__6251.j(this.f);
      this.g = bQ__6251.b();
      bQ__6251.k(this.g);
      int var8 = 0;

      for (int var9 = 0; var9 < var2.length; var9++) {
         int var10 = var2[var9].size;
         bQ__6251.m(var9);
         bQ__6251.a(var9, var10, 5126, false, var3, (long)var8);
         var8 += var10 * 4;
      }

      bQ__6251.i(0);
      bQ__6251.j(0);
      bQ__6251.k(0);
   }

   public void a() {
      if (this.o) {
         throw new IllegalStateException("Mesh.end() called while already building.");
      } else {
         this.j = 0;
         this.m = 0;
         this.n = 0;
         this.o = true;
         this.p = 0.0;
         this.q = 0.0;
      }
   }

   public c7 a(double var1, double var3, double var5) {
      long var7 = this.i + (long)this.j * 4L;
      MemoryUtil.memPutFloat(var7, (float)(var1 - this.p));
      MemoryUtil.memPutFloat(var7 + 4L, (float)var3);
      MemoryUtil.memPutFloat(var7 + 8L, (float)(var5 - this.q));
      this.j += 3;
      return this;
   }

   public c7 a(double var1, double var3) {
      long var5 = this.i + (long)this.j * 4L;
      MemoryUtil.memPutFloat(var5, (float)var1);
      MemoryUtil.memPutFloat(var5 + 4L, (float)var3);
      this.j += 2;
      return this;
   }

   public c7 a(Color var1) {
      long var2 = this.i + (long)this.j * 4L;
      MemoryUtil.memPutFloat(var2, (float)var1.getRed() / 255.0F);
      MemoryUtil.memPutFloat(var2 + 4L, (float)var1.getGreen() / 255.0F);
      MemoryUtil.memPutFloat(var2 + 8L, (float)var1.getBlue() / 255.0F);
      MemoryUtil.memPutFloat(var2 + 12L, (float)var1.getAlpha() / 255.0F * (float)this.b);
      this.j += 4;
      return this;
   }

   public int b() {
      return this.m++;
   }

   public void a(int var1, int var2) {
      long var3 = this.l + (long)this.n * 4L;
      MemoryUtil.memPutInt(var3, var1);
      MemoryUtil.memPutInt(var3 + 4L, var2);
      this.n += 2;
      this.c();
   }

   public void a(int var1, int var2, int var3, int var4) {
      long var5 = this.l + (long)this.n * 4L;
      MemoryUtil.memPutInt(var5, var1);
      MemoryUtil.memPutInt(var5 + 4L, var2);
      MemoryUtil.memPutInt(var5 + 8L, var3);
      MemoryUtil.memPutInt(var5 + 12L, var3);
      MemoryUtil.memPutInt(var5 + 16L, var4);
      MemoryUtil.memPutInt(var5 + 20L, var1);
      this.n += 6;
      this.c();
   }

   public void c() {
      if ((this.m + 1) * this.d >= this.h.capacity()) {
         int var1 = this.h.capacity() * 2;
         if (var1 % this.d != 0) {
            var1 += var1 % this.d;
         }

         ByteBuffer var2 = BufferUtils.createByteBuffer(var1);
         MemoryUtil.memCopy(MemoryUtil.memAddress0(this.h), MemoryUtil.memAddress0(var2), (long)this.j * 4L);
         this.h = var2;
         this.i = MemoryUtil.memAddress0(this.h);
      }

      if (this.n * 4 >= this.k.capacity()) {
         int var3 = this.k.capacity() * 2;
         if (var3 % this.c.indicesCount != 0) {
            var3 += var3 % (this.c.indicesCount * 4);
         }

         ByteBuffer var4 = BufferUtils.createByteBuffer(var3);
         MemoryUtil.memCopy(MemoryUtil.memAddress0(this.k), MemoryUtil.memAddress0(var4), (long)this.n * 4L);
         this.k = var4;
         this.l = MemoryUtil.memAddress0(this.k);
      }
   }

   public void d() {
      if (!this.o) {
         throw new IllegalStateException("Mesh.end() called while not building.");
      } else {
         if (this.n > 0) {
            bQ__6251.j(this.f);
            bQ__6251.a(34962, this.h.limit(this.j * 4), 35048);
            bQ__6251.j(0);
            bQ__6251.k(this.g);
            bQ__6251.a(34963, this.k.limit(this.n * 4), 35048);
            bQ__6251.k(0);
         }

         this.o = false;
      }
   }

   public void a(PoseStack var1) {
      if (this.a) {
         bQ__6251.m();
      } else {
         bQ__6251.n();
      }

      bQ__6251.o();
      bQ__6251.r();
      bQ__6251.u();
      this.r = true;
   }

   public void b(PoseStack var1) {
      if (this.o) {
         this.d();
      }

      if (this.n > 0) {
         boolean var2 = this.r;
         if (!var2) {
            this.a(var1);
         }

         this.f();
         cx__6378.a.b();
         bQ__6251.i(this.e);
         bQ__6251.a(this.c.a(), this.n, 5125);
         bQ__6251.i(0);
         if (!var2) {
            this.e();
         }
      }
   }

   public void e() {
      if (this.a) {
         bQ__6251.p();
      } else {
         bQ__6251.o();
      }

      bQ__6251.p();
      bQ__6251.q();
      bQ__6251.v();
      this.r = false;
   }

   protected void f() {
   }
}
