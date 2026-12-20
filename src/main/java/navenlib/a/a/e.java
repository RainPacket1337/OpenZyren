package navenlib.a.a;

public class e {
   private final byte b;
   private final int c;

   public e(byte var1, int var2) {
      n.b(var2 >= 0, "length must be >= 0");
      this.b = var1;
      this.c = var2;
   }

   public static byte b(int var0) {
      n.b(-128 <= var0 && var0 <= 127, "Extension type code must be within the range of byte");
      return (byte)var0;
   }

   public byte b() {
      return this.b;
   }

   public boolean c() {
      return this.b == -1;
   }

   public int d() {
      return this.c;
   }

   @Override
   public int hashCode() {
      return (this.b + 31) * 31 + this.c;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof e var2 ? this.b == var2.b && this.c == var2.c : false;
   }

   @Override
   public String toString() {
      return String.format("ExtensionTypeHeader(type:%d, length:%,d)", this.b, this.c);
   }
}


