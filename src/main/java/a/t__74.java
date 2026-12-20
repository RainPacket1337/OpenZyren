package a;

import java.awt.Color;

public final class t__74 {
   private final String b;
   private final int[] c;
   private final boolean d;
   private final boolean e;

   t__74(String var1, boolean var2, boolean var3, int... var4) {
      this.b = var1;
      this.d = var2;
      this.e = var3;
      this.c = var4;
   }

   t__74(String var1, int... var2) {
      this(var1, false, false, var2);
   }

   t__74(String var1, Color... var2) {
      this.b = var1;
      this.d = false;
      this.e = false;
      this.c = new int[var2.length];

      for (int var3 = 0; var3 < var2.length; var3++) {
         this.c[var3] = var2[var3].getRGB() & 16777215;
      }
   }

   public String b() {
      return this.b;
   }

   public int c() {
      return this.c.length == 0 ? 16777215 : this.c[0];
   }

   int b(int var1, float var2) {
      if (this.d) {
         return 16777215;
      } else {
         float var3 = Math.max(0.25F, 21.0F - var2 * 1.9F);
         if (this.e) {
            long var7 = Math.max(250L, (long)(var3 * 1000.0F));
            float var8 = (float)Math.floorMod(System.currentTimeMillis() + (long)var1, var7) / (float)var7;
            return Color.HSBtoRGB(var8, 1.0F, 1.0F) & 16777215;
         } else {
            long var4 = Math.max(800L, (long)(var3 * 1000.0F));
            float var6 = (float)Math.floorMod(System.currentTimeMillis() + (long)var1 * 50L, var4) / (float)var4;
            return this.b(var6);
         }
      }
   }

   int b(float var1) {
      if (this.c.length == 0) {
         return 16777215;
      } else if (this.c.length == 1 || this.d) {
         return this.c[0];
      } else if (this.e) {
         return Color.HSBtoRGB(c(var1), 1.0F, 1.0F) & 16777215;
      } else {
         float var2 = c(var1) * (float)this.c.length;
         int var3 = (int)Math.floor((double)var2);
         float var4 = d(var2 - (float)var3);
         int var5 = this.c[var3 % this.c.length];
         int var6 = this.c[(var3 + 1) % this.c.length];
         return b(var5, var6, var4);
      }
   }

   private static float c(float var0) {
      float var1 = var0 % 1.0F;
      return var1 < 0.0F ? var1 + 1.0F : var1;
   }

   private static float d(float var0) {
      float var1 = Math.max(0.0F, Math.min(1.0F, var0));
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   private static int b(int var0, int var1, float var2) {
      float var3 = Math.max(0.0F, Math.min(1.0F, var2));
      int var4 = (int)((float)(var0 >> 16 & 0xFF) + (float)((var1 >> 16 & 0xFF) - (var0 >> 16 & 0xFF)) * var3);
      int var5 = (int)((float)(var0 >> 8 & 0xFF) + (float)((var1 >> 8 & 0xFF) - (var0 >> 8 & 0xFF)) * var3);
      int var6 = (int)((float)(var0 & 0xFF) + (float)((var1 & 0xFF) - (var0 & 0xFF)) * var3);
      return var4 << 16 | var5 << 8 | var6;
   }
}

