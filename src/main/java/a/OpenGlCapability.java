package a;

import com.mojang.blaze3d.opengl.GlStateManager;
import org.lwjgl.opengl.GL11;

final class OpenGlCapability implements BooleanState {
   private final int a;

   OpenGlCapability(int paramInt) {
      this.a = paramInt;
   }

   @Override
   public boolean a() {
      return GL11.glIsEnabled(this.a);
   }

   @Override
   public void a(boolean paramBoolean) {
      switch (this.a) {
         case 2884:
            if (paramBoolean) {
               GlStateManager._enableCull();
            } else {
               GlStateManager._disableCull();
            }
            break;
         case 2929:
            if (paramBoolean) {
               GlStateManager._enableDepthTest();
            } else {
               GlStateManager._disableDepthTest();
            }
            break;
         case 2960:
            if (paramBoolean) {
               GlStateManager._enableStencilTest();
            } else {
               GlStateManager._disableStencilTest();
            }
            break;
         case 3042:
            if (paramBoolean) {
               GlStateManager._enableBlend();
            } else {
               GlStateManager._disableBlend();
            }
            break;
         case 3089:
            if (paramBoolean) {
               GlStateManager._enableScissorTest();
            } else {
               GlStateManager._disableScissorTest();
            }
            break;
         default:
            if (paramBoolean) {
               GL11.glEnable(this.a);
            } else {
               GL11.glDisable(this.a);
            }
      }
   }
}
