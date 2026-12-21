package navenlib.a.a;

import navenlib.a.a.a.MessagePackMarkerC;

public final class Preconditions {
   private Preconditions() {
   }

   public static void b(boolean paramBoolean) {
      if (!paramBoolean) {
         throw new IllegalArgumentException();
      }
   }

   public static void b(boolean paramBoolean, Object paramObject) {
      if (!paramBoolean) {
         throw new IllegalArgumentException(String.valueOf(paramObject));
      }
   }

   public static void b(boolean paramBoolean, String paramString, Object... paramObjectArray) {
      if (!paramBoolean) {
         throw new IllegalArgumentException(formatMessage(paramString, paramObjectArray));
      }
   }

   public static void c(boolean paramBoolean) {
      if (!paramBoolean) {
         throw new IllegalStateException();
      }
   }

   public static void c(boolean paramBoolean, Object paramObject) {
      if (!paramBoolean) {
         throw new IllegalStateException(String.valueOf(paramObject));
      }
   }

   public static void c(boolean paramBoolean, String paramString, Object... paramObjectArray) {
      if (!paramBoolean) {
         throw new IllegalStateException(formatMessage(paramString, paramObjectArray));
      }
   }

   public static <T> T b(T paramValue) {
      if (paramValue == null) {
         throw new NullPointerException();
      } else {
         return (T)paramValue;
      }
   }

   public static <T> T b(T paramValue, Object paramObject) {
      if (paramValue == null) {
         throw new NullPointerException(String.valueOf(paramObject));
      } else {
         return (T)paramValue;
      }
   }

   public static <T> T b(T paramValue, String paramString, Object... paramObjectArray) {
      if (paramValue == null) {
         throw new NullPointerException(formatMessage(paramString, paramObjectArray));
      } else {
         return (T)paramValue;
      }
   }

   public static int b(int paramInt, int paramInt2) {
      return b(paramInt, paramInt2, "index");
   }

   public static int b(int paramInt, int paramInt2, String paramString) {
      if (paramInt >= 0 && paramInt < paramInt2) {
         return paramInt;
      } else {
         throw new IndexOutOfBoundsException(c(paramInt, paramInt2, paramString));
      }
   }

   private static String c(int paramInt, int paramInt2, String paramString) {
      if (paramInt < 0) {
         return formatMessage("%s (%s) must not be negative", paramString, paramInt);
      } else if (paramInt2 < 0) {
         throw new IllegalArgumentException("negative size: " + paramInt2);
      } else {
         return formatMessage("%s (%s) must be less than size (%s)", paramString, paramInt, paramInt2);
      }
   }

   public static int c(int paramInt, int paramInt2) {
      return d(paramInt, paramInt2, "index");
   }

   public static int d(int paramInt, int paramInt2, String paramString) {
      if (paramInt >= 0 && paramInt <= paramInt2) {
         return paramInt;
      } else {
         throw new IndexOutOfBoundsException(e(paramInt, paramInt2, paramString));
      }
   }

   private static String e(int paramInt, int paramInt2, String paramString) {
      if (paramInt < 0) {
         return formatMessage("%s (%s) must not be negative", paramString, paramInt);
      } else if (paramInt2 < 0) {
         throw new IllegalArgumentException("negative size: " + paramInt2);
      } else {
         return formatMessage("%s (%s) must not be greater than size (%s)", paramString, paramInt, paramInt2);
      }
   }

   public static void b(int paramInt, int paramInt2, int paramInt3) {
      if (paramInt < 0 || paramInt2 < paramInt || paramInt2 > paramInt3) {
         throw new IndexOutOfBoundsException(c(paramInt, paramInt2, paramInt3));
      }
   }

   private static String c(int paramInt, int paramInt2, int paramInt3) {
      if (paramInt >= 0 && paramInt <= paramInt3) {
         return paramInt2 >= 0 && paramInt2 <= paramInt3 ? formatMessage("end index (%s) must not be less than start index (%s)", paramInt2, paramInt) : e(paramInt2, paramInt3, "end index");
      } else {
         return e(paramInt, paramInt3, "start index");
      }
   }

   @MessagePackMarkerC
   static String formatMessage(String paramString, Object... paramObjectArray) {
      paramString = String.valueOf(paramString);
      StringBuilder localStringBuilder = new StringBuilder(paramString.length() + 16 * paramObjectArray.length);
      int localInt = 0;
      int localInt2 = 0;

      while (localInt2 < paramObjectArray.length) {
         int localInt3 = paramString.indexOf("%s", localInt);
         if (localInt3 == -1) {
            break;
         }

         localStringBuilder.append(paramString.substring(localInt, localInt3));
         localStringBuilder.append(paramObjectArray[localInt2++]);
         localInt = localInt3 + 2;
      }

      localStringBuilder.append(paramString.substring(localInt));
      if (localInt2 < paramObjectArray.length) {
         localStringBuilder.append(" [");
         localStringBuilder.append(paramObjectArray[localInt2++]);

         while (localInt2 < paramObjectArray.length) {
            localStringBuilder.append(", ");
            localStringBuilder.append(paramObjectArray[localInt2++]);
         }

         localStringBuilder.append(']');
      }

      return localStringBuilder.toString();
   }
}



