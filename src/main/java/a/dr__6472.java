package a;

public class dr__6472 implements c2 {
   private float a;
   private float b;

   public dr__6472(float var1, float var2) {
      this.a = var1;
      this.b = var2;
   }

   public float a() {
      return this.a;
   }

   public float b() {
      return this.b;
   }

   public void a(float var1) {
      this.a = var1;
   }

   public void b(float var1) {
      this.b = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof dr__6472 var2) {
         if (!var2.a(this)) {
            return false;
         } else {
            return Float.compare(this.a(), var2.a()) != 0 ? false : Float.compare(this.b(), var2.b()) == 0;
         }
      } else {
         return false;
      }
   }

   protected boolean a(Object var1) {
      return var1 instanceof dr__6472;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + Float.floatToIntBits(this.a());
      return var2 * 59 + Float.floatToIntBits(this.b());
   }

   @Override
   public String toString() {
      return "EventUseItemRayTrace(yaw=" + this.a() + ", pitch=" + this.b() + ")";
   }
}
