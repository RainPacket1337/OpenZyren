package a;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import org.joml.Vector4f;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "ModuleList",
   description = "Displays enabled modules on your screen",
   category = ModuleCategory.RENDER
)
public class AlternateModuleListModule extends Module {
   private static final int m = new Color(0, 0, 0, 40).getRGB();
   private static final String n = "\ue903";
   private static final String o = "\ue902";
   private static final String p = "\ue901";
   private static final String q = "\ue900";
   ModeValue settingListMode = ValueBuilder.create(this, "List Mode").modes("IconList", "Adjust", "Zyren").defaultValue(2).build().asMode();
   BooleanValue settingPrettyModuleName = ValueBuilder.create(this, "Pretty Module Name").defaultValue(false).build().asBoolean();
   BooleanValue settingHideRenderModules = ValueBuilder.create(this, "Hide Render Modules").defaultValue(false).build().asBoolean();
   ModeValue settingAnimationScale = ValueBuilder.create(this, "Animation Scale").modes("Move", "Zoom", "Direct").defaultValue(0).build().asMode();
   BooleanValue settingGlowShader = ValueBuilder.create(this, "Glow Shader").defaultValue(true).build().asBoolean();
   ModeValue settingDirection = ValueBuilder.create(this, "Direction").modes("Right", "Left").defaultValue(0).build().asMode();
   FloatValue settingXOffset = ValueBuilder.create(this, "X Offset").defaultValue(1.0F).increment(1.0F).minimum(-10000.0F).maximum(10000.0F).build().asFloat();
   FloatValue settingYOffset = ValueBuilder.create(this, "Y Offset").defaultValue(1.0F).increment(1.0F).minimum(-10000.0F).maximum(10000.0F).build().asFloat();
   FloatValue settingFontSize = ValueBuilder.create(this, "Font Size").defaultValue(0.4F).increment(0.01F).minimum(0.1F).maximum(1.0F).build().asFloat();
   private List<Module> A;
   private final List<Vector4f> B = new ArrayList<>();
   private final List<Vector4f> C = new ArrayList<>();

   @Subscribe
   public void onPostProcessMask(PostProcessMaskEvent paramPostProcessMaskEvent) {
      if (paramPostProcessMaskEvent.getPhase() == EventPhase.BLUR) {
         for (Vector4f localVector4f : this.B) {
            float localFloat = this.settingListMode.isMode("Zyren") ? 0.0F : 3.0F;
            RenderUtils.b(paramPostProcessMaskEvent.getPoseStack(), localVector4f.x(), localVector4f.y(), localVector4f.z(), localVector4f.w(), localFloat, -1);
         }
      }
   }

   @Subscribe
   public void onRenderHud(RenderHudEvent paramRenderHudEvent) {
      if (NavenClient.getInstance() != null && NavenClient.getInstance().getModuleManager() != null) {
         GuiGraphics localGuiGraphics = paramRenderHudEvent.getGuiGraphics();
         if (localGuiGraphics != null) {
            this.B.clear();
            this.C.clear();
            ArrayList<Module> localArrayList = new ArrayList<>(NavenClient.getInstance().getModuleManager().getModules());
            if (this.settingHideRenderModules.getValue()) {
               localArrayList.removeIf(paramModule -> paramModule.getCategory() == ModuleCategory.RENDER);
            }

            float localFloat = this.settingFontSize.getValue();
            this.A = localArrayList;
            this.A.sort((paramModule2, paramModule3) -> Float.compare(FontRegistry.a.a(this.d(paramModule3), (double)localFloat), FontRegistry.a.a(this.d(paramModule2), (double)localFloat)));
            if (this.settingListMode.isMode("Adjust")) {
               this.b(localGuiGraphics);
            } else if (this.settingListMode.isMode("Zyren")) {
               this.b(localGuiGraphics, false);
            } else {
               this.b(localGuiGraphics, true);
            }

            FontRegistry.a.a(1.0F);
            FontRegistry.d.a(1.0F);
         }
      }
   }

