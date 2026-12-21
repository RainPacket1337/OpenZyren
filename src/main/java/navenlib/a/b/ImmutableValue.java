package navenlib.a.b;

public interface ImmutableValue extends Value {
   ImmutableNilValue asImmutableNilValue();

   ImmutableBooleanValue asImmutableBooleanValue();

   ImmutableIntegerValue asImmutableIntegerValue();

   ImmutableFloatValue asImmutableFloatValue();

   ImmutableArrayValue asImmutableArrayValue();

   ImmutableMapValue asImmutableMapValue();

   ImmutableRawValue asImmutableRawValue();

   ImmutableBinaryValue asImmutableBinaryValue();

   ImmutableStringValue asImmutableStringValue();

   ImmutableTimestampValue asImmutableTimestampValue();
}


