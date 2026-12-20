package a;

public class cs__6373 implements c2 {
   private float a;

   public cs__6373(float var1) {
      this.a = var1;
   }

   public float a() {
      return this.a;
   }

   public void a(float var1) {
      this.a = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof cs__6373 var2) {
         return !var2.a(this) ? false : Float.compare(this.a(), var2.a()) == 0;
      } else {
         return false;
      }
   }

   protected boolean a(Object var1) {
      return var1 instanceof cs__6373;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      byte var2 = 1;
      return var2 * 59 + Float.floatToIntBits(this.a());
   }

   @Override
   public String toString() {
      return "EventUpdateFoV(fov=" + this.a() + ")";
   }
}
