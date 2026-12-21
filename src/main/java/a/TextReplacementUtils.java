package a;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.FormattedCharSink;

public final class TextReplacementUtils {
   private static String a;
   private static String b;
   private static String c;
   private static String d;
   private static String e;
   private static String f;

   private TextReplacementUtils() {
   }

   public static void a(String paramString, String paramString2, String paramString3) {
      if (paramString != null && !paramString.isEmpty() && paramString2 != null && paramString3 != null && !paramString3.contains(paramString)) {
         a = paramString;
         b = paramString2;
         c = paramString3;
      } else {
         a = null;
         b = null;
         c = null;
      }
   }

   public static void b(String paramString, String paramString2, String paramString3) {
      if (paramString != null && !paramString.isEmpty() && paramString2 != null && paramString3 != null && !paramString3.contains(paramString)) {
         d = paramString;
         e = paramString2;
         f = paramString3;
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

   public static boolean a(String paramString) {
      if (paramString == null) {
         return false;
      } else {
         return d != null && paramString.contains(d) ? true : a != null && paramString.contains(a);
      }
   }

   public static String b(String paramString) {
      if (paramString != null && !paramString.isEmpty()) {
         String localString = paramString;
         if (d != null && paramString.contains(d)) {
            localString = paramString.replace(d, f);
         }

         if (a != null && localString.contains(a)) {
            localString = localString.replace(a, c);
         }

         return localString;
      } else {
         return paramString;
      }
   }

   public static FormattedText a(FormattedText paramFormattedText) {
      if (paramFormattedText != null && !e()) {
         String localString = paramFormattedText.getString();
         return !a(localString) ? paramFormattedText : FormattedText.of(b(localString));
      } else {
         return paramFormattedText;
      }
   }

   public static FormattedCharSequence a(FormattedCharSequence paramFormattedCharSequence) {
      if (paramFormattedCharSequence != null && !e()) {
         StringBuilder localStringBuilder = new StringBuilder();
         paramFormattedCharSequence.accept((index, style, codepoint) -> TextReplacementUtils.a(localStringBuilder, index, style, codepoint));
         if (!a(localStringBuilder.toString())) {
            return paramFormattedCharSequence;
         } else {
            ArrayList localArrayList = new ArrayList();
            ArrayList localArrayList2 = new ArrayList();
            StringBuilder localStringBuilder2 = new StringBuilder();
            Style[] localStyleArray = new Style[]{null};
            paramFormattedCharSequence.accept((index, style, codepoint) -> TextReplacementUtils.a(localStyleArray, localArrayList, localArrayList2, localStringBuilder2, index, style, codepoint));
            if (localStyleArray[0] != null) {
               localArrayList.add(localStyleArray[0]);
               localArrayList2.add(localStringBuilder2.toString());
            }

            return sink -> TextReplacementUtils.a(localArrayList2, localArrayList, sink);
         }
      } else {
         return paramFormattedCharSequence;
      }
   }

   private static boolean a(FormattedCharSink paramFormattedCharSink, int[] paramIntArray, Style paramStyle, String paramString) {
      int localInt = 0;

      while (localInt < paramString.length()) {
         int localInt2 = -1;
         String localString = null;
         String localString2 = null;
         if (d != null) {
            int localInt3 = paramString.indexOf(d, localInt);
            if (localInt3 >= 0) {
               localInt2 = localInt3;
               localString = d;
               localString2 = e;
            }
         }

         if (a != null) {
            int localInt4 = paramString.indexOf(a, localInt);
            if (localInt4 >= 0 && (localInt2 < 0 || localInt4 < localInt2)) {
               localInt2 = localInt4;
               localString = a;
               localString2 = b;
            }
         }

         if (localInt2 < 0) {
            return b(paramFormattedCharSink, paramIntArray, paramStyle, paramString.substring(localInt));
         }

         if (!b(paramFormattedCharSink, paramIntArray, paramStyle, paramString.substring(localInt, localInt2))) {
            return false;
         }

         if (!b(paramFormattedCharSink, paramIntArray, paramStyle.withColor(ChatFormatting.LIGHT_PURPLE), localString2)) {
            return false;
         }

         localInt = localInt2 + localString.length();
      }

      return true;
   }

   private static boolean b(FormattedCharSink paramFormattedCharSink, int[] paramIntArray, Style paramStyle, String paramString) {
      int localInt = 0;

      while (localInt < paramString.length()) {
         int localInt2 = paramString.codePointAt(localInt);
         if (!paramFormattedCharSink.accept(paramIntArray[0]++, paramStyle, localInt2)) {
            return false;
         }

         localInt += Character.charCount(localInt2);
      }

      return true;
   }

   private static boolean a(List paramList, List paramList2, FormattedCharSink paramFormattedCharSink) {
      int[] localIntArray = new int[]{0};

      for (int index = 0; index < paramList.size(); index++) {
         if (!a(paramFormattedCharSink, localIntArray, (Style)paramList2.get(index), (String)paramList.get(index))) {
            return false;
         }
      }

      return true;
   }

   private static boolean a(Style[] paramStyleArray, List paramList, List paramList2, StringBuilder paramStringBuilder, int paramInt, Style paramStyle, int paramInt2) {
      if (paramStyleArray[0] != null && !paramStyleArray[0].equals(paramStyle)) {
         paramList.add(paramStyleArray[0]);
         paramList2.add(paramStringBuilder.toString());
         paramStringBuilder.setLength(0);
      }

      paramStyleArray[0] = paramStyle;
      paramStringBuilder.appendCodePoint(paramInt2);
      return true;
   }

   private static boolean a(StringBuilder paramStringBuilder, int paramInt, Style paramStyle, int paramInt2) {
      paramStringBuilder.appendCodePoint(paramInt2);
      return true;
   }
}

