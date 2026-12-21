package navenlib.a.a;

import java.math.BigInteger;

public class MessageIntegerOverflowException extends MessageTypeException {
   private final BigInteger a;

   public MessageIntegerOverflowException(BigInteger paramBigInteger) {
      this.a = paramBigInteger;
   }

   public MessageIntegerOverflowException(long paramLong) {
      this(BigInteger.valueOf(paramLong));
   }

   public MessageIntegerOverflowException(String paramString, BigInteger paramBigInteger) {
      super(paramString);
      this.a = paramBigInteger;
   }

   public BigInteger b() {
      return this.a;
   }

   @Override
   public String getMessage() {
      return this.a.toString();
   }
}


