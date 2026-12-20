package a;

final class c6 {
   final c_ a = new c_();
   final bi__6269 b = new bi__6269();
   final bi__6269 c = new bi__6269();
   final di__6469 d = new di__6469();
   private int e;
   private int f;

   boolean a(int var1, int var2) {
      int var3 = Math.max(1, var1);
      int var4 = Math.max(1, var2);
      if (this.e == var3 && this.f == var4) {
         return false;
      } else {
         this.e = var3;
         this.f = var4;
         this.d.a(var3, var4);
         this.b.a(var3, var4);
         this.c.a(var3, var4);
         return true;
      }
   }
}
