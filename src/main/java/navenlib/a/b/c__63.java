package navenlib.a.b;

public enum c__63 {
   NIL(false, false),
   BOOLEAN(false, false),
   INTEGER(true, false),
   FLOAT(true, false),
   STRING(false, true),
   BINARY(false, true),
   ARRAY(false, false),
   MAP(false, false),
   EXTENSION(false, false);

   private final boolean b;
   private final boolean c;

   private c__63(boolean var3, boolean var4) {
      this.b = var3;
      this.c = var4;
   }

   public boolean b() {
      return this == NIL;
   }

   public boolean c() {
      return this == BOOLEAN;
   }

   public boolean d() {
      return this.b;
   }

   public boolean e() {
      return this == INTEGER;
   }

   public boolean f() {
      return this == FLOAT;
   }

   public boolean g() {
      return this.c;
   }

   public boolean h() {
      return this == STRING;
   }

   public boolean i() {
      return this == BINARY;
   }

   public boolean j() {
      return this == ARRAY;
   }

   public boolean k() {
      return this == MAP;
   }

   public boolean l() {
      return this == EXTENSION;
   }
}


