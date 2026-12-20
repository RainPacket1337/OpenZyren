package a;

import java.awt.Color;
import net.minecraft.client.gui.GuiGraphics;

public class dW__6457 implements dV__6456 {
   private static dW__6457 b;
   private String c = "";
   private long d;
   private boolean e;

   public dW__6457() {
      b = this;
   }

   public static dW__6457 a() {
      return b;
   }

   public void b(String var1) {
      this.c = var1;
      this.e = false;
      this.d = System.currentTimeMillis();
   }

   public void c(String var1) {
      this.c = var1;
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
   public void b(GuiGraphics var1, float var2, float var3) {
      if (!this.c.isEmpty()) {
         Color var4 = this.e ? new Color(100, 255, 100, 255) : new Color(255, 100, 100, 255);
         bl__626c.c.a(var1, this.c, (double)(var2 + 10.0F), (double)(var3 + 10.0F), var4, true, 0.4);
      }
   }

   @Override
   public float d() {
      return this.c.isEmpty() ? 200.0F : bl__626c.c.a(this.c, 0.4) + 20.0F;
   }

   @Override
   public float e() {
      return this.c.isEmpty() ? 40.0F : (float)bl__626c.c.a(true, 0.4) + 20.0F;
   }
}
