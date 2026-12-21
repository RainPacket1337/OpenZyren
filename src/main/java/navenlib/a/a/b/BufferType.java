package navenlib.a.a.b;

enum BufferType {
   ARGS_LONG_LONG,
   ARGS_LONG_INT_REF,
   ARGS_LONG_INT,
   ARGS_INT_INT,
   ARGS_MB_INT_INT;

   private static final BufferType[] b = b();

   private static BufferType[] b() {
      return new BufferType[]{ARGS_LONG_LONG, ARGS_LONG_INT_REF, ARGS_LONG_INT, ARGS_INT_INT, ARGS_MB_INT_INT};
   }
}


