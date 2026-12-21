package navenlib.a.b;

abstract class VariableValueAccessor implements Value {
   final Variable b;

   VariableValueAccessor(Variable paramVariable) {
      this.b = paramVariable;
   }

   @Override
   public boolean isNilValue() {
      return this.getValueType().isNilType();
   }

   @Override
   public boolean isBooleanValue() {
      return this.getValueType().isBooleanType();
   }

   @Override
   public boolean isNumberValue() {
      return this.getValueType().isNumberType();
   }

   @Override
   public boolean isIntegerValue() {
      return this.getValueType().isIntegerType();
   }

   @Override
   public boolean isFloatValue() {
      return this.getValueType().isFloatType();
   }

   @Override
   public boolean isRawValue() {
      return this.getValueType().isRawType();
   }

   @Override
   public boolean isBinaryValue() {
      return this.getValueType().isBinaryType();
   }

   @Override
   public boolean isStringValue() {
      return this.getValueType().isStringType();
   }

   @Override
   public boolean isArrayValue() {
      return this.getValueType().isArrayType();
   }

   @Override
   public boolean isMapValue() {
      return this.getValueType().isMapType();
   }

   @Override
   public boolean isExtensionValue() {
      return this.getValueType().isExtensionType();
   }

   @Override
   public boolean isTimestampValue() {
      return false;
   }

   @Override
   public NilValue asNilValue() {
      throw new navenlib.a.a.MessageTypeCastException();
   }

   @Override
   public BooleanValue asBooleanValue() {
      throw new navenlib.a.a.MessageTypeCastException();
   }

   @Override
   public NumberValue asNumberValue() {
      throw new navenlib.a.a.MessageTypeCastException();
   }

   @Override
   public IntegerValue asIntegerValue() {
      throw new navenlib.a.a.MessageTypeCastException();
   }

   @Override
   public FloatValue asFloatValue() {
      throw new navenlib.a.a.MessageTypeCastException();
   }

   @Override
   public RawValue asRawValue() {
      throw new navenlib.a.a.MessageTypeCastException();
   }

   @Override
   public BinaryValue asBinaryValue() {
      throw new navenlib.a.a.MessageTypeCastException();
   }

   @Override
   public StringValue asStringValue() {
      throw new navenlib.a.a.MessageTypeCastException();
   }

   @Override
   public ArrayValue asArrayValue() {
      throw new navenlib.a.a.MessageTypeCastException();
   }

   @Override
   public MapValue asMapValue() {
      throw new navenlib.a.a.MessageTypeCastException();
   }

   @Override
   public ExtensionValue asExtensionValue() {
      throw new navenlib.a.a.MessageTypeCastException();
   }

   @Override
   public TimestampValue asTimestampValue() {
      throw new navenlib.a.a.MessageTypeCastException();
   }

   public boolean a(Object paramObject) {
      return this.b.equals(paramObject);
   }

   public int K() {
      return this.b.hashCode();
   }

   @Override
   public String toJson() {
      return this.b.toJson();
   }

   public String L() {
      return this.b.toString();
   }
}



