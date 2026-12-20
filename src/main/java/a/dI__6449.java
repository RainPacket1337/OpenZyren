package a;

public class dI__6449 implements c2 {
   private boolean a;

   public boolean a() {
      return this.a;
   }

   public void a(boolean var1) {
      this.a = var1;
   }

   public boolean b(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof dI__6449 var2) {
         return !var2.c(this) ? false : this.a() == var2.a();
      } else {
         return false;
      }
   }

   protected boolean c(Object var1) {
      return var1 instanceof dI__6449;
   }

   public int b() {
      byte var1 = 59;
      byte var2 = 1;
      return var2 * 59 + (this.a() ? 79 : 97);
   }

   public String c() {
      return "EventSlowdown(slowdown=" + this.a() + ")";
   }

   public dI__6449(boolean var1) {
      this.a = var1;
   }
}
