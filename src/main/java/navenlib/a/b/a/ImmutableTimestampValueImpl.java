package navenlib.a.b.a;
import navenlib.a.b.ImmutableArrayValue;
import navenlib.a.b.ImmutableBinaryValue;
import navenlib.a.b.ImmutableBooleanValue;
import navenlib.a.b.ImmutableFloatValue;
import navenlib.a.b.ImmutableIntegerValue;
import navenlib.a.b.ImmutableMapValue;
import navenlib.a.b.ImmutableNilValue;
import navenlib.a.b.ImmutableNumberValue;
import navenlib.a.b.ImmutableRawValue;
import navenlib.a.b.ImmutableStringValue;
import navenlib.a.b.ImmutableValue;

import navenlib.a.b.ExtensionValue;
import navenlib.a.b.ImmutableExtensionValue;
import navenlib.a.b.ImmutableTimestampValue;
import navenlib.a.b.ValueType;
import navenlib.a.b.TimestampValue;
import navenlib.a.b.Value;
import java.io.IOException;
import java.time.Instant;
import java.util.Arrays;

public class ImmutableTimestampValueImpl extends AbstractImmutableValue implements ImmutableExtensionValue, ImmutableTimestampValue {
   private final Instant b;
   private byte[] c;

   public ImmutableTimestampValueImpl(Instant paramInstant) {
      this.b = paramInstant;
   }

   @Override
   public boolean isTimestampValue() {
      return true;
   }

   @Override
   public byte getType() {
      return -1;
   }

   @Override
   public ValueType getValueType() {
      return ValueType.EXTENSION;
   }

   public ImmutableTimestampValue immutableValue() {
      return this;
   }

   @Override
   public ImmutableExtensionValue asExtensionValue() {
      return this;
   }

   @Override
   public ImmutableTimestampValue asImmutableTimestampValue() {
      return this;
   }

   @Override
   public byte[] getData() {
      if (this.c == null) {
         long localLong = this.getEpochSecond();
         int localInt = this.getNano();
         byte[] localByteArray;
         if (localLong >>> 34 == 0L) {
            long localLong2 = (long)localInt << 34 | localLong;
            if ((localLong2 & -4294967296L) == 0L) {
               localByteArray = new byte[4];
               navenlib.a.a.b.MessageBuffer.b(localByteArray).c(0, (int)localLong);
            } else {
               localByteArray = new byte[8];
               navenlib.a.a.b.MessageBuffer.b(localByteArray).b(0, localLong2);
            }
         } else {
            localByteArray = new byte[12];
            navenlib.a.a.b.MessageBuffer localMessageBuffer = navenlib.a.a.b.MessageBuffer.b(localByteArray);
            localMessageBuffer.c(0, localInt);
            localMessageBuffer.b(4, localLong);
         }

         this.c = localByteArray;
      }

      return this.c;
   }

   @Override
   public long getEpochSecond() {
      return this.b.getEpochSecond();
   }

   @Override
   public int getNano() {
      return this.b.getNano();
   }

   @Override
   public long toEpochMilli() {
      return this.b.toEpochMilli();
   }

   @Override
   public Instant toInstant() {
      return this.b;
   }

   @Override
   public void writeTo(navenlib.a.a.MessagePacker paramMessagePacker) throws IOException {
      paramMessagePacker.packTimestamp(this.b);
   }

   @Override
   public boolean equals(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (paramObject instanceof Value localValue) {
         if (!localValue.isExtensionValue()) {
            return false;
         } else {
            ExtensionValue localExtensionValue = localValue.asExtensionValue();
            return localExtensionValue instanceof TimestampValue localTimestampValue ? this.b.equals(localTimestampValue.toInstant()) : -1 == localExtensionValue.getType() && Arrays.equals(this.getData(), localExtensionValue.getData());
         }
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int localInt = -1;
      localInt *= 31;
      return this.b.hashCode();
   }

   @Override
   public String toJson() {
      return "\"" + this.toInstant().toString() + "\"";
   }

   @Override
   public String toString() {
      return this.toInstant().toString();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableMapValue asImmutableMapValue() {
      return super.asImmutableMapValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableArrayValue asImmutableArrayValue() {
      return super.asImmutableArrayValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableStringValue asImmutableStringValue() {
      return super.asImmutableStringValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableBinaryValue asImmutableBinaryValue() {
      return super.asImmutableBinaryValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableRawValue asImmutableRawValue() {
      return super.asImmutableRawValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableFloatValue asImmutableFloatValue() {
      return super.asImmutableFloatValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableIntegerValue asImmutableIntegerValue() {
      return super.asImmutableIntegerValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableNumberValue asNumberValue() {
      return super.asNumberValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableBooleanValue asImmutableBooleanValue() {
      return super.asImmutableBooleanValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableNilValue asImmutableNilValue() {
      return super.asImmutableNilValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isExtensionValue() {
      return super.isExtensionValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isMapValue() {
      return super.isMapValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isArrayValue() {
      return super.isArrayValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isStringValue() {
      return super.isStringValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isBinaryValue() {
      return super.isBinaryValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isRawValue() {
      return super.isRawValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isFloatValue() {
      return super.isFloatValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isIntegerValue() {
      return super.isIntegerValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isNumberValue() {
      return super.isNumberValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isBooleanValue() {
      return super.isBooleanValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isNilValue() {
      return super.isNilValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public TimestampValue asTimestampValue() {
      return this.asImmutableTimestampValue();
   }
}


