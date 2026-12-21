package a;

public enum ModuleCategory {
   COMBAT("Combat", IconGlyphs.b),
   MOVEMENT("Movement", IconGlyphs.c),
   RENDER("Render", IconGlyphs.d),
   MISC("Misc", IconGlyphs.e);

   private final String b;
   private final String c;

   private ModuleCategory(String paramString, String paramString2) {
      this.b = paramString;
      this.c = paramString2;
   }

   public String a() {
      return this.b;
   }

   public String b() {
      return this.c;
   }
}
