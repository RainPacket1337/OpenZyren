package navenlib.a.a;

import navenlib.a.a.a.c;

public final class n {
   private n() {
   }

   public static void b(boolean var0) {
      if (!var0) {
         throw new IllegalArgumentException();
      }
   }

   public static void b(boolean var0, Object var1) {
      if (!var0) {
         throw new IllegalArgumentException(String.valueOf(var1));
      }
   }

   public static void b(boolean var0, String var1, Object... var2) {
      if (!var0) {
         throw new IllegalArgumentException(formatMessage(var1, var2));
      }
   }

   public static void c(boolean var0) {
      if (!var0) {
         throw new IllegalStateException();
      }
   }

   public static void c(boolean var0, Object var1) {
      if (!var0) {
         throw new IllegalStateException(String.valueOf(var1));
      }
   }

   public static void c(boolean var0, String var1, Object... var2) {
      if (!var0) {
         throw new IllegalStateException(formatMessage(var1, var2));
      }
   }

   public static <T> T b(T var0) {
      if (var0 == null) {
         throw new NullPointerException();
      } else {
         return (T)var0;
      }
   }

   public static <T> T b(T var0, Object var1) {
      if (var0 == null) {
         throw new NullPointerException(String.valueOf(var1));
      } else {
         return (T)var0;
      }
   }

   public static <T> T b(T var0, String var1, Object... var2) {
      if (var0 == null) {
         throw new NullPointerException(formatMessage(var1, var2));
      } else {
         return (T)var0;
      }
   }

   public static int b(int var0, int var1) {
      return b(var0, var1, "index");
   }

   public static int b(int var0, int var1, String var2) {
      if (var0 >= 0 && var0 < var1) {
         return var0;
      } else {
         throw new IndexOutOfBoundsException(c(var0, var1, var2));
      }
   }

   private static String c(int var0, int var1, String var2) {
      if (var0 < 0) {
         return formatMessage("%s (%s) must not be negative", var2, var0);
      } else if (var1 < 0) {
         throw new IllegalArgumentException("negative size: " + var1);
      } else {
         return formatMessage("%s (%s) must be less than size (%s)", var2, var0, var1);
      }
   }

   public static int c(int var0, int var1) {
      return d(var0, var1, "index");
   }

   public static int d(int var0, int var1, String var2) {
      if (var0 >= 0 && var0 <= var1) {
         return var0;
      } else {
         throw new IndexOutOfBoundsException(e(var0, var1, var2));
      }
   }

   private static String e(int var0, int var1, String var2) {
      if (var0 < 0) {
         return formatMessage("%s (%s) must not be negative", var2, var0);
      } else if (var1 < 0) {
         throw new IllegalArgumentException("negative size: " + var1);
      } else {
         return formatMessage("%s (%s) must not be greater than size (%s)", var2, var0, var1);
      }
   }

   public static void b(int var0, int var1, int var2) {
      if (var0 < 0 || var1 < var0 || var1 > var2) {
         throw new IndexOutOfBoundsException(c(var0, var1, var2));
      }
   }

   private static String c(int var0, int var1, int var2) {
      if (var0 >= 0 && var0 <= var2) {
         return var1 >= 0 && var1 <= var2 ? formatMessage("end index (%s) must not be less than start index (%s)", var1, var0) : e(var1, var2, "end index");
      } else {
         return e(var0, var2, "start index");
      }
   }

   @c
   static String formatMessage(String var0, Object... var1) {
      var0 = String.valueOf(var0);
      StringBuilder var2 = new StringBuilder(var0.length() + 16 * var1.length);
      int var3 = 0;
      int var4 = 0;

      while (var4 < var1.length) {
         int var5 = var0.indexOf("%s", var3);
         if (var5 == -1) {
            break;
         }

         var2.append(var0.substring(var3, var5));
         var2.append(var1[var4++]);
         var3 = var5 + 2;
      }

      var2.append(var0.substring(var3));
      if (var4 < var1.length) {
         var2.append(" [");
         var2.append(var1[var4++]);

         while (var4 < var1.length) {
            var2.append(", ");
            var2.append(var1[var4++]);
         }

         var2.append(']');
      }

      return var2.toString();
   }
}



