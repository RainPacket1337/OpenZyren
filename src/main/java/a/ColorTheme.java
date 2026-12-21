package a;

import java.awt.Color;

public final class ColorTheme {
   private final String b;
   private final int[] c;
   private final boolean d;
   private final boolean e;

   ColorTheme(String paramString, boolean paramBoolean, boolean paramBoolean2, int... paramIntArray) {
      this.b = paramString;
      this.d = paramBoolean;
      this.e = paramBoolean2;
      this.c = paramIntArray;
   }

   ColorTheme(String paramString, int... paramIntArray) {
      this(paramString, false, false, paramIntArray);
   }

   ColorTheme(String paramString, Color... paramColorArray) {
      this.b = paramString;
      this.d = false;
      this.e = false;
      this.c = new int[paramColorArray.length];

      for (int index = 0; index < paramColorArray.length; index++) {
         this.c[index] = paramColorArray[index].getRGB() & 16777215;
      }
   }

   public String b() {
      return this.b;
   }

   public int c() {
      return this.c.length == 0 ? 16777215 : this.c[0];
   }

   int b(int paramInt, float paramFloat) {
      if (this.d) {
         return 16777215;
      } else {
         float localFloat = Math.max(0.25F, 21.0F - paramFloat * 1.9F);
         if (this.e) {
            long localLong = Math.max(250L, (long)(localFloat * 1000.0F));
            float localFloat2 = (float)Math.floorMod(System.currentTimeMillis() + (long)paramInt, localLong) / (float)localLong;
            return Color.HSBtoRGB(localFloat2, 1.0F, 1.0F) & 16777215;
         } else {
            long localLong2 = Math.max(800L, (long)(localFloat * 1000.0F));
            float localFloat3 = (float)Math.floorMod(System.currentTimeMillis() + (long)paramInt * 50L, localLong2) / (float)localLong2;
            return this.b(localFloat3);
         }
      }
   }

   int b(float paramFloat) {
      if (this.c.length == 0) {
         return 16777215;
      } else if (this.c.length == 1 || this.d) {
         return this.c[0];
      } else if (this.e) {
         return Color.HSBtoRGB(c(paramFloat), 1.0F, 1.0F) & 16777215;
      } else {
         float localFloat = c(paramFloat) * (float)this.c.length;
         int localInt = (int)Math.floor((double)localFloat);
         float localFloat2 = d(localFloat - (float)localInt);
         int localInt2 = this.c[localInt % this.c.length];
         int localInt3 = this.c[(localInt + 1) % this.c.length];
         return b(localInt2, localInt3, localFloat2);
      }
   }

   private static float c(float paramFloat) {
      float localFloat = paramFloat % 1.0F;
      return localFloat < 0.0F ? localFloat + 1.0F : localFloat;
   }

   private static float d(float paramFloat) {
      float localFloat = Math.max(0.0F, Math.min(1.0F, paramFloat));
      return localFloat * localFloat * (3.0F - 2.0F * localFloat);
   }

   private static int b(int paramInt, int paramInt2, float paramFloat) {
      float localFloat = Math.max(0.0F, Math.min(1.0F, paramFloat));
      int localInt = (int)((float)(paramInt >> 16 & 0xFF) + (float)((paramInt2 >> 16 & 0xFF) - (paramInt >> 16 & 0xFF)) * localFloat);
      int localInt2 = (int)((float)(paramInt >> 8 & 0xFF) + (float)((paramInt2 >> 8 & 0xFF) - (paramInt >> 8 & 0xFF)) * localFloat);
      int localInt3 = (int)((float)(paramInt & 0xFF) + (float)((paramInt2 & 0xFF) - (paramInt & 0xFF)) * localFloat);
      return localInt << 16 | localInt2 << 8 | localInt3;
   }
}

