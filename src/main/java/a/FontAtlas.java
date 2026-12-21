package a;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.NativeImage.Format;
import java.awt.Color;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import org.lwjgl.BufferUtils;
import org.lwjgl.stb.STBTTFontinfo;
import org.lwjgl.stb.STBTTPackContext;
import org.lwjgl.stb.STBTTPackedchar;
import org.lwjgl.stb.STBTruetype;
import org.lwjgl.stb.STBTTPackedchar.Buffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import tech.mixin.accessors.NativeImageAccessor;

public class FontAtlas {
   private final int a;
   private final float b;
   private final float c;
   private final FontGlyph[] d;
   private final int e;
   private final int f;
   private final HashMap<String, Double> g = new HashMap<>();
   private ResourceLocation h;

   public FontAtlas(ByteBuffer paramByteBuffer, int paramInt, int paramInt2, int paramInt3, int paramInt4) {
      this(paramByteBuffer, paramInt, paramInt2, paramInt3, paramInt4, null);
   }

   public FontAtlas(ByteBuffer paramByteBuffer, int paramInt, int paramInt2, int paramInt3, int paramInt4, String paramString) {
      this.a = paramInt;
      this.e = paramInt2;
      this.f = paramInt4;
      STBTTFontinfo localSTBTTFontinfo = STBTTFontinfo.create();
      STBTruetype.stbtt_InitFont(localSTBTTFontinfo, paramByteBuffer);
      this.d = new FontGlyph[paramInt3 + 1 - paramInt2];
      Buffer localBuffer = STBTTPackedchar.create(this.d.length);
      ByteBuffer localByteBuffer = BufferUtils.createByteBuffer(paramInt4 * paramInt4);
      STBTTPackContext localSTBTTPackContext = STBTTPackContext.create();
      STBTruetype.stbtt_PackBegin(localSTBTTPackContext, localByteBuffer, paramInt4, paramInt4, 0, 1);
      STBTruetype.stbtt_PackSetOversampling(localSTBTTPackContext, 2, 2);
      STBTruetype.stbtt_PackFontRange(localSTBTTPackContext, paramByteBuffer, 0, (float)paramInt, this.e, localBuffer);
      STBTruetype.stbtt_PackEnd(localSTBTTPackContext);
      this.b = STBTruetype.stbtt_ScaleForPixelHeight(localSTBTTFontinfo, (float)paramInt);
      MemoryStack localMemoryStack = MemoryStack.stackPush();

      try {
         IntBuffer localIntBuffer = localMemoryStack.mallocInt(1);
         STBTruetype.stbtt_GetFontVMetrics(localSTBTTFontinfo, localIntBuffer, null, null);
         this.c = (float)localIntBuffer.get(0);
      } catch (Throwable caughtThrowable) {
         if (localMemoryStack != null) {
            try {
               localMemoryStack.close();
            } catch (Throwable caughtThrowable2) {
               caughtThrowable.addSuppressed(caughtThrowable2);
            }
         }

         throw caughtThrowable;
      }

      if (localMemoryStack != null) {
         localMemoryStack.close();
      }

      for (int index = 0; index < this.d.length; index++) {
         STBTTPackedchar localSTBTTPackedchar = (STBTTPackedchar)localBuffer.get(index);
         float localFloat = 1.0F / (float)paramInt4;
         float localFloat2 = 1.0F / (float)paramInt4;
         this.d[index] = new FontGlyph(
            localSTBTTPackedchar.xoff(),
            localSTBTTPackedchar.yoff(),
            localSTBTTPackedchar.xoff2(),
            localSTBTTPackedchar.yoff2(),
            (float)localSTBTTPackedchar.x0() * localFloat,
            (float)localSTBTTPackedchar.y0() * localFloat2,
            (float)localSTBTTPackedchar.x1() * localFloat,
            (float)localSTBTTPackedchar.y1() * localFloat2,
            localSTBTTPackedchar.xadvance()
         );
      }

      if (paramString != null) {
         this.h = this.a(paramString, localByteBuffer, paramInt4);
      }
   }

   private ResourceLocation a(String paramString, ByteBuffer paramByteBuffer, int paramInt) {
      NativeImage localNativeImage = null;

      try {
         Minecraft localMinecraft = Minecraft.getInstance();
         if (localMinecraft != null && localMinecraft.getTextureManager() != null) {
            localNativeImage = new NativeImage(Format.RGBA, paramInt, paramInt, false);
            long localLong = ((NativeImageAccessor)(Object)localNativeImage).getPixels();
            ByteBuffer localByteBuffer = paramByteBuffer.duplicate();
            localByteBuffer.clear();

            for (int index = 0; index < paramInt * paramInt; index++) {
               int localInt = localByteBuffer.get(index) & 255;
               MemoryUtil.memPutInt(localLong + (long)index * 4L, localInt << 24 | 16777215);
            }

            ResourceLocation localResourceLocation = ResourceLocation.fromNamespaceAndPath("naven", "font/" + paramString);
            DynamicTexture localDynamicTexture = new DynamicTexture(() -> FontAtlas.b(paramString), localNativeImage);
            localNativeImage = null;
            localDynamicTexture.setFilter(true, false);
            localMinecraft.getTextureManager().register(localResourceLocation, localDynamicTexture);
            return localResourceLocation;
         } else {
            System.err.println("[Naven] Cannot register font atlas texture - texture manager unavailable: " + paramString);
            return null;
         }
      } catch (Throwable caughtThrowable) {
         if (localNativeImage != null) {
            localNativeImage.close();
         }

         System.err.println("[Naven] Failed to register font atlas texture " + paramString + ": " + caughtThrowable);
         caughtThrowable.printStackTrace(System.err);
         return null;
      }
   }

