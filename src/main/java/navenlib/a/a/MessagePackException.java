package navenlib.a.a;

public class MessagePackException extends RuntimeException {
   public static final IllegalStateException b = new IllegalStateException("Cannot reach here");

   public MessagePackException() {
   }

   public MessagePackException(String paramString) {
      super(paramString);
   }

   public MessagePackException(String paramString, Throwable paramThrowable) {
      super(paramString, paramThrowable);
   }

   public MessagePackException(Throwable paramThrowable) {
      super(paramThrowable);
   }

   public static UnsupportedOperationException b(String paramString) {
      return new UnsupportedOperationException(paramString);
   }
}


