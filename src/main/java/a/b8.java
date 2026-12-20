package a;

public class b8 implements c2 {
   private boolean a;

   public boolean a() {
      return this.a;
   }

   public void a(boolean var1) {
      this.a = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof b8 var2) {
         return !var2.a(this) ? false : this.a() == var2.a();
      } else {
         return false;
      }
   }

   protected boolean a(Object var1) {
      return var1 instanceof b8;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      byte var2 = 1;
      return var2 * 59 + (this.a() ? 79 : 97);
   }

   @Override
   public String toString() {
      return "EventStayingOnGroundSurface(stay=" + this.a() + ")";
   }

   public b8(boolean var1) {
      this.a = var1;
   }
}
