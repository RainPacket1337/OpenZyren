package a;

import java.util.HashMap;
import java.util.Map;

public final class KeyNames {
   private static final Map<Integer, String> b = new HashMap<>();

   private KeyNames() {
   }

   public static String a(int paramInt) {
      if (paramInt == 0) {
         return "None";
      } else {
         String localString = b.get(paramInt);
         if (localString != null) {
            return localString;
         } else {
            return paramInt < 0 ? "M" + -paramInt : "Unknown";
         }
      }
   }

   static {
      b.put(-1, "None");
      b.put(32, "Space");
      b.put(39, "'");
      b.put(44, ",");
      b.put(45, "-");
      b.put(46, ".");
      b.put(47, "/");

      for (int index = 0; index <= 9; index++) {
         b.put(48 + index, String.valueOf(index));
      }

      b.put(59, ";");
      b.put(61, "=");

      for (int index2 = 0; index2 < 26; index2++) {
         b.put(65 + index2, String.valueOf((char)(65 + index2)));
      }

      b.put(91, "[");
      b.put(92, "\\");
      b.put(93, "]");
      b.put(96, "`");
      b.put(161, "W1");
      b.put(162, "W2");
      b.put(256, "Esc");
      b.put(257, "Enter");
      b.put(258, "Tab");
      b.put(259, "Bksp");
      b.put(260, "Ins");
      b.put(261, "Del");
      b.put(262, "Right");
      b.put(263, "Left");
      b.put(264, "Down");
      b.put(265, "Up");
      b.put(266, "PgUp");
      b.put(267, "PgDn");
      b.put(268, "Home");
      b.put(269, "End");
      b.put(280, "Caps");
      b.put(281, "Scroll");
      b.put(282, "NumLk");
      b.put(283, "PrtSc");
      b.put(284, "Pause");

      for (int index3 = 1; index3 <= 12; index3++) {
         b.put(289 + index3, "F" + index3);
      }

      for (int index4 = 0; index4 <= 9; index4++) {
         b.put(320 + index4, "KP " + index4);
      }

      b.put(330, "KP .");
      b.put(331, "KP /");
      b.put(332, "KP *");
      b.put(333, "KP -");
      b.put(334, "KP +");
      b.put(335, "KP Enter");
      b.put(336, "KP =");
      b.put(340, "LShift");
      b.put(341, "LCtrl");
      b.put(342, "LAlt");
      b.put(343, "LSuper");
      b.put(344, "RShift");
      b.put(345, "RCtrl");
      b.put(346, "RAlt");
      b.put(347, "RSuper");
      b.put(348, "Menu");
   }
}
