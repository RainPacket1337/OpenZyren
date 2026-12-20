package navenlib.a.a.b;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.AccessController;

class h {
   static Method b;
   static Method c;
   static Method d;
   static Constructor<?> e;
   static Class<?> f;
   static b g;
   static Method h;

   private h() {
   }

   private static void b(ByteBuffer var0) {
      Object var1 = AccessController.doPrivileged(new i(var0));
      if (var1 instanceof Throwable) {
         throw new RuntimeException((Throwable)var1);
      } else {
         d = (Method)var1;
      }
   }

   private static Object c(ByteBuffer var0) {
      try {
         Method var1 = var0.getClass().getDeclaredMethod("cleaner");
         var1.setAccessible(true);
         var1.invoke(var0);
         return var1;
      } catch (NoSuchMethodException var2) {
         return var2;
      } catch (InvocationTargetException var3) {
         return var3;
      } catch (IllegalAccessException var4) {
         return var4;
      }
   }

   private static Object b(ByteBuffer var0, Method var1) {
      try {
         Method var2 = var1.getReturnType().getDeclaredMethod("clean");
         Object var3 = var1.invoke(var0);
         var2.setAccessible(true);
         var2.invoke(var3);
         return var2;
      } catch (NoSuchMethodException var4) {
         return var4;
      } catch (InvocationTargetException var5) {
         return var5;
      } catch (IllegalAccessException var6) {
         return var6;
      }
   }

   static Object d(ByteBuffer var0) {
      try {
         Method var1 = k.c.getClass().getDeclaredMethod("invokeCleaner", ByteBuffer.class);
         var1.invoke(k.c, var0);
         return var1;
      } catch (NoSuchMethodException var2) {
         return var2;
      } catch (InvocationTargetException var3) {
         return var3;
      } catch (IllegalAccessException var4) {
         return var4;
      }
   }

   static void b(Object var0) {
      try {
         if (k.d <= 8) {
            Object var1 = b.invoke(var0);
            c.invoke(var1);
         } else {
            d.invoke(k.c, var0);
         }
      } catch (Throwable var2) {
         throw new RuntimeException(var2);
      }
   }

   static boolean c(Object var0) {
      return f.isInstance(var0);
   }

   static ByteBuffer b(long var0, int var2, int var3, ByteBuffer var4) {
      if (e == null) {
         throw new IllegalStateException(
            "Can't create a new DirectByteBuffer. In JDK17+, two JVM options needs to be set: --add-opens=java.base/java.nio=ALL-UNNAMED and --add-opens=java.base/sun.nio.ch=ALL-UNNAMED"
         );
      } else {
         try {
            switch (g) {
               case ARGS_LONG_LONG:
                  return (ByteBuffer)e.newInstance(var0 + (long)var2, (long)var3);
               case ARGS_LONG_INT_REF:
                  return (ByteBuffer)e.newInstance(var0 + (long)var2, var3, var4);
               case ARGS_LONG_INT:
                  return (ByteBuffer)e.newInstance(var0 + (long)var2, var3);
               case ARGS_INT_INT:
                  return (ByteBuffer)e.newInstance((int)var0 + var2, var3);
               case ARGS_MB_INT_INT:
                  return (ByteBuffer)e.newInstance(h.invoke(null, var0 + (long)var2, var3), var3, 0);
               default:
                  throw new IllegalStateException("Unexpected value");
            }
         } catch (Throwable var6) {
            throw new RuntimeException(var6);
         }
      }
   }

   static {
      try {
         ByteBuffer var0 = ByteBuffer.allocateDirect(1);
         f = var0.getClass();
         Object var1 = null;
         Object var2 = null;
         Method var3 = null;

         try {
            var1 = f.getDeclaredConstructor(long.class, long.class);
            var2 = navenlib.a.a.b.b.ARGS_LONG_LONG;
         } catch (NoSuchMethodException var12) {
            try {
               var1 = f.getDeclaredConstructor(long.class, int.class, Object.class);
               var2 = navenlib.a.a.b.b.ARGS_LONG_INT_REF;
            } catch (NoSuchMethodException var11) {
               try {
                  var1 = f.getDeclaredConstructor(long.class, int.class);
                  var2 = navenlib.a.a.b.b.ARGS_LONG_INT;
               } catch (NoSuchMethodException var10) {
                  try {
                     var1 = f.getDeclaredConstructor(int.class, int.class);
                     var2 = navenlib.a.a.b.b.ARGS_INT_INT;
                  } catch (NoSuchMethodException var9) {
                     Class var8 = Class.forName("java.nio.MemoryBlock");
                     var3 = var8.getDeclaredMethod("wrapFromJni", int.class, long.class);
                     var3.setAccessible(true);
                     var1 = f.getDeclaredConstructor(var8, int.class, int.class);
                     var2 = navenlib.a.a.b.b.ARGS_MB_INT_INT;
                  }
               }
            }
         }

         e = (Constructor<?>)var1;
         g = (b)var2;
         h = var3;
         if (e == null) {
            throw new RuntimeException("Constructor of DirectByteBuffer is not found");
         } else {
            try {
               e.setAccessible(true);
            } catch (RuntimeException var13) {
               if (!"java.lang.reflect.InaccessibleObjectException".equals(var13.getClass().getName())) {
                  throw var13;
               }

               e = null;
            }

            b(var0);
         }
      } catch (Exception var14) {
         throw new RuntimeException(var14);
      }
   }
}



