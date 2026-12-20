package a;

public class cz__637a implements c2 {
   public static Object a;
   public static Object b;
   private float c;
   private float d;
   private boolean e;
   private boolean f;
   private double g;

   public float a() {
      return this.c;
   }

   public float b() {
      return this.d;
   }

   public boolean c() {
      return this.e;
   }

   public boolean d() {
      return this.f;
   }

   public double e() {
      return this.g;
   }

   public void a(float var1) {
      this.c = var1;
   }

   public void b(float var1) {
      this.d = var1;
   }

   public void a(boolean var1) {
      this.e = var1;
   }

   public void b(boolean var1) {
      this.f = var1;
   }

   public void a(double var1) {
      this.g = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof cz__637a var2) {
         if (!var2.a(this)) {
            return false;
         } else if (Float.compare(this.a(), var2.a()) != 0) {
            return false;
         } else if (Float.compare(this.b(), var2.b()) != 0) {
            return false;
         } else if (this.c() != var2.c()) {
            return false;
         } else {
            return this.d() != var2.d() ? false : Double.compare(this.e(), var2.e()) == 0;
         }
      } else {
         return false;
      }
   }

   protected boolean a(Object var1) {
      return var1 instanceof cz__637a;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + Float.floatToIntBits(this.a());
      var2 = var2 * 59 + Float.floatToIntBits(this.b());
      var2 = var2 * 59 + (this.c() ? 79 : 97);
      var2 = var2 * 59 + (this.d() ? 79 : 97);
      long var3 = Double.doubleToLongBits(this.e());
      return var2 * 59 + (int)(var3 >>> 32 ^ var3);
   }

   @Override
   public String toString() {
      return "EventMoveInput(forward="
         + this.a()
         + ", strafe="
         + this.b()
         + ", jump="
         + this.c()
         + ", sneak="
         + this.d()
         + ", sneakSlowDownMultiplier="
         + this.e()
         + ")";
   }

   public cz__637a(float var1, float var2, boolean var3, boolean var4, double var5) {
      this.c = var1;
      this.d = var2;
      this.e = var3;
      this.f = var4;
      this.g = var5;
   }
}
