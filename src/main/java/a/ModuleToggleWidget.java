package a;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;

public class ModuleToggleWidget implements HudWidget {
   private final List<ModuleToggleEntry> b = new ArrayList<>();
   private static final long c = 1500L;

   @Override
   public int b() {
      return 50;
   }

   @Override
   public boolean c() {
      this.a();
      return !this.b.isEmpty();
   }

   public void b(Module paramModule) {
      long localLong = System.currentTimeMillis();
      boolean localBoolean = paramModule.isEnabled();
      ModuleToggleEntry localModuleToggleEntry = null;

      for (ModuleToggleEntry localModuleToggleEntry2 : this.b) {
         if (localModuleToggleEntry2.b == paramModule) {
            localModuleToggleEntry = localModuleToggleEntry2;
            break;
         }
      }

      if (localModuleToggleEntry != null) {
         localModuleToggleEntry.b(localBoolean, localLong);
      } else {
         this.b.add(0, new ModuleToggleEntry(paramModule, localLong, localBoolean));
      }
   }

   private void a() {
      long localLong = System.currentTimeMillis();
      this.b.removeIf(paramModuleToggleEntry -> localLong - paramModuleToggleEntry.c >= 1500L);
   }

   @Override
   public void b(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2) {
      this.a();
      if (!this.b.isEmpty()) {
         int localInt = ColorThemeRegistry.d();
         float localFloat = paramFloat2 + 6.0F;

         for (ModuleToggleEntry localModuleToggleEntry : this.b) {
            localModuleToggleEntry.b();
            float localFloat2 = localModuleToggleEntry.e.c;
            float localFloat3 = localModuleToggleEntry.g.c;
            float localFloat4 = paramFloat + 6.0F;
            RenderUtils.b(paramGuiGraphics, localFloat4, localFloat, 35.0F, 35.0F, 5.0F, new Color(40, 40, 40, 200).getRGB());
            float localFloat5 = localFloat4 + 3.5F;
            float localFloat6 = localFloat + 10.5F;
            RenderUtils.b(paramGuiGraphics, localFloat5, localFloat6, 28.0F, 14.0F, 7.0F, new Color(30, 30, 30, 255).getRGB());
            float localFloat7 = 10.0F;
            float localFloat8 = localFloat6 + (14.0F - localFloat7) / 2.0F;
            float localFloat9 = localFloat5 + 2.0F;
            float localFloat10 = localFloat5 + 28.0F - localFloat7 - 2.0F;
            float localFloat11 = localFloat9 + (localFloat10 - localFloat9) * localFloat2;
            RenderUtils.b(paramGuiGraphics, localFloat11 + 0.5F, localFloat8 + 0.5F, localFloat7, localFloat7, localFloat7 / 2.0F, new Color(0, 0, 0, 80).getRGB());
            float localFloat12 = localModuleToggleEntry.d ? localFloat3 : 1.0F - localFloat3;
            Color localColor = new Color(150, 150, 150, 255);
            Color localColor2 = new Color(localInt);
            int localInt2 = (int)((float)localColor.getRed() + (float)(localColor2.getRed() - localColor.getRed()) * localFloat12);
            int localInt3 = (int)((float)localColor.getGreen() + (float)(localColor2.getGreen() - localColor.getGreen()) * localFloat12);
            int localInt4 = (int)((float)localColor.getBlue() + (float)(localColor2.getBlue() - localColor.getBlue()) * localFloat12);
            RenderUtils.b(paramGuiGraphics, localFloat11, localFloat8, localFloat7, localFloat7, localFloat7 / 2.0F, new Color(localInt2, localInt3, localInt4, 255).getRGB());
            float localFloat13 = localFloat4 + 40.0F;
            Color localColor3 = localModuleToggleEntry.d ? new Color(localInt) : new Color(200, 200, 200, 255);
            FontRegistry.a.a(paramGuiGraphics, "Module Toggled", (double)localFloat13, (double)localFloat, localColor3, true, 0.4);
            String localString = localModuleToggleEntry.b.getName() + " has been " + (localModuleToggleEntry.d ? "Enabled" : "Disabled") + "!";
            float localFloat14 = (float)FontRegistry.a.a(true, 0.4);
            FontRegistry.a.a(paramGuiGraphics, localString, (double)localFloat13, (double)(localFloat + localFloat14 + 4.0F), new Color(-1), true, 0.3);
            float localFloat15 = localFloat14 + 4.0F + (float)FontRegistry.a.a(true, 0.3);
            float localFloat16 = localFloat + localFloat15 + 8.0F;
            float localFloat17 = this.b(localModuleToggleEntry) - 12.0F;
            RenderUtils.b(paramGuiGraphics, paramFloat + 6.0F, localFloat16, localFloat17, 6.0F, 3.0F, new Color(30, 30, 30, 200).getRGB());
            float localFloat18 = localModuleToggleEntry.f.c;
            if (localFloat18 > 0.0F) {
               int localInt5 = (int)(255.0F * localFloat18);
               Color localColor4;
               if (localModuleToggleEntry.d) {
                  float localFloat19 = 0.7F + 0.3F * localFloat3;
                  localColor4 = new Color(
                     (int)((float)(localInt >> 16 & 0xFF) * localFloat19), (int)((float)(localInt >> 8 & 0xFF) * localFloat19), (int)((float)(localInt & 0xFF) * localFloat19), localInt5
                  );
               } else {
                  localColor4 = new Color(255, 100, 100, localInt5);
               }

               RenderUtils.b(paramGuiGraphics, paramFloat + 6.0F, localFloat16, localFloat17 * localFloat18, 6.0F, 3.0F, localColor4.getRGB());
            }

            localFloat += this.g() + 4.0F;
         }
      }
   }

   private float b(ModuleToggleEntry paramModuleToggleEntry) {
      float localFloat = FontRegistry.a.a("Module Toggled", 0.4);
      String localString = paramModuleToggleEntry.b.getName() + " has been " + (paramModuleToggleEntry.d ? "Enabled" : "Disabled") + "!";
      float localFloat2 = FontRegistry.a.a(localString, 0.3);
      return 46.0F + Math.max(localFloat, localFloat2) + 6.0F;
   }

   private float g() {
      return 6.0F + (float)FontRegistry.a.a(true, 0.4) + 12.0F + (float)FontRegistry.a.a(true, 0.3) + 6.0F + 6.0F;
   }

   @Override
   public float d() {
      this.a();
      if (this.b.isEmpty()) {
         return 200.0F;
      } else {
         float localFloat = 0.0F;

         for (ModuleToggleEntry localModuleToggleEntry : this.b) {
            localFloat = Math.max(localFloat, this.b(localModuleToggleEntry));
         }

         return localFloat;
      }
   }

   @Override
   public float e() {
      this.a();
      if (this.b.isEmpty()) {
         return 40.0F;
      } else {
         float localFloat = 0.0F;

         for (int index = 0; index < this.b.size(); index++) {
            localFloat += this.g();
            if (index < this.b.size() - 1) {
               localFloat += 4.0F;
            }
         }

         return localFloat;
      }
   }
}
