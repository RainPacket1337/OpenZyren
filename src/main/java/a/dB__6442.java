package a;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.FormattedCharSink;

public final class dB__6442 {
   private static String a;
   private static String b;
   private static String c;
   private static String d;
   private static String e;
   private static String f;

   private dB__6442() {
   }

   public static void a(String var0, String var1, String var2) {
      if (var0 != null && !var0.isEmpty() && var1 != null && var2 != null && !var2.contains(var0)) {
         a = var0;
         b = var1;
         c = var2;
      } else {
         a = null;
         b = null;
         c = null;
      }
   }

   public static void b(String var0, String var1, String var2) {
      if (var0 != null && !var0.isEmpty() && var1 != null && var2 != null && !var2.contains(var0)) {
         d = var0;
         e = var1;
         f = var2;
      } else {
         d = null;
         e = null;
         f = null;
      }
   }

   public static String a() {
      return a;
   }

   public static String b() {
      return b;
   }

   public static String c() {
      return d;
   }

   public static String d() {
      return e;
   }

   public static boolean e() {
      return a == null && d == null;
   }

   public static boolean a(String var0) {
      if (var0 == null) {
         return false;
      } else {
         return d != null && var0.contains(d) ? true : a != null && var0.contains(a);
      }
   }

   public static String b(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0;
         if (d != null && var0.contains(d)) {
            var1 = var0.replace(d, f);
         }

         if (a != null && var1.contains(a)) {
            var1 = var1.replace(a, c);
         }

         return var1;
      } else {
         return var0;
      }
   }

   public static FormattedText a(FormattedText var0) {
      if (var0 != null && !e()) {
         String var1 = var0.getString();
         return !a(var1) ? var0 : FormattedText.of(b(var1));
      } else {
         return var0;
      }
   }

   public static FormattedCharSequence a(FormattedCharSequence var0) {
      if (var0 != null && !e()) {
         StringBuilder var1 = new StringBuilder();
         var0.accept((index, style, codepoint) -> dB__6442.a(var1, index, style, codepoint));
         if (!a(var1.toString())) {
            return var0;
         } else {
            ArrayList var2 = new ArrayList();
            ArrayList var3 = new ArrayList();
            StringBuilder var4 = new StringBuilder();
            Style[] var5 = new Style[]{null};
            var0.accept((index, style, codepoint) -> dB__6442.a(var5, var2, var3, var4, index, style, codepoint));
            if (var5[0] != null) {
               var2.add(var5[0]);
               var3.add(var4.toString());
            }

            return sink -> dB__6442.a(var3, var2, sink);
         }
      } else {
         return var0;
      }
   }

   private static boolean a(FormattedCharSink var0, int[] var1, Style var2, String var3) {
      int var4 = 0;

      while (var4 < var3.length()) {
         int var5 = -1;
         String var6 = null;
         String var7 = null;
         if (d != null) {
            int var8 = var3.indexOf(d, var4);
            if (var8 >= 0) {
               var5 = var8;
               var6 = d;
               var7 = e;
            }
         }

         if (a != null) {
            int var9 = var3.indexOf(a, var4);
            if (var9 >= 0 && (var5 < 0 || var9 < var5)) {
               var5 = var9;
               var6 = a;
               var7 = b;
            }
         }

         if (var5 < 0) {
            return b(var0, var1, var2, var3.substring(var4));
         }

         if (!b(var0, var1, var2, var3.substring(var4, var5))) {
            return false;
         }

         if (!b(var0, var1, var2.withColor(ChatFormatting.LIGHT_PURPLE), var7)) {
            return false;
         }

         var4 = var5 + var6.length();
      }

      return true;
   }

   private static boolean b(FormattedCharSink var0, int[] var1, Style var2, String var3) {
      int var4 = 0;

      while (var4 < var3.length()) {
         int var5 = var3.codePointAt(var4);
         if (!var0.accept(var1[0]++, var2, var5)) {
            return false;
         }

         var4 += Character.charCount(var5);
      }

      return true;
   }

   private static boolean a(List var0, List var1, FormattedCharSink var2) {
      int[] var3 = new int[]{0};

      for (int var4 = 0; var4 < var0.size(); var4++) {
         if (!a(var2, var3, (Style)var1.get(var4), (String)var0.get(var4))) {
            return false;
         }
      }

      return true;
   }

   private static boolean a(Style[] var0, List var1, List var2, StringBuilder var3, int var4, Style var5, int var6) {
      if (var0[0] != null && !var0[0].equals(var5)) {
         var1.add(var0[0]);
         var2.add(var3.toString());
         var3.setLength(0);
      }

      var0[0] = var5;
      var3.appendCodePoint(var6);
      return true;
   }

   private static boolean a(StringBuilder var0, int var1, Style var2, int var3) {
      var0.appendCodePoint(var3);
      return true;
   }
}