   public ResourceLocation a() {
      return this.h;
   }

   public int b() {
      return this.f;
   }

   private int a(int paramInt) {
      return paramInt >= 0 && paramInt < this.d.length ? paramInt : 0;
   }

   public double a(String paramString) {
      if (this.g.containsKey(paramString)) {
         return this.g.get(paramString);
      } else {
         double localDouble = 0.0;

         for (int index = 0; index < paramString.length(); index++) {
            int localInt = paramString.charAt(index) - this.e;
            if (localInt == 167 && index + 1 < paramString.length()) {
               char localChar = paramString.charAt(index + 1);
               if ((localChar == 'x' || localChar == 'X') && a(paramString, index)) {
                  index += 13;
               } else {
                  index++;
               }
            } else {
               localInt = this.a(localInt);
               FontGlyph localFontGlyph = this.d[localInt];
               localDouble += (double)localFontGlyph.i;
            }
         }

         this.g.put(paramString, localDouble);
         return localDouble;
      }
   }

   public double c() {
      return (double)this.a;
   }

   public double a(RectangleConsumer paramRectangleConsumer, String paramString, double paramDouble, double paramDouble2, Color paramColor, double paramDouble3, boolean paramBoolean, float paramFloat) {
      Color localColor = paramColor;
      paramDouble2 += (double)(this.c * this.b) * paramDouble3;

      for (int index = 0; index < paramString.length(); index++) {
         int localInt = paramString.charAt(index) - this.e;
         if (localInt == 167 && index + 1 < paramString.length()) {
            char localChar = paramString.charAt(index + 1);
            if ((localChar == 'x' || localChar == 'X') && a(paramString, index)) {
               if (!paramBoolean) {
                  int localInt2 = b(paramString, index);
                  if (localInt2 != -1) {
                     localColor = new Color(localInt2);
                  }
               }

               index += 13;
            } else {
               ChatFormatting localChatFormatting = ChatFormatting.getByCode(localChar);
               if (localChatFormatting != null && !paramBoolean) {
                  if (localChatFormatting == ChatFormatting.RESET) {
                     localColor = paramColor;
                  } else if (localChatFormatting.isColor()) {
                     localColor = new Color(localChatFormatting.getColor());
                  }
               }

               index++;
            }
         } else {
            localInt = this.a(localInt);
            FontGlyph localFontGlyph = this.d[localInt];
            int localInt3 = a(localColor, paramFloat);
            paramRectangleConsumer.a(paramDouble + (double)localFontGlyph.a * paramDouble3, paramDouble2 + (double)localFontGlyph.b * paramDouble3, (double)localFontGlyph.e, (double)localFontGlyph.f, localInt3);
            paramRectangleConsumer.a(paramDouble + (double)localFontGlyph.a * paramDouble3, paramDouble2 + (double)localFontGlyph.d * paramDouble3, (double)localFontGlyph.e, (double)localFontGlyph.h, localInt3);
            paramRectangleConsumer.a(paramDouble + (double)localFontGlyph.c * paramDouble3, paramDouble2 + (double)localFontGlyph.d * paramDouble3, (double)localFontGlyph.g, (double)localFontGlyph.h, localInt3);
            paramRectangleConsumer.a(paramDouble + (double)localFontGlyph.c * paramDouble3, paramDouble2 + (double)localFontGlyph.b * paramDouble3, (double)localFontGlyph.g, (double)localFontGlyph.f, localInt3);
            paramDouble += (double)localFontGlyph.i * paramDouble3;
         }
      }

      return paramDouble;
   }

   private static int a(Color paramColor, float paramFloat) {
      int localInt = Math.round((float)paramColor.getAlpha() * paramFloat);
      localInt = Math.max(0, Math.min(255, localInt));
      return localInt << 24 | paramColor.getRed() << 16 | paramColor.getGreen() << 8 | paramColor.getBlue();
   }

   private static boolean a(String paramString, int paramInt) {
      if (paramInt + 13 >= paramString.length()) {
         return false;
      } else if (paramString.charAt(paramInt) != 167) {
         return false;
      } else {
         char localChar = paramString.charAt(paramInt + 1);
         if (localChar != 'x' && localChar != 'X') {
            return false;
         } else {
            for (int index = 0; index < 6; index++) {
               int localInt = paramInt + 2 + index * 2;
               if (paramString.charAt(localInt) != 167) {
                  return false;
               }

               char localChar2 = paramString.charAt(localInt + 1);
               if (Character.digit(localChar2, 16) == -1) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   private static int b(String paramString, int paramInt) {
      if (!a(paramString, paramInt)) {
         return -1;
      } else {
         int localInt = 0;

         for (int index = 0; index < 6; index++) {
            char localChar = paramString.charAt(paramInt + 3 + index * 2);
            int localInt2 = Character.digit(localChar, 16);
            localInt = localInt << 4 | localInt2;
         }

         return localInt;
      }
   }

   private static String b(String paramString) {
      return "naven-font-" + paramString;
   }
}


