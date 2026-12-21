package a;

import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.nio.ByteBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.system.MemoryUtil;

public class MeshBuilder {
   public boolean a = false;
   public double b = 1.0;
   private final MeshPrimitive c;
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

   public MeshBuilder(MeshPrimitive paramMeshPrimitive, MeshAttribute... paramMeshAttributeArray) {
      int localInt = 0;

      for (MeshAttribute localMeshAttribute : paramMeshAttributeArray) {
         localInt += localMeshAttribute.size * 4;
      }

      this.c = paramMeshPrimitive;
      this.d = localInt * paramMeshPrimitive.indicesCount;
      this.h = BufferUtils.createByteBuffer(this.d * 256 * 4);
      this.i = MemoryUtil.memAddress0(this.h);
      this.k = BufferUtils.createByteBuffer(paramMeshPrimitive.indicesCount * 512 * 4);
      this.l = MemoryUtil.memAddress0(this.k);
      this.e = OpenGlState.a();
      OpenGlState.i(this.e);
      this.f = OpenGlState.b();
      OpenGlState.j(this.f);
      this.g = OpenGlState.b();
      OpenGlState.k(this.g);
      int localInt2 = 0;

      for (int index = 0; index < paramMeshAttributeArray.length; index++) {
         int localInt3 = paramMeshAttributeArray[index].size;
         OpenGlState.m(index);
         OpenGlState.a(index, localInt3, 5126, false, localInt, (long)localInt2);
         localInt2 += localInt3 * 4;
      }

      OpenGlState.i(0);
      OpenGlState.j(0);
      OpenGlState.k(0);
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

   public MeshBuilder a(double paramDouble, double paramDouble2, double paramDouble3) {
      long localLong = this.i + (long)this.j * 4L;
      MemoryUtil.memPutFloat(localLong, (float)(paramDouble - this.p));
      MemoryUtil.memPutFloat(localLong + 4L, (float)paramDouble2);
      MemoryUtil.memPutFloat(localLong + 8L, (float)(paramDouble3 - this.q));
      this.j += 3;
      return this;
   }

   public MeshBuilder a(double paramDouble, double paramDouble2) {
      long localLong = this.i + (long)this.j * 4L;
      MemoryUtil.memPutFloat(localLong, (float)paramDouble);
      MemoryUtil.memPutFloat(localLong + 4L, (float)paramDouble2);
      this.j += 2;
      return this;
   }

   public MeshBuilder a(Color paramColor) {
      long localLong = this.i + (long)this.j * 4L;
      MemoryUtil.memPutFloat(localLong, (float)paramColor.getRed() / 255.0F);
      MemoryUtil.memPutFloat(localLong + 4L, (float)paramColor.getGreen() / 255.0F);
      MemoryUtil.memPutFloat(localLong + 8L, (float)paramColor.getBlue() / 255.0F);
      MemoryUtil.memPutFloat(localLong + 12L, (float)paramColor.getAlpha() / 255.0F * (float)this.b);
      this.j += 4;
      return this;
   }

   public int b() {
      return this.m++;
   }

   public void a(int paramInt, int paramInt2) {
      long localLong = this.l + (long)this.n * 4L;
      MemoryUtil.memPutInt(localLong, paramInt);
      MemoryUtil.memPutInt(localLong + 4L, paramInt2);
      this.n += 2;
      this.c();
   }

   public void a(int paramInt, int paramInt2, int paramInt3, int paramInt4) {
      long localLong = this.l + (long)this.n * 4L;
      MemoryUtil.memPutInt(localLong, paramInt);
      MemoryUtil.memPutInt(localLong + 4L, paramInt2);
      MemoryUtil.memPutInt(localLong + 8L, paramInt3);
      MemoryUtil.memPutInt(localLong + 12L, paramInt3);
      MemoryUtil.memPutInt(localLong + 16L, paramInt4);
      MemoryUtil.memPutInt(localLong + 20L, paramInt);
      this.n += 6;
      this.c();
   }

   public void c() {
      if ((this.m + 1) * this.d >= this.h.capacity()) {
         int localInt = this.h.capacity() * 2;
         if (localInt % this.d != 0) {
            localInt += localInt % this.d;
         }

         ByteBuffer localByteBuffer = BufferUtils.createByteBuffer(localInt);
         MemoryUtil.memCopy(MemoryUtil.memAddress0(this.h), MemoryUtil.memAddress0(localByteBuffer), (long)this.j * 4L);
         this.h = localByteBuffer;
         this.i = MemoryUtil.memAddress0(this.h);
      }

      if (this.n * 4 >= this.k.capacity()) {
         int localInt2 = this.k.capacity() * 2;
         if (localInt2 % this.c.indicesCount != 0) {
            localInt2 += localInt2 % (this.c.indicesCount * 4);
         }

         ByteBuffer localByteBuffer2 = BufferUtils.createByteBuffer(localInt2);
         MemoryUtil.memCopy(MemoryUtil.memAddress0(this.k), MemoryUtil.memAddress0(localByteBuffer2), (long)this.n * 4L);
         this.k = localByteBuffer2;
         this.l = MemoryUtil.memAddress0(this.k);
      }
   }

   public void d() {
      if (!this.o) {
         throw new IllegalStateException("Mesh.end() called while not building.");
      } else {
         if (this.n > 0) {
            OpenGlState.j(this.f);
            OpenGlState.a(34962, this.h.limit(this.j * 4), 35048);
            OpenGlState.j(0);
            OpenGlState.k(this.g);
            OpenGlState.a(34963, this.k.limit(this.n * 4), 35048);
            OpenGlState.k(0);
         }

         this.o = false;
      }
   }

   public void a(PoseStack paramPoseStack) {
      if (this.a) {
         OpenGlState.m();
      } else {
         OpenGlState.n();
      }

      OpenGlState.o();
      OpenGlState.r();
      OpenGlState.u();
      this.r = true;
   }

   public void b(PoseStack paramPoseStack) {
      if (this.o) {
         this.d();
      }

      if (this.n > 0) {
         boolean localBoolean = this.r;
         if (!localBoolean) {
            this.a(paramPoseStack);
         }

         this.f();
         ShaderProgram.a.b();
         OpenGlState.i(this.e);
         OpenGlState.a(this.c.a(), this.n, 5125);
         OpenGlState.i(0);
         if (!localBoolean) {
            this.e();
         }
      }
   }

   public void e() {
      if (this.a) {
         OpenGlState.p();
      } else {
         OpenGlState.o();
      }

      OpenGlState.p();
      OpenGlState.q();
      OpenGlState.v();
      this.r = false;
   }

   protected void f() {
   }
}
