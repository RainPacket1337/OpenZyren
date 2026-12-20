package navenlib.a.b;

public enum d__64 {
   NULL(c__63.NIL),
   BOOLEAN(c__63.BOOLEAN),
   LONG(c__63.INTEGER),
   BIG_INTEGER(c__63.INTEGER),
   DOUBLE(c__63.FLOAT),
   BYTE_ARRAY(c__63.BINARY),
   RAW_STRING(c__63.STRING),
   LIST(c__63.ARRAY),
   MAP(c__63.MAP),
   EXTENSION(c__63.EXTENSION),
   TIMESTAMP(c__63.EXTENSION);

   private final c__63 b;
   private static final d__64[] c = c();

   private d__64(c__63 var3) {
      this.b = var3;
   }

   public c__63 b() {
      return this.b;
   }

   private static d__64[] c() {
      return new d__64[]{NULL, BOOLEAN, LONG, BIG_INTEGER, DOUBLE, BYTE_ARRAY, RAW_STRING, LIST, MAP, EXTENSION, TIMESTAMP};
   }
}


