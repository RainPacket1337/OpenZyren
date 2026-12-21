package a;

import java.util.Arrays;

public class SharedEspData {
   public String a;
   public double b;
   public double c;
   public double d;
   public double e;
   public double f;
   public double g;
   public double[] h;
   public String[] i;
   public long j;

   public String a() {
      return this.a;
   }

   public double b() {
      return this.b;
   }

   public double c() {
      return this.c;
   }

   public double d() {
      return this.d;
   }

   public double e() {
      return this.e;
   }

   public double f() {
      return this.f;
   }

   public double g() {
      return this.g;
   }

   public double[] h() {
      return this.h;
   }

   public String[] i() {
      return this.i;
   }

   public long j() {
      return this.j;
   }

   public void a(String paramString) {
      this.a = paramString;
   }

   public void a(double paramDouble) {
      this.b = paramDouble;
   }

   public void b(double paramDouble) {
      this.c = paramDouble;
   }

   public void c(double paramDouble) {
      this.d = paramDouble;
   }

   public void d(double paramDouble) {
      this.e = paramDouble;
   }

   public void e(double paramDouble) {
      this.f = paramDouble;
   }

   public void f(double paramDouble) {
      this.g = paramDouble;
   }

   public void a(double[] paramDoubleArray) {
      this.h = paramDoubleArray;
   }

   public void a(String[] paramStringArray) {
      this.i = paramStringArray;
   }

   public void a(long paramLong) {
      this.j = paramLong;
   }

   @Override
   public boolean equals(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (!(paramObject instanceof SharedEspData localSharedEspData)) {
         return false;
      } else if (!localSharedEspData.a(this)) {
         return false;
      } else if (Double.compare(this.b(), localSharedEspData.b()) != 0) {
         return false;
      } else if (Double.compare(this.c(), localSharedEspData.c()) != 0) {
         return false;
      } else if (Double.compare(this.d(), localSharedEspData.d()) != 0) {
         return false;
      } else if (Double.compare(this.e(), localSharedEspData.e()) != 0) {
         return false;
      } else if (Double.compare(this.f(), localSharedEspData.f()) != 0) {
         return false;
      } else if (Double.compare(this.g(), localSharedEspData.g()) != 0) {
         return false;
      } else if (this.j() != localSharedEspData.j()) {
         return false;
      } else {
         String localString = this.a();
         String localString2 = localSharedEspData.a();
         if (localString == null ? localString2 == null : localString.equals(localString2)) {
            return !Arrays.equals(this.h(), localSharedEspData.h()) ? false : Arrays.deepEquals(this.i(), localSharedEspData.i());
         } else {
            return false;
         }
      }
   }

   protected boolean a(Object paramObject) {
      return paramObject instanceof SharedEspData;
   }

   @Override
   public int hashCode() {
      byte localByte = 59;
      int localInt = 1;
      long localLong = Double.doubleToLongBits(this.b());
      localInt = localInt * 59 + (int)(localLong >>> 32 ^ localLong);
      long localLong2 = Double.doubleToLongBits(this.c());
      localInt = localInt * 59 + (int)(localLong2 >>> 32 ^ localLong2);
      long localLong3 = Double.doubleToLongBits(this.d());
      localInt = localInt * 59 + (int)(localLong3 >>> 32 ^ localLong3);
      long localLong4 = Double.doubleToLongBits(this.e());
      localInt = localInt * 59 + (int)(localLong4 >>> 32 ^ localLong4);
      long localLong5 = Double.doubleToLongBits(this.f());
      localInt = localInt * 59 + (int)(localLong5 >>> 32 ^ localLong5);
      long localLong6 = Double.doubleToLongBits(this.g());
      localInt = localInt * 59 + (int)(localLong6 >>> 32 ^ localLong6);
      long localLong7 = this.j();
      localInt = localInt * 59 + (int)(localLong7 >>> 32 ^ localLong7);
      String localString = this.a();
      localInt = localInt * 59 + (localString == null ? 43 : localString.hashCode());
      localInt = localInt * 59 + Arrays.hashCode(this.h());
      return localInt * 59 + Arrays.deepHashCode(this.i());
   }

   @Override
   public String toString() {
      return "SharedESPData(displayName="
         + this.a()
         + ", posX="
         + this.b()
         + ", posY="
         + this.c()
         + ", posZ="
         + this.d()
         + ", health="
         + this.e()
         + ", maxHealth="
         + this.f()
         + ", absorption="
         + this.g()
         + ", renderPosition="
         + Arrays.toString(this.h())
         + ", tags="
         + Arrays.deepToString(this.i())
         + ", updateTime="
         + this.j()
         + ")";
   }

   public SharedEspData(String paramString, double paramDouble, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, double[] paramDoubleArray, String[] paramStringArray, long paramLong) {
      this.a = paramString;
      this.b = paramDouble;
      this.c = paramDouble2;
      this.d = paramDouble3;
      this.e = paramDouble4;
      this.f = paramDouble5;
      this.g = paramDouble6;
      this.h = paramDoubleArray;
      this.i = paramStringArray;
      this.j = paramLong;
   }
}
