package navenlib.a.a;

public class ExtensionTypeHeader {
   private final byte type;
   private final int length;

   public ExtensionTypeHeader(byte paramByte, int paramInt) {
      Preconditions.b(paramInt >= 0, "length must be >= 0");
      this.type = paramByte;
      this.length = paramInt;
   }

   public static byte checkedTypeCode(int paramInt) {
      Preconditions.b(-128 <= paramInt && paramInt <= 127, "Extension type code must be within the range of byte");
      return (byte)paramInt;
   }

   public byte getType() {
      return this.type;
   }

   public boolean isTimestamp() {
      return this.type == -1;
   }

   public int getLength() {
      return this.length;
   }

   @Override
   public int hashCode() {
      return (this.type + 31) * 31 + this.length;
   }

   @Override
   public boolean equals(Object paramObject) {
      return paramObject instanceof ExtensionTypeHeader localExtensionTypeHeader ? this.type == localExtensionTypeHeader.type && this.length == localExtensionTypeHeader.length : false;
   }

   @Override
   public String toString() {
      return String.format("ExtensionTypeHeader(type:%d, length:%,d)", this.type, this.length);
   }
}


