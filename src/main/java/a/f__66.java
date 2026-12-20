package a;

import java.awt.Color;

public enum f__66 {
   SUCCESS(new Color(23, 150, 38, 255).getRGB()),
   INFO(new Color(23, 22, 38, 255).getRGB()),
   WARNING(new Color(138, 90, 92, 255).getRGB()),
   ERROR(new Color(148, 42, 43, 255).getRGB());

   private final int b;

   private f__66(int var3) {
      this.b = var3;
   }

   public int a() {
      return this.b;
   }
}
