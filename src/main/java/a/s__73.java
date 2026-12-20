package a;

import java.awt.Color;

public final class s__73 {
   public static final t__74 b = new t__74("White", true, false, 16777215);
   public static final t__74 c = new t__74("Rainbow", false, true, 16733525, 16777045, 5635925, 5636095, 5592575, 16733695);
   public static final t__74[] d = new t__74[]{
      b,
      c,
      new t__74("Water", 846023, 828392),
      new t__74("Snow", 16252159, 14610431, 12638453, 10402794, 7907560),
      new t__74("Aubergine", new Color(170, 7, 107), new Color(97, 4, 95)),
      new t__74("Aqua", new Color(185, 250, 255), new Color(79, 199, 200)),
      new t__74("Banana", new Color(253, 236, 177), Color.WHITE),
      new t__74("Blend", new Color(71, 148, 253), new Color(71, 253, 160)),
      new t__74("Blossom", new Color(226, 208, 249), new Color(49, 119, 115)),
      new t__74("Bubblegum", new Color(243, 145, 216), new Color(152, 165, 243)),
      new t__74("Candy Cane", Color.WHITE, Color.RED),
      new t__74("Cherry", new Color(187, 55, 125), new Color(251, 211, 233)),
      new t__74("Christmas", new Color(255, 64, 64), Color.WHITE, new Color(64, 255, 64)),
      new t__74("Coral", new Color(244, 168, 150), new Color(52, 133, 151)),
      new t__74("Digital Horizon", new Color(95, 195, 228), new Color(229, 93, 135)),
      new t__74("Express", new Color(173, 83, 137), new Color(60, 16, 83)),
      new t__74("Lime Water", new Color(18, 255, 247), new Color(179, 255, 171)),
      new t__74("Lush", new Color(168, 224, 99), new Color(86, 171, 47)),
      new t__74("Halogen", new Color(255, 65, 108), new Color(255, 75, 43)),
      new t__74("Hyper", new Color(236, 110, 173), new Color(52, 148, 230)),
      new t__74("Magic", new Color(74, 0, 224), new Color(142, 45, 226)),
      new t__74("May", new Color(253, 219, 245), new Color(238, 79, 238)),
      new t__74("Orange Juice", new Color(252, 74, 26), new Color(247, 183, 51)),
      new t__74("Pastel", new Color(243, 155, 178), new Color(207, 196, 243)),
      new t__74("Pumpkin", new Color(241, 166, 98), new Color(255, 216, 169), new Color(227, 139, 42)),
      new t__74("Satin", new Color(215, 60, 67), new Color(140, 23, 39)),
      new t__74("Snowy Sky", new Color(1, 171, 179), new Color(234, 234, 234), new Color(18, 232, 232)),
      new t__74("Steel Fade", new Color(66, 134, 244), new Color(55, 59, 68)),
      new t__74("Sundae", new Color(206, 74, 126), new Color(122, 44, 77)),
      new t__74("Sunkist", new Color(242, 201, 76), new Color(242, 153, 74)),
      new t__74("Winter", Color.WHITE, Color.WHITE),
      new t__74("Wood", new Color(79, 109, 81), new Color(170, 139, 87), new Color(240, 235, 206)),
      new t__74("Cotton Candy", new Color(255, 159, 243), new Color(84, 160, 255)),
      new t__74("Cyber Lime", new Color(0, 255, 163), new Color(0, 92, 151)),
      new t__74("Lavender", new Color(195, 176, 255), new Color(255, 214, 255)),
      new t__74("Rose Gold", new Color(183, 110, 121), new Color(255, 221, 195)),
      new t__74("Volcano", new Color(255, 81, 47), new Color(221, 36, 118))
   };
   public static int e = b("Water");
   public static float f = 1.0F;
   public static float g = 10.0F;

   private s__73() {
   }

   private static int b(String var0) {
      for (int var1 = 0; var1 < d.length; var1++) {
         if (d[var1].b().equalsIgnoreCase(var0)) {
            return var1;
         }
      }

      return 0;
   }

   public static String[] b() {
      String[] var0 = new String[d.length];

      for (int var1 = 0; var1 < d.length; var1++) {
         var0[var1] = d[var1].b();
      }

      return var0;
   }

   public static t__74 c() {
      int var0 = e;
      if (var0 < 0 || var0 >= d.length) {
         var0 = 0;
      }

      return d[var0];
   }

   public static int b(float var0) {
      int var1 = (int)(-var0 * g);
      return c().b(var1, f);
   }

   public static int d() {
      return c().c();
   }
}
