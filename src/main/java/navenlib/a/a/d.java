package navenlib.a.a;

import navenlib.a.a.a.c;
import navenlib.a.b.c__63;

public enum d {
   POSFIXINT(c__63.INTEGER),
   FIXMAP(c__63.MAP),
   FIXARRAY(c__63.ARRAY),
   FIXSTR(c__63.STRING),
   NIL(c__63.NIL),
   NEVER_USED(null),
   BOOLEAN(c__63.BOOLEAN),
   BIN8(c__63.BINARY),
   BIN16(c__63.BINARY),
   BIN32(c__63.BINARY),
   EXT8(c__63.EXTENSION),
   EXT16(c__63.EXTENSION),
   EXT32(c__63.EXTENSION),
   FLOAT32(c__63.FLOAT),
   FLOAT64(c__63.FLOAT),
   UINT8(c__63.INTEGER),
   UINT16(c__63.INTEGER),
   UINT32(c__63.INTEGER),
   UINT64(c__63.INTEGER),
   INT8(c__63.INTEGER),
   INT16(c__63.INTEGER),
   INT32(c__63.INTEGER),
   INT64(c__63.INTEGER),
   FIXEXT1(c__63.EXTENSION),
   FIXEXT2(c__63.EXTENSION),
   FIXEXT4(c__63.EXTENSION),
   FIXEXT8(c__63.EXTENSION),
   FIXEXT16(c__63.EXTENSION),
   STR8(c__63.STRING),
   STR16(c__63.STRING),
   STR32(c__63.STRING),
   ARRAY16(c__63.ARRAY),
   ARRAY32(c__63.ARRAY),
   MAP16(c__63.MAP),
   MAP32(c__63.MAP),
   NEGFIXINT(c__63.INTEGER);

   private static final d[] b = new d[256];
   private final c__63 c;
   private static final d[] d = c();

   private d(c__63 var3) {
      this.c = var3;
   }

   public c__63 b() throws p {
      if (this == NEVER_USED) {
         throw new p("Cannot convert NEVER_USED to ValueType");
      } else {
         return this.c;
      }
   }

   public static d b(byte var0) {
      return b[var0 & 255];
   }

   @c
   static d c(byte var0) {
      if (g.c(var0)) {
         return POSFIXINT;
      } else if (g.d(var0)) {
         return NEGFIXINT;
      } else if (g.e(var0)) {
         return FIXSTR;
      } else if (g.f(var0)) {
         return FIXARRAY;
      } else if (g.g(var0)) {
         return FIXMAP;
      } else {
         switch (var0) {
            case -64:
               return NIL;
            case -63:
            default:
               return NEVER_USED;
            case -62:
            case -61:
               return BOOLEAN;
            case -60:
               return BIN8;
            case -59:
               return BIN16;
            case -58:
               return BIN32;
            case -57:
               return EXT8;
            case -56:
               return EXT16;
            case -55:
               return EXT32;
            case -54:
               return FLOAT32;
            case -53:
               return FLOAT64;
            case -52:
               return UINT8;
            case -51:
               return UINT16;
            case -50:
               return UINT32;
            case -49:
               return UINT64;
            case -48:
               return INT8;
            case -47:
               return INT16;
            case -46:
               return INT32;
            case -45:
               return INT64;
            case -44:
               return FIXEXT1;
            case -43:
               return FIXEXT2;
            case -42:
               return FIXEXT4;
            case -41:
               return FIXEXT8;
            case -40:
               return FIXEXT16;
            case -39:
               return STR8;
            case -38:
               return STR16;
            case -37:
               return STR32;
            case -36:
               return ARRAY16;
            case -35:
               return ARRAY32;
            case -34:
               return MAP16;
            case -33:
               return MAP32;
         }
      }
   }

   private static d[] c() {
      return new d[]{
         POSFIXINT,
         FIXMAP,
         FIXARRAY,
         FIXSTR,
         NIL,
         NEVER_USED,
         BOOLEAN,
         BIN8,
         BIN16,
         BIN32,
         EXT8,
         EXT16,
         EXT32,
         FLOAT32,
         FLOAT64,
         UINT8,
         UINT16,
         UINT32,
         UINT64,
         INT8,
         INT16,
         INT32,
         INT64,
         FIXEXT1,
         FIXEXT2,
         FIXEXT4,
         FIXEXT8,
         FIXEXT16,
         STR8,
         STR16,
         STR32,
         ARRAY16,
         ARRAY32,
         MAP16,
         MAP32,
         NEGFIXINT
      };
   }

   static {
      for (int var0 = 0; var0 <= 255; var0++) {
         d var1 = c((byte)var0);
         b[var0] = var1;
      }
   }
}


