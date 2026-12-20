package a;

class d1 {
   final Module b;
   long c;
   boolean d;
   final bJ__624a e;
   final bJ__624a f;
   final bJ__624a g;

   d1(Module var1, long var2, boolean var4) {
      this.b = var1;
      this.c = var2;
      this.d = var4;
      this.e = new bJ__624a(var4 ? 1.0F : 0.0F, var4 ? 1.0F : 0.0F, 0.3F);
      this.f = new bJ__624a(1.0F, 1.0F, 0.3F);
      this.g = new bJ__624a(1.0F, 0.0F, 0.5F);
   }

   void b(boolean var1, long var2) {
      boolean var4 = this.d != var1;
      this.d = var1;
      this.c = var2;
      this.e.a = var1 ? 1.0F : 0.0F;
      this.f.c = 1.0F;
      this.f.a = 1.0F;
      if (var4) {
         this.g.c = 0.0F;
         this.g.a = 1.0F;
      }
   }

   void b() {
      this.e.a(true);
      this.g.a(true);
      long var1 = System.currentTimeMillis();
      float var3 = (float)(var1 - this.c);
      this.f.a = 1.0F - Math.min(var3 / 1500.0F, 1.0F);
      this.f.a(true);
   }
}
