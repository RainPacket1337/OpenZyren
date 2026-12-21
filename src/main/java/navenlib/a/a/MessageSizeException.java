package navenlib.a.a;

public class MessageSizeException extends MessagePackException {
   private final long a;

   public MessageSizeException(long paramLong) {
      this.a = paramLong;
   }

   public MessageSizeException(String paramString, long paramLong) {
      super(paramString);
      this.a = paramLong;
   }

   public long b() {
      return this.a;
   }
}


