package navenlib.a.a;

import navenlib.a.b.ValueType;

// $VF: synthetic class
class UnpackerSwitchTable {
   static final int[] b;
   static final int[] c = new int[ValueType.values().length];

   static {
      try {
         c[ValueType.NIL.ordinal()] = 1;
      } catch (NoSuchFieldError caughtNoSuchFieldError) {
      }

      try {
         c[ValueType.BOOLEAN.ordinal()] = 2;
      } catch (NoSuchFieldError caughtNoSuchFieldError2) {
      }

      try {
         c[ValueType.INTEGER.ordinal()] = 3;
      } catch (NoSuchFieldError caughtNoSuchFieldError3) {
      }

      try {
         c[ValueType.FLOAT.ordinal()] = 4;
      } catch (NoSuchFieldError caughtNoSuchFieldError4) {
      }

      try {
         c[ValueType.STRING.ordinal()] = 5;
      } catch (NoSuchFieldError caughtNoSuchFieldError5) {
      }

      try {
         c[ValueType.BINARY.ordinal()] = 6;
      } catch (NoSuchFieldError caughtNoSuchFieldError6) {
      }

      try {
         c[ValueType.ARRAY.ordinal()] = 7;
      } catch (NoSuchFieldError caughtNoSuchFieldError7) {
      }

      try {
         c[ValueType.MAP.ordinal()] = 8;
      } catch (NoSuchFieldError caughtNoSuchFieldError8) {
      }

      try {
         c[ValueType.EXTENSION.ordinal()] = 9;
      } catch (NoSuchFieldError caughtNoSuchFieldError9) {
      }

      b = new int[MessageFormat.values().length];

      try {
         b[MessageFormat.POSFIXINT.ordinal()] = 1;
      } catch (NoSuchFieldError caughtNoSuchFieldError10) {
      }

      try {
         b[MessageFormat.NEGFIXINT.ordinal()] = 2;
      } catch (NoSuchFieldError caughtNoSuchFieldError11) {
      }

      try {
         b[MessageFormat.BOOLEAN.ordinal()] = 3;
      } catch (NoSuchFieldError caughtNoSuchFieldError12) {
      }

      try {
         b[MessageFormat.NIL.ordinal()] = 4;
      } catch (NoSuchFieldError caughtNoSuchFieldError13) {
      }

      try {
         b[MessageFormat.FIXMAP.ordinal()] = 5;
      } catch (NoSuchFieldError caughtNoSuchFieldError14) {
      }

      try {
         b[MessageFormat.FIXARRAY.ordinal()] = 6;
      } catch (NoSuchFieldError caughtNoSuchFieldError15) {
      }

      try {
         b[MessageFormat.FIXSTR.ordinal()] = 7;
      } catch (NoSuchFieldError caughtNoSuchFieldError16) {
      }

      try {
         b[MessageFormat.INT8.ordinal()] = 8;
      } catch (NoSuchFieldError caughtNoSuchFieldError17) {
      }

      try {
         b[MessageFormat.UINT8.ordinal()] = 9;
      } catch (NoSuchFieldError caughtNoSuchFieldError18) {
      }

      try {
         b[MessageFormat.INT16.ordinal()] = 10;
      } catch (NoSuchFieldError caughtNoSuchFieldError19) {
      }

      try {
         b[MessageFormat.UINT16.ordinal()] = 11;
      } catch (NoSuchFieldError caughtNoSuchFieldError20) {
      }

      try {
         b[MessageFormat.INT32.ordinal()] = 12;
      } catch (NoSuchFieldError caughtNoSuchFieldError21) {
      }

      try {
         b[MessageFormat.UINT32.ordinal()] = 13;
      } catch (NoSuchFieldError caughtNoSuchFieldError22) {
      }

      try {
         b[MessageFormat.FLOAT32.ordinal()] = 14;
      } catch (NoSuchFieldError caughtNoSuchFieldError23) {
      }

      try {
         b[MessageFormat.INT64.ordinal()] = 15;
      } catch (NoSuchFieldError caughtNoSuchFieldError24) {
      }

      try {
         b[MessageFormat.UINT64.ordinal()] = 16;
      } catch (NoSuchFieldError caughtNoSuchFieldError25) {
      }

      try {
         b[MessageFormat.FLOAT64.ordinal()] = 17;
      } catch (NoSuchFieldError caughtNoSuchFieldError26) {
      }

      try {
         b[MessageFormat.BIN8.ordinal()] = 18;
      } catch (NoSuchFieldError caughtNoSuchFieldError27) {
      }

      try {
         b[MessageFormat.STR8.ordinal()] = 19;
      } catch (NoSuchFieldError caughtNoSuchFieldError28) {
      }

      try {
         b[MessageFormat.BIN16.ordinal()] = 20;
      } catch (NoSuchFieldError caughtNoSuchFieldError29) {
      }

      try {
         b[MessageFormat.STR16.ordinal()] = 21;
      } catch (NoSuchFieldError caughtNoSuchFieldError30) {
      }

      try {
         b[MessageFormat.BIN32.ordinal()] = 22;
      } catch (NoSuchFieldError caughtNoSuchFieldError31) {
      }

      try {
         b[MessageFormat.STR32.ordinal()] = 23;
      } catch (NoSuchFieldError caughtNoSuchFieldError32) {
      }

      try {
         b[MessageFormat.FIXEXT1.ordinal()] = 24;
      } catch (NoSuchFieldError caughtNoSuchFieldError33) {
      }

      try {
         b[MessageFormat.FIXEXT2.ordinal()] = 25;
      } catch (NoSuchFieldError caughtNoSuchFieldError34) {
      }

      try {
         b[MessageFormat.FIXEXT4.ordinal()] = 26;
      } catch (NoSuchFieldError caughtNoSuchFieldError35) {
      }

      try {
         b[MessageFormat.FIXEXT8.ordinal()] = 27;
      } catch (NoSuchFieldError caughtNoSuchFieldError36) {
      }

      try {
         b[MessageFormat.FIXEXT16.ordinal()] = 28;
      } catch (NoSuchFieldError caughtNoSuchFieldError37) {
      }

      try {
         b[MessageFormat.EXT8.ordinal()] = 29;
      } catch (NoSuchFieldError caughtNoSuchFieldError38) {
      }

      try {
         b[MessageFormat.EXT16.ordinal()] = 30;
      } catch (NoSuchFieldError caughtNoSuchFieldError39) {
      }

      try {
         b[MessageFormat.EXT32.ordinal()] = 31;
      } catch (NoSuchFieldError caughtNoSuchFieldError40) {
      }

      try {
         b[MessageFormat.ARRAY16.ordinal()] = 32;
      } catch (NoSuchFieldError caughtNoSuchFieldError41) {
      }

      try {
         b[MessageFormat.ARRAY32.ordinal()] = 33;
      } catch (NoSuchFieldError caughtNoSuchFieldError42) {
      }

      try {
         b[MessageFormat.MAP16.ordinal()] = 34;
      } catch (NoSuchFieldError caughtNoSuchFieldError43) {
      }

      try {
         b[MessageFormat.MAP32.ordinal()] = 35;
      } catch (NoSuchFieldError caughtNoSuchFieldError44) {
      }

      try {
         b[MessageFormat.NEVER_USED.ordinal()] = 36;
      } catch (NoSuchFieldError caughtNoSuchFieldError45) {
      }
   }
}


