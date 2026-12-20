package a;

import com.mojang.blaze3d.opengl.GlStateManager;
import org.lwjgl.opengl.GL11;

final class bR__6252 implements v__76 {
   private final int a;

   bR__6252(int var1) {
      this.a = var1;
   }

   @Override
   public boolean a() {
      return GL11.glIsEnabled(this.a);
   }

   @Override
   public void a(boolean var1) {
      switch (this.a) {
         case 2884:
            if (var1) {
               GlStateManager._enableCull();
            } else {
               GlStateManager._disableCull();
            }
            break;
         case 2929:
            if (var1) {
               GlStateManager._enableDepthTest();
            } else {
               GlStateManager._disableDepthTest();
            }
            break;
         case 2960:
            if (var1) {
               GlStateManager._enableStencilTest();
            } else {
               GlStateManager._disableStencilTest();
            }
            break;
         case 3042:
            if (var1) {
               GlStateManager._enableBlend();
            } else {
               GlStateManager._disableBlend();
            }
            break;
         case 3089:
            if (var1) {
               GlStateManager._enableScissorTest();
            } else {
               GlStateManager._disableScissorTest();
            }
            break;
         default:
            if (var1) {
               GL11.glEnable(this.a);
            } else {
               GL11.glDisable(this.a);
            }
      }
   }
}
