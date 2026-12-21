package navenlib.a.a.b;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.AccessController;

class DirectBufferAccess {
   static Method b;
   static Method c;
   static Method d;
   static Constructor<?> e;
   static Class<?> f;
   static BufferType g;
   static Method h;

   private DirectBufferAccess() {
   }

   private static void b(ByteBuffer paramByteBuffer) {
      Object localObject = AccessController.doPrivileged(new DirectBufferAccessAction(paramByteBuffer));
      if (localObject instanceof Throwable) {
         throw new RuntimeException((Throwable)localObject);
      } else {
         d = (Method)localObject;
      }
   }

   private static Object c(ByteBuffer paramByteBuffer) {
      try {
         Method localMethod = paramByteBuffer.getClass().getDeclaredMethod("cleaner");
         localMethod.setAccessible(true);
         localMethod.invoke(paramByteBuffer);
         return localMethod;
      } catch (NoSuchMethodException caughtNoSuchMethodException) {
         return caughtNoSuchMethodException;
      } catch (InvocationTargetException caughtInvocationTargetException) {
         return caughtInvocationTargetException;
      } catch (IllegalAccessException caughtIllegalAccessException) {
         return caughtIllegalAccessException;
      }
   }

   private static Object b(ByteBuffer paramByteBuffer, Method paramMethod) {
      try {
         Method localMethod = paramMethod.getReturnType().getDeclaredMethod("clean");
         Object localObject = paramMethod.invoke(paramByteBuffer);
         localMethod.setAccessible(true);
         localMethod.invoke(localObject);
         return localMethod;
      } catch (NoSuchMethodException caughtNoSuchMethodException) {
         return caughtNoSuchMethodException;
      } catch (InvocationTargetException caughtInvocationTargetException) {
         return caughtInvocationTargetException;
      } catch (IllegalAccessException caughtIllegalAccessException) {
         return caughtIllegalAccessException;
      }
   }

   static Object d(ByteBuffer paramByteBuffer) {
      try {
         Method localMethod = MessageBuffer.c.getClass().getDeclaredMethod("invokeCleaner", ByteBuffer.class);
         localMethod.invoke(MessageBuffer.c, paramByteBuffer);
         return localMethod;
      } catch (NoSuchMethodException caughtNoSuchMethodException) {
         return caughtNoSuchMethodException;
      } catch (InvocationTargetException caughtInvocationTargetException) {
         return caughtInvocationTargetException;
      } catch (IllegalAccessException caughtIllegalAccessException) {
         return caughtIllegalAccessException;
      }
   }

   static void b(Object paramObject) {
      try {
         if (MessageBuffer.d <= 8) {
            Object localObject = b.invoke(paramObject);
            c.invoke(localObject);
         } else {
            d.invoke(MessageBuffer.c, paramObject);
         }
      } catch (Throwable caughtThrowable) {
         throw new RuntimeException(caughtThrowable);
      }
   }

   static boolean c(Object paramObject) {
      return f.isInstance(paramObject);
   }

   static ByteBuffer b(long paramLong, int paramInt, int paramInt2, ByteBuffer paramByteBuffer) {
      if (e == null) {
         throw new IllegalStateException(
            "Can't create a new DirectByteBuffer. In JDK17+, two JVM options needs to be set: --add-opens=java.base/java.nio=ALL-UNNAMED and --add-opens=java.base/sun.nio.ch=ALL-UNNAMED"
         );
      } else {
         try {
            switch (g) {
               case ARGS_LONG_LONG:
                  return (ByteBuffer)e.newInstance(paramLong + (long)paramInt, (long)paramInt2);
               case ARGS_LONG_INT_REF:
                  return (ByteBuffer)e.newInstance(paramLong + (long)paramInt, paramInt2, paramByteBuffer);
               case ARGS_LONG_INT:
                  return (ByteBuffer)e.newInstance(paramLong + (long)paramInt, paramInt2);
               case ARGS_INT_INT:
                  return (ByteBuffer)e.newInstance((int)paramLong + paramInt, paramInt2);
               case ARGS_MB_INT_INT:
                  return (ByteBuffer)e.newInstance(h.invoke(null, paramLong + (long)paramInt, paramInt2), paramInt2, 0);
               default:
                  throw new IllegalStateException("Unexpected value");
            }
         } catch (Throwable caughtThrowable) {
            throw new RuntimeException(caughtThrowable);
         }
      }
   }

   static {
      try {
         ByteBuffer localByteBuffer = ByteBuffer.allocateDirect(1);
         f = localByteBuffer.getClass();
         Object localObject = null;
         Object localObject2 = null;
         Method localMethod = null;

         try {
            localObject = f.getDeclaredConstructor(long.class, long.class);
            localObject2 = navenlib.a.a.b.BufferType.ARGS_LONG_LONG;
         } catch (NoSuchMethodException caughtNoSuchMethodException) {
            try {
               localObject = f.getDeclaredConstructor(long.class, int.class, Object.class);
               localObject2 = navenlib.a.a.b.BufferType.ARGS_LONG_INT_REF;
            } catch (NoSuchMethodException caughtNoSuchMethodException2) {
               try {
                  localObject = f.getDeclaredConstructor(long.class, int.class);
                  localObject2 = navenlib.a.a.b.BufferType.ARGS_LONG_INT;
               } catch (NoSuchMethodException caughtNoSuchMethodException3) {
                  try {
                     localObject = f.getDeclaredConstructor(int.class, int.class);
                     localObject2 = navenlib.a.a.b.BufferType.ARGS_INT_INT;
                  } catch (NoSuchMethodException caughtNoSuchMethodException4) {
                     Class localClass = Class.forName("java.nio.MemoryBlock");
                     localMethod = localClass.getDeclaredMethod("wrapFromJni", int.class, long.class);
                     localMethod.setAccessible(true);
                     localObject = f.getDeclaredConstructor(localClass, int.class, int.class);
                     localObject2 = navenlib.a.a.b.BufferType.ARGS_MB_INT_INT;
                  }
               }
            }
         }

         e = (Constructor<?>)localObject;
         g = (BufferType)localObject2;
         h = localMethod;
         if (e == null) {
            throw new RuntimeException("Constructor of DirectByteBuffer is not found");
         } else {
            try {
               e.setAccessible(true);
            } catch (RuntimeException caughtRuntimeException) {
               if (!"java.lang.reflect.InaccessibleObjectException".equals(caughtRuntimeException.getClass().getName())) {
                  throw caughtRuntimeException;
               }

               e = null;
            }

            b(localByteBuffer);
         }
      } catch (Exception caughtException) {
         throw new RuntimeException(caughtException);
      }
   }
}



