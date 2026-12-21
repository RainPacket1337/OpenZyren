package a;

import java.awt.Color;
import net.minecraft.client.gui.GuiGraphics;

public class TextNotificationWidget implements HudWidget {
   private static TextNotificationWidget b;
   private String c = "";
   private long d;
   private boolean e;

   public TextNotificationWidget() {
      b = this;
   }

   public static TextNotificationWidget a() {
      return b;
   }

   public void b(String paramString) {
      this.c = paramString;
      this.e = false;
      this.d = System.currentTimeMillis();
   }

   public void c(String paramString) {
      this.c = paramString;
      this.e = true;
      this.d = System.currentTimeMillis();
   }

   @Override
   public int b() {
      return 150;
   }

   @Override
   public boolean c() {
      if (this.c.isEmpty()) {
         return false;
      } else if (System.currentTimeMillis() - this.d >= 1500L) {
         this.c = "";
         this.d = 0L;
         return false;
      } else {
         return true;
      }
   }

   @Override
   public void b(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2) {
      if (!this.c.isEmpty()) {
         Color localColor = this.e ? new Color(100, 255, 100, 255) : new Color(255, 100, 100, 255);
         FontRegistry.c.a(paramGuiGraphics, this.c, (double)(paramFloat + 10.0F), (double)(paramFloat2 + 10.0F), localColor, true, 0.4);
      }
   }

   @Override
   public float d() {
      return this.c.isEmpty() ? 200.0F : FontRegistry.c.a(this.c, 0.4) + 20.0F;
   }

   @Override
   public float e() {
      return this.c.isEmpty() ? 40.0F : (float)FontRegistry.c.a(true, 0.4) + 20.0F;
   }
}
