package a;

import java.awt.Color;

public final class ColorThemeRegistry {
   public static final ColorTheme b = new ColorTheme("White", true, false, 16777215);
   public static final ColorTheme c = new ColorTheme("Rainbow", false, true, 16733525, 16777045, 5635925, 5636095, 5592575, 16733695);
   public static final ColorTheme[] d = new ColorTheme[]{
      b,
      c,
      new ColorTheme("Water", 846023, 828392),
      new ColorTheme("Snow", 16252159, 14610431, 12638453, 10402794, 7907560),
      new ColorTheme("Aubergine", new Color(170, 7, 107), new Color(97, 4, 95)),
      new ColorTheme("Aqua", new Color(185, 250, 255), new Color(79, 199, 200)),
      new ColorTheme("Banana", new Color(253, 236, 177), Color.WHITE),
      new ColorTheme("Blend", new Color(71, 148, 253), new Color(71, 253, 160)),
      new ColorTheme("Blossom", new Color(226, 208, 249), new Color(49, 119, 115)),
      new ColorTheme("Bubblegum", new Color(243, 145, 216), new Color(152, 165, 243)),
      new ColorTheme("Candy Cane", Color.WHITE, Color.RED),
      new ColorTheme("Cherry", new Color(187, 55, 125), new Color(251, 211, 233)),
      new ColorTheme("Christmas", new Color(255, 64, 64), Color.WHITE, new Color(64, 255, 64)),
      new ColorTheme("Coral", new Color(244, 168, 150), new Color(52, 133, 151)),
      new ColorTheme("Digital Horizon", new Color(95, 195, 228), new Color(229, 93, 135)),
      new ColorTheme("Express", new Color(173, 83, 137), new Color(60, 16, 83)),
      new ColorTheme("Lime Water", new Color(18, 255, 247), new Color(179, 255, 171)),
      new ColorTheme("Lush", new Color(168, 224, 99), new Color(86, 171, 47)),
      new ColorTheme("Halogen", new Color(255, 65, 108), new Color(255, 75, 43)),
      new ColorTheme("Hyper", new Color(236, 110, 173), new Color(52, 148, 230)),
      new ColorTheme("Magic", new Color(74, 0, 224), new Color(142, 45, 226)),
      new ColorTheme("May", new Color(253, 219, 245), new Color(238, 79, 238)),
      new ColorTheme("Orange Juice", new Color(252, 74, 26), new Color(247, 183, 51)),
      new ColorTheme("Pastel", new Color(243, 155, 178), new Color(207, 196, 243)),
      new ColorTheme("Pumpkin", new Color(241, 166, 98), new Color(255, 216, 169), new Color(227, 139, 42)),
      new ColorTheme("Satin", new Color(215, 60, 67), new Color(140, 23, 39)),
      new ColorTheme("Snowy Sky", new Color(1, 171, 179), new Color(234, 234, 234), new Color(18, 232, 232)),
      new ColorTheme("Steel Fade", new Color(66, 134, 244), new Color(55, 59, 68)),
      new ColorTheme("Sundae", new Color(206, 74, 126), new Color(122, 44, 77)),
      new ColorTheme("Sunkist", new Color(242, 201, 76), new Color(242, 153, 74)),
      new ColorTheme("Winter", Color.WHITE, Color.WHITE),
      new ColorTheme("Wood", new Color(79, 109, 81), new Color(170, 139, 87), new Color(240, 235, 206)),
      new ColorTheme("Cotton Candy", new Color(255, 159, 243), new Color(84, 160, 255)),
      new ColorTheme("Cyber Lime", new Color(0, 255, 163), new Color(0, 92, 151)),
      new ColorTheme("Lavender", new Color(195, 176, 255), new Color(255, 214, 255)),
      new ColorTheme("Rose Gold", new Color(183, 110, 121), new Color(255, 221, 195)),
      new ColorTheme("Volcano", new Color(255, 81, 47), new Color(221, 36, 118))
   };
   public static int e = b("Water");
   public static float f = 1.0F;
   public static float g = 10.0F;

   private ColorThemeRegistry() {
   }

   private static int b(String paramString) {
      for (int index = 0; index < d.length; index++) {
         if (d[index].b().equalsIgnoreCase(paramString)) {
            return index;
         }
      }

      return 0;
   }

   public static String[] b() {
      String[] localStringArray = new String[d.length];

      for (int index = 0; index < d.length; index++) {
         localStringArray[index] = d[index].b();
      }

      return localStringArray;
   }

   public static ColorTheme c() {
      int localInt = e;
      if (localInt < 0 || localInt >= d.length) {
         localInt = 0;
      }

      return d[localInt];
   }

   public static int b(float paramFloat) {
      int localInt = (int)(-paramFloat * g);
      return c().b(localInt, f);
   }

   public static int d() {
      return c().c();
   }
}