   private void b(GuiGraphics paramGuiGraphics) {
      FontRenderer localFontRenderer = FontRegistry.c;
      float localFloat = 0.65F;
      float localFloat2 = (float)localFontRenderer.a(true, (double)localFloat);
      float localFloat3 = 1.0F;
      float localFloat4 = 4.0F;
      float localFloat5 = 4.0F;

      for (Module localModule : this.A) {
         float localFloat6 = this.b(localModule);
         if (!(localFloat6 <= 0.0F)) {
            String localString = this.d(localModule);
            float localFloat7 = this.settingAnimationScale.isMode("Zoom") ? localFloat * localFloat6 : localFloat;
            float localFloat8 = (float)localFontRenderer.a(true, (double)localFloat7);
            float localFloat9 = this.settingAnimationScale.isMode("Move") ? -localFontRenderer.a(localString, (double)localFloat) * (1.0F - localFloat6) : 0.0F;
            float localFloat10 = localFloat5 + (localFloat2 - localFloat8) / 2.0F;
            localFontRenderer.a(localFloat6);
            localFontRenderer.a(paramGuiGraphics, localString, (double)(localFloat4 + localFloat9), (double)localFloat10, Color.WHITE, true, (double)localFloat7);
            localFloat5 += this.b(localFloat2, localFloat3, localFloat6);
         }
      }

      localFontRenderer.a(1.0F);
   }

   private void b(GuiGraphics paramGuiGraphics, boolean paramBoolean) {
      if (this.A != null && !this.A.isEmpty()) {
         float localFloat = this.settingFontSize.getValue();
         float localFloat2 = FontRegistry.a.a(this.d(this.A.get(0)), (double)localFloat);
         float localFloat3 = 0.0F;
         double localDouble = FontRegistry.a.a(true, (double)localFloat);
         float localFloat4 = paramBoolean ? 4.0F : 0.0F;
         boolean localBoolean = this.settingDirection.isMode("Right");
         float localFloat5 = localBoolean ? (float)minecraft.getWindow().getGuiScaledWidth() - localFloat2 - 6.0F : 3.0F;
         float localFloat6 = 0.0F;
         float localFloat7 = localFloat5 + this.settingXOffset.getValue();
         float localFloat8 = localFloat6 + this.settingYOffset.getValue();

         for (Module localModule : this.A) {
            float localFloat9 = this.b(localModule);
            if (!(localFloat9 <= 0.0F)) {
               String localString = this.d(localModule);
               float localFloat10 = this.settingAnimationScale.isMode("Zoom") ? localFloat9 : 1.0F;
               float localFloat11 = FontRegistry.a.a(localString, (double)localFloat);
               float localFloat12 = localFloat * localFloat10;
               float localFloat13 = FontRegistry.a.a(localString, (double)localFloat12);
               float localFloat14 = localBoolean ? localFloat2 - localFloat13 : 0.0F;
               float localFloat15 = this.settingAnimationScale.isMode("Move") ? (localBoolean ? localFloat11 * (1.0F - localFloat9) : -localFloat11 * (1.0F - localFloat9)) : 0.0F;
               float localFloat16 = this.settingAnimationScale.isMode("Zoom") ? (float)localDouble * localFloat9 : (float)localDouble;
               float localFloat17 = paramBoolean ? 6.0F : 3.0F;
               float localFloat18 = localFloat13 + localFloat17 * localFloat10;
               float localFloat19 = localFloat7 + localFloat14 + localFloat15;
               float localFloat20 = localFloat8 + localFloat3 + 2.0F;
               int localInt = ColorThemeRegistry.b(localFloat3);
               int localInt2 = localInt & 16777215 | (int)(255.0F * localFloat9) << 24;
               if (this.settingGlowShader.getValue()) {
                  int localInt3 = this.b(localInt, 72 + (int)(45.0F * localFloat9));
                  RenderUtils.b(paramGuiGraphics, localFloat19 - 1.5F, localFloat20 - 1.5F, localFloat18 + 3.0F, localFloat16 + 3.0F, paramBoolean ? 4.5F : 1.5F, localInt3);
               }

               if (paramBoolean) {
                  RenderUtils.b(paramGuiGraphics, localFloat19, localFloat20, localFloat18, localFloat16, 3.0F, m);
               } else {
                  RenderUtils.b(paramGuiGraphics, localFloat19, localFloat20, localFloat18, localFloat16, 0.0F, m);
               }

               this.B.add(new Vector4f(localFloat19, localFloat20, localFloat18, localFloat16));
               this.C.add(new Vector4f(localFloat19, localFloat20, localFloat18, localFloat16));
               if (paramBoolean) {
                  float localFloat21 = localBoolean ? localFloat19 + localFloat18 + 1.5F * localFloat10 : localFloat19 - localFloat16 - 1.5F * localFloat10;
                  RenderUtils.b(paramGuiGraphics, localFloat21, localFloat20, localFloat16, localFloat16, 3.0F, m);
                  this.B.add(new Vector4f(localFloat21, localFloat20, localFloat16, localFloat16));
                  String localString2 = this.b(localModule.getCategory());
                  float localFloat22 = localFloat * 0.65F * localFloat10;
                  float localFloat23 = FontRegistry.d.a(localString2, (double)localFloat22);
                  float localFloat24 = (float)FontRegistry.d.a(true, (double)localFloat22);
                  float localFloat25 = localFloat21 + (localFloat16 - localFloat23) / 2.0F - 0.2F;
                  float localFloat26 = localFloat20 + (localFloat16 - localFloat24) / 2.0F;
                  FontRegistry.d.a(localFloat9);
                  FontRegistry.d.a(paramGuiGraphics, localString2, (double)localFloat25, (double)localFloat26, new Color(localInt2, true), true, (double)localFloat22);
               }

               FontRegistry.a.a(localFloat9);
               float localFloat27 = paramBoolean ? localFloat19 + (localFloat18 - localFloat13) / 2.0F : localFloat19 + 1.5F * localFloat10;
               float localFloat28 = localFloat20 + (localFloat16 - (float)FontRegistry.a.a(true, (double)localFloat12)) / 2.0F;
               FontRegistry.a.a(paramGuiGraphics, localString, (double)localFloat27, (double)localFloat28, new Color(localInt2, true), true, (double)localFloat12);
               localFloat3 += this.b((float)localDouble, localFloat4, localFloat9);
            }
         }
      }
   }

