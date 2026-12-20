package a;

public enum ModuleCategory {
   COMBAT("Combat", bY__6259.b),
   MOVEMENT("Movement", bY__6259.c),
   RENDER("Render", bY__6259.d),
   MISC("Misc", bY__6259.e);

   private final String b;
   private final String c;

   private ModuleCategory(String var3, String var4) {
      this.b = var3;
      this.c = var4;
   }

   public String a() {
      return this.b;
   }

   public String b() {
      return this.c;
   }
}
