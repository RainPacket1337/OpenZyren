package a;

import com.mojang.blaze3d.platform.Window;
import java.awt.Color;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class NotificationManager {
   private final List<Notification> a = new CopyOnWriteArrayList<>();

   public void a(Notification paramNotification) {
      if (!this.a.contains(paramNotification)) {
         this.a.add(paramNotification);
      }
   }

   public void a(PostProcessMaskEvent paramPostProcessMaskEvent) {
      Window localWindow = Minecraft.getInstance().getWindow();
      float localFloat = (float)localWindow.getGuiScaledWidth();
      float localFloat2 = (float)localWindow.getGuiScaledHeight();

      for (Notification localNotification : this.a) {
         float localFloat3 = localFloat - localNotification.getWidthAnimation().c + 2.0F;
         float localFloat4 = localFloat2 - localNotification.getPositionAnimation().c;
         RenderUtils.b(paramPostProcessMaskEvent.getPoseStack(), localFloat3 + 2.0F, localFloat4 + 4.0F, localNotification.a(), 20.0F, 5.0F, localNotification.getLevel().a());
      }
   }

   public void a(RenderHudEvent paramRenderHudEvent) {
      GuiGraphics localGuiGraphics = paramRenderHudEvent.getGuiGraphics();
      float localFloat = 5.0F;

      for (Notification localNotification : this.a) {
         float localFloat2 = localNotification.a();
         localFloat += localNotification.b();
         AnimatedFloat localAnimatedFloat = localNotification.getWidthAnimation();
         AnimatedFloat localAnimatedFloat2 = localNotification.getPositionAnimation();
         float localFloat3 = (float)(System.currentTimeMillis() - localNotification.getCreatedAt());
         if (localFloat3 > (float)localNotification.getMaxAge()) {
            localAnimatedFloat.a = 0.0F;
            localAnimatedFloat2.a = 0.0F;
            if (localAnimatedFloat.b(true)) {
               this.a.remove(localNotification);
            }
         } else {
            localAnimatedFloat.a = localFloat2;
            localAnimatedFloat2.a = localFloat;
         }

         localAnimatedFloat.a(true);
         localAnimatedFloat2.a(true);
         Window localWindow = Minecraft.getInstance().getWindow();
         float localFloat4 = (float)localWindow.getGuiScaledWidth() - localAnimatedFloat.c + 2.0F;
         float localFloat5 = (float)localWindow.getGuiScaledHeight() - localAnimatedFloat2.c;
         RenderUtils.b(localGuiGraphics, localFloat4 + 2.0F, localFloat5 + 4.0F, localNotification.a(), 20.0F, 5.0F, localNotification.getLevel().a());
         a(localGuiGraphics, localNotification.getMessage(), localFloat4 + 6.0F, localFloat5 + 9.0F, 0.35F, Color.WHITE.getRGB());
      }
   }

   private static void a(GuiGraphics paramGuiGraphics, String paramString, float paramFloat, float paramFloat2, float paramFloat3, int paramInt) {
      if (paramGuiGraphics != null && paramString != null && !paramString.isEmpty() && !(paramFloat3 <= 0.0F)) {
         FontRegistry.c.a(paramGuiGraphics, paramString, (double)paramFloat, (double)paramFloat2, new Color(paramInt, true), true, (double)paramFloat3);
      }
   }
}
