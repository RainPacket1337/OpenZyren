package a;

class ModuleToggleEntry {
   final Module b;
   long c;
   boolean d;
   final AnimatedFloat e;
   final AnimatedFloat f;
   final AnimatedFloat g;

   ModuleToggleEntry(Module paramModule, long paramLong, boolean paramBoolean) {
      this.b = paramModule;
      this.c = paramLong;
      this.d = paramBoolean;
      this.e = new AnimatedFloat(paramBoolean ? 1.0F : 0.0F, paramBoolean ? 1.0F : 0.0F, 0.3F);
      this.f = new AnimatedFloat(1.0F, 1.0F, 0.3F);
      this.g = new AnimatedFloat(1.0F, 0.0F, 0.5F);
   }

   void b(boolean paramBoolean, long paramLong) {
      boolean localBoolean = this.d != paramBoolean;
      this.d = paramBoolean;
      this.c = paramLong;
      this.e.a = paramBoolean ? 1.0F : 0.0F;
      this.f.c = 1.0F;
      this.f.a = 1.0F;
      if (localBoolean) {
         this.g.c = 0.0F;
         this.g.a = 1.0F;
      }
   }

   void b() {
      this.e.a(true);
      this.g.a(true);
      long localLong = System.currentTimeMillis();
      float localFloat = (float)(localLong - this.c);
      this.f.a = 1.0F - Math.min(localFloat / 1500.0F, 1.0F);
      this.f.a(true);
   }
}
