package a;

// $VF: synthetic class
class ValueBuilderSwitchTable {
   static final int[] a = new int[ValueType.values().length];

   static {
      try {
         a[ValueType.BOOLEAN.ordinal()] = 1;
      } catch (NoSuchFieldError caughtNoSuchFieldError) {
      }

      try {
         a[ValueType.FLOAT.ordinal()] = 2;
      } catch (NoSuchFieldError caughtNoSuchFieldError2) {
      }

      try {
         a[ValueType.MODE.ordinal()] = 3;
      } catch (NoSuchFieldError caughtNoSuchFieldError3) {
      }

      try {
         a[ValueType.STRING.ordinal()] = 4;
      } catch (NoSuchFieldError caughtNoSuchFieldError4) {
      }
   }
}
