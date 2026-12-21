package a;

class WrappedException extends RuntimeException {
   private static final long a = 1L;

   WrappedException(Exception paramException) {
      super(paramException);
   }
}
