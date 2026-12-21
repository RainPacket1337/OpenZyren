package navenlib.a.b;

import navenlib.a.a.MessagePacker;
import java.io.IOException;
import java.time.Instant;

class VariableTimestampAccessor extends VariableValueAccessor implements TimestampValue {
   final Variable a;

   VariableTimestampAccessor(Variable paramVariable) {
      super(paramVariable);
      this.a = paramVariable;
   }

   @Override
   public boolean isTimestampValue() {
      return true;
   }

   @Override
   public ValueType getValueType() {
      return ValueType.EXTENSION;
   }

   @Override
   public TimestampValue asTimestampValue() {
      return this;
   }

   public ImmutableTimestampValue M() {
      return (ImmutableTimestampValue)this.a.objectValue;
   }

   @Override
   public byte getType() {
      return ((ImmutableTimestampValue)this.a.objectValue).getType();
   }

   @Override
   public byte[] getData() {
      return ((ImmutableTimestampValue)this.a.objectValue).getData();
   }

   @Override
   public void writeTo(MessagePacker paramMessagePacker) throws IOException {
      ((ImmutableTimestampValue)this.a.objectValue).writeTo(paramMessagePacker);
   }

   @Override
   public long getEpochSecond() {
      return ((ImmutableTimestampValue)this.a.objectValue).getEpochSecond();
   }

   @Override
   public int getNano() {
      return ((ImmutableTimestampValue)this.a.objectValue).getNano();
   }

   @Override
   public long toEpochMilli() {
      return ((ImmutableTimestampValue)this.a.objectValue).toEpochMilli();
   }

   @Override
   public Instant toInstant() {
      return ((ImmutableTimestampValue)this.a.objectValue).toInstant();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableValue immutableValue() {
      return this.M();
   }
}

