package a;

public class D__44 implements c2 {
   private final int a;
   private final boolean b;

   public int a() {
      return this.a;
   }

   public boolean b() {
      return this.b;
   }

   public boolean a(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof D__44 var2) {
         if (!var2.c(this)) {
            return false;
         } else {
            return this.a() != var2.a() ? false : this.b() == var2.b();
         }
      } else {
         return false;
      }
   }

   protected boolean c(Object var1) {
      return var1 instanceof D__44;
   }

   public int c() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + this.a();
      return var2 * 59 + (this.b() ? 79 : 97);
   }

   public String d() {
      return "EventMouseClick(key=" + this.a() + ", state=" + this.b() + ")";
   }

   public D__44(int var1, boolean var2) {
      this.a = var1;
      this.b = var2;
   }
}