   private float b(Module paramModule) {
      AnimatedFloat localAnimatedFloat = paramModule.getAnimation();
      localAnimatedFloat.a = paramModule.isEnabled() ? 1.0F : 0.0F;
      if (this.settingAnimationScale.isMode("Direct")) {
         localAnimatedFloat.c = localAnimatedFloat.a;
      } else {
         localAnimatedFloat.a(true);
      }

      return localAnimatedFloat.c;
   }

   private float b(float paramFloat, float paramFloat2, float paramFloat3) {
      if (this.settingAnimationScale.isMode("Direct")) {
         return paramFloat3 > 0.0F ? paramFloat + paramFloat2 : 0.0F;
      } else {
         return (paramFloat + paramFloat2) * paramFloat3;
      }
   }

   private String d(Module paramModule) {
      String localString = this.settingPrettyModuleName.getValue() ? paramModule.getDisplayName() : paramModule.getName();
      String localString2 = paramModule.getSuffix();
      return localString + (localString2 != null && !localString2.isEmpty() ? " " + localString2 : "");
   }

   private String b(ModuleCategory paramModuleCategory) {
      if (paramModuleCategory == ModuleCategory.COMBAT) {
         return "\ue903";
      } else if (paramModuleCategory == ModuleCategory.MOVEMENT) {
         return "\ue902";
      } else {
         return paramModuleCategory == ModuleCategory.RENDER ? "\ue901" : "\ue900";
      }
   }

   private int b(int paramInt, int paramInt2) {
      return Math.max(0, Math.min(255, paramInt2)) << 24 | paramInt & 16777215;
   }
}

