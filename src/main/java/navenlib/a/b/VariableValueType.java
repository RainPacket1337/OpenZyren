package navenlib.a.b;

public enum VariableValueType {
   NULL(ValueType.NIL),
   BOOLEAN(ValueType.BOOLEAN),
   LONG(ValueType.INTEGER),
   BIG_INTEGER(ValueType.INTEGER),
   DOUBLE(ValueType.FLOAT),
   BYTE_ARRAY(ValueType.BINARY),
   RAW_STRING(ValueType.STRING),
   LIST(ValueType.ARRAY),
   MAP(ValueType.MAP),
   EXTENSION(ValueType.EXTENSION),
   TIMESTAMP(ValueType.EXTENSION);

   private final ValueType b;
   private static final VariableValueType[] c = c();

   private VariableValueType(ValueType paramValueType) {
      this.b = paramValueType;
   }

   public ValueType b() {
      return this.b;
   }

   private static VariableValueType[] c() {
      return new VariableValueType[]{NULL, BOOLEAN, LONG, BIG_INTEGER, DOUBLE, BYTE_ARRAY, RAW_STRING, LIST, MAP, EXTENSION, TIMESTAMP};
   }
}


