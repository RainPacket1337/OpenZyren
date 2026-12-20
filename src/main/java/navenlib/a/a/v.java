package navenlib.a.a;

import java.math.BigInteger;

public class v extends u {
   private final BigInteger a;

   public v(BigInteger var1) {
      this.a = var1;
   }

   public v(long var1) {
      this(BigInteger.valueOf(var1));
   }

   public v(String var1, BigInteger var2) {
      super(var1);
      this.a = var2;
   }

   public BigInteger b() {
      return this.a;
   }

   @Override
   public String getMessage() {
      return this.a.toString();
   }
}


