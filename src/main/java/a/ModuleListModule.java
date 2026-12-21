package a;

import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "ModuleList",
   description = "Displays enabled modules on your screen",
   category = ModuleCategory.RENDER
)
public class ModuleListModule extends Module {
   private static final int m = new Color(0, 0, 0, 40).getRGB();
   public ModeValue settingListMode = ValueBuilder.create(this, "List Mode").modes("IconList", "Adjust", "Zyren").defaultValue(2).build().asMode();
   public BooleanValue settingPrettyModuleName = ValueBuilder.create(this, "Pretty Module Name").onChange(paramValue -> Module.moduleListDirty = true).defaultValue(false).build().asBoolean();
   public BooleanValue settingHideRenderModules = ValueBuilder.create(this, "Hide Render Modules").onChange(paramValue2 -> Module.moduleListDirty = true).defaultValue(false).build().asBoolean();
   public ModeValue settingAnimationScale = ValueBuilder.create(this, "Animation Scale").modes("Move", "Zoom", "Direct").defaultValue(0).build().asMode();
   public BooleanValue settingGlowShader = ValueBuilder.create(this, "Glow Shader").defaultValue(true).build().asBoolean();
   public ModeValue settingDirection = ValueBuilder.create(this, "Direction").modes("Right", "Left").defaultValue(0).build().asMode();
   public FloatValue settingXOffset = ValueBuilder.create(this, "X Offset").defaultValue(1.0F).increment(1.0F).minimum(-10000.0F).maximum(10000.0F).build().asFloat();
   public FloatValue settingYOffset = ValueBuilder.create(this, "Y Offset").defaultValue(1.0F).increment(1.0F).minimum(-10000.0F).maximum(10000.0F).build().asFloat();
   public FloatValue settingFontSize = ValueBuilder.create(this, "Font Size").defaultValue(0.4F).increment(0.01F).minimum(0.1F).maximum(1.0F).build().asFloat();
   public ModeValue settingColor = ValueBuilder.create(this, "Color").modes(ColorThemeRegistry.b()).defaultValue(ColorThemeRegistry.e).onChange(paramValue3 -> ColorThemeRegistry.e = ((ModeValue)paramValue3).getSelectedIndex()).build().asMode();
   public FloatValue settingColorSpeed = ValueBuilder.create(this, "Color Speed").defaultValue(1.0F).increment(0.1F).minimum(0.1F).maximum(10.0F).onChange(paramValue4 -> ColorThemeRegistry.f = ((FloatValue)paramValue4).getValue()).build().asFloat();
   public FloatValue settingColorOffset = ValueBuilder.create(this, "Color Offset").defaultValue(10.0F).increment(0.1F).minimum(1.0F).maximum(20.0F).onChange(paramValue5 -> ColorThemeRegistry.g = ((FloatValue)paramValue5).getValue()).build().asFloat();
   private List<Module> A;
   private final List<float[]> B = new ArrayList<>();

   public String b(Module paramModule) {
      String localString = this.settingPrettyModuleName.getValue() ? paramModule.getDisplayName() : paramModule.getName();
      return this.settingListMode.isMode("Adjust") ? localString : localString + (paramModule.getSuffix() == null ? "" : " §f" + paramModule.getSuffix());
   }

   @Subscribe
   public void onPostProcessMask(PostProcessMaskEvent paramPostProcessMaskEvent) {
      if (paramPostProcessMaskEvent.getPhase() == EventPhase.BLUR) {
         PoseStack localPoseStack = paramPostProcessMaskEvent.getPoseStack();

         for (float[] localFloatArray : this.B) {
            RenderUtils.b(localPoseStack, localFloatArray[0], localFloatArray[1], localFloatArray[2], localFloatArray[3], localFloatArray[4], 1073741824);
         }
      }
   }

   @Subscribe
   public void onRenderHud(RenderHudEvent paramRenderHudEvent) {
      GuiGraphics localGuiGraphics = paramRenderHudEvent.getGuiGraphics();
      if (localGuiGraphics != null && minecraft.player != null) {
         this.B.clear();
         FontRenderer localFontRenderer = FontRegistry.a;
         if (Module.moduleListDirty || this.A == null) {
            ArrayList<Module> localArrayList = new ArrayList<>(NavenClient.getInstance().getModuleManager().getModules());
            if (this.settingHideRenderModules.getValue()) {
               localArrayList.removeIf(paramModule -> paramModule.getCategory() == ModuleCategory.RENDER);
            }

            localArrayList.removeIf(paramModule2 -> paramModule2 == this);
            localArrayList.sort((paramModule3, paramModule4) -> {
               float localFloat = localFontRenderer.a(this.b(paramModule3), (double)this.c());
               float localFloat2 = localFontRenderer.a(this.b(paramModule4), (double)this.c());
               return Float.compare(localFloat2, localFloat);
            });
            this.A = localArrayList;
         }

         if (this.settingListMode.isMode("Adjust")) {
            this.b(localGuiGraphics);
         } else if (this.settingListMode.isMode("Zyren")) {
            this.c(localGuiGraphics);
         } else {
            this.d(localGuiGraphics);
         }
      }
   }

   private void b(GuiGraphics paramGuiGraphics) {
      FontRenderer localFontRenderer = FontRegistry.f;
      float localFloat = 0.65F;
      float localFloat2 = (float)localFontRenderer.a(true, (double)localFloat);
      float localFloat3 = 1.0F;
      float localFloat4 = 4.0F;
      float localFloat5 = 4.0F;

      for (Module localModule : this.A) {
         float localFloat6 = this.c(localModule);
         if (!(localFloat6 <= 0.0F)) {
            String localString = this.b(localModule);
            float localFloat7 = localFontRenderer.a(localString, (double)localFloat);
            float localFloat8 = this.settingAnimationScale.isMode("Zoom") ? localFloat * localFloat6 : localFloat;
            float localFloat9 = (float)localFontRenderer.a(true, (double)localFloat8);
            float localFloat10 = this.settingAnimationScale.isMode("Move") ? -localFloat7 * (1.0F - localFloat6) : 0.0F;
            float localFloat11 = localFloat5 + (localFloat2 - localFloat9) / 2.0F;
            localFontRenderer.a(localFloat6);
            localFontRenderer.a(paramGuiGraphics, localString, (double)(localFloat4 + localFloat10), (double)localFloat11, Color.WHITE, true, (double)localFloat8);
            localFloat5 += this.b(localFloat2, localFloat3, localFloat6);
         }
      }

      localFontRenderer.a(1.0F);
   }

   private void c(GuiGraphics paramGuiGraphics) {
      FontRenderer localFontRenderer = FontRegistry.a;
      float localFloat = this.settingFontSize.getValue();
      float localFloat2 = this.A.isEmpty() ? 0.0F : localFontRenderer.a(this.b(this.A.get(0)), (double)localFloat);
      double localDouble = localFontRenderer.a(true, (double)localFloat);
      float localFloat3 = this.settingDirection.isMode("Right") ? (float)minecraft.getWindow().getGuiScaledWidth() - localFloat2 - 6.0F + this.settingXOffset.getValue() : 3.0F + this.settingXOffset.getValue();
      float localFloat4 = this.settingYOffset.getValue();
      float localFloat5 = 0.0F;

      for (Module localModule : this.A) {
         float localFloat6 = this.c(localModule);
         if (!(localFloat6 <= 0.0F)) {
            String localString = this.b(localModule);
            float localFloat7 = this.b(localFloat6);
            float localFloat8 = localFontRenderer.a(localString, (double)localFloat);
            float localFloat9 = localFloat * localFloat7;
            float localFloat10 = localFontRenderer.a(localString, (double)localFloat9);
            float localFloat11 = this.settingDirection.isMode("Left") ? 0.0F : localFloat2 - localFloat10;
            float localFloat12 = this.b(localFloat8, localFloat6);
            float localFloat13 = localFloat11 + localFloat12;
            float localFloat14 = this.c((float)localDouble, localFloat6);
            float localFloat15 = localFloat10 + 3.0F * localFloat7;
            int localInt = ColorThemeRegistry.b(localFloat5);
            this.b(paramGuiGraphics, localFloat3 + localFloat13, localFloat4 + localFloat5 + 2.0F, localFloat15, localFloat14, localInt);
            RenderUtils.b(paramGuiGraphics, localFloat3 + localFloat13, localFloat4 + localFloat5 + 2.0F, localFloat15, localFloat14, 0.0F, m);
            this.B.add(new float[]{localFloat3 + localFloat13, localFloat4 + localFloat5 + 2.0F, localFloat15, localFloat14, 0.0F});
            localFontRenderer.a(localFloat6);
            localFontRenderer.a(paramGuiGraphics, localString, (double)(localFloat3 + localFloat13 + 1.5F * localFloat7), (double)(localFloat4 + localFloat5 + 1.0F * localFloat7), new Color(localInt), true, (double)localFloat9);
            localFloat5 += this.b((float)localDouble, 0.0F, localFloat6);
         }
      }

      localFontRenderer.a(1.0F);
   }

   private void d(GuiGraphics paramGuiGraphics) {
      FontRenderer localFontRenderer = FontRegistry.a;
      FontRenderer localFontRenderer2 = FontRegistry.d;
      float localFloat = this.settingFontSize.getValue();
      float localFloat2 = this.A.isEmpty() ? 0.0F : localFontRenderer.a(this.b(this.A.get(0)), (double)localFloat);
      double localDouble = localFontRenderer.a(true, (double)localFloat);
      float localFloat3 = 4.0F;
      float localFloat4 = this.settingDirection.isMode("Right") ? (float)minecraft.getWindow().getGuiScaledWidth() - localFloat2 - 6.0F + this.settingXOffset.getValue() : 3.0F + this.settingXOffset.getValue();
      float localFloat5 = this.settingYOffset.getValue();
      float localFloat6 = 0.0F;

      for (Module localModule : this.A) {
         float localFloat7 = this.c(localModule);
         if (!(localFloat7 <= 0.0F)) {
            String localString = this.b(localModule);
            float localFloat8 = this.b(localFloat7);
            float localFloat9 = localFontRenderer.a(localString, (double)localFloat);
            float localFloat10 = localFloat * localFloat8;
            float localFloat11 = localFontRenderer.a(localString, (double)localFloat10);
            float localFloat12 = this.settingDirection.isMode("Left") ? 0.0F : localFloat2 - localFloat11;
            float localFloat13 = this.b(localFloat9, localFloat7);
            float localFloat14 = localFloat12 + localFloat13;
            float localFloat15 = this.c((float)localDouble, localFloat7);
            float localFloat16 = localFloat11 + 6.0F * localFloat8;
            int localInt = ColorThemeRegistry.b(localFloat6);
            this.b(paramGuiGraphics, localFloat4 + localFloat14, localFloat5 + localFloat6 + 2.0F, localFloat16, localFloat15, localInt);
            RenderUtils.b(paramGuiGraphics, localFloat4 + localFloat14, localFloat5 + localFloat6 + 2.0F, localFloat16, localFloat15, 3.0F, m);
            this.B.add(new float[]{localFloat4 + localFloat14, localFloat5 + localFloat6 + 2.0F, localFloat16, localFloat15, 3.0F});
            float localFloat17 = this.settingDirection.isMode("Right") ? localFloat4 + localFloat14 + localFloat16 + 1.5F * localFloat8 : localFloat4 + localFloat14 - localFloat15 - 1.5F * localFloat8;
            float localFloat18 = localFloat5 + localFloat6 + 2.0F;
            this.b(paramGuiGraphics, localFloat17, localFloat18, localFloat15, localFloat15, localInt);
            RenderUtils.b(paramGuiGraphics, localFloat17, localFloat18, localFloat15, localFloat15, 3.0F, m);
            this.B.add(new float[]{localFloat17, localFloat18, localFloat15, localFloat15, 3.0F});
            String localString2 = localModule.getCategory() != null ? localModule.getCategory().b() : "?";
            float localFloat19 = localFloat * 0.65F * localFloat8;
            float localFloat20 = localFontRenderer2.a(localString2, (double)localFloat19);
            float localFloat21 = (float)localFontRenderer.a(true, (double)localFloat19);
            localFontRenderer2.a(localFloat7);
            localFontRenderer2.a(
               paramGuiGraphics, localString2, (double)(localFloat17 + (localFloat15 - localFloat20) / 2.0F - 0.2F), (double)(localFloat18 + (localFloat15 - localFloat21) / 2.0F), new Color(localInt), true, (double)localFloat19
            );
            localFontRenderer.a(localFloat7);
            float localFloat22 = localFloat4 + localFloat14 + (localFloat16 - localFloat11) / 2.0F;
            float localFloat23 = localFloat5 + localFloat6 + 2.0F + (localFloat15 - (float)localFontRenderer.a(true, (double)localFloat10)) / 2.0F;
            localFontRenderer.a(paramGuiGraphics, localString, (double)localFloat22, (double)localFloat23, new Color(localInt), true, (double)localFloat10);
            localFloat6 += this.b((float)localDouble, localFloat3, localFloat7);
         }
      }

      localFontRenderer.a(1.0F);
      localFontRenderer2.a(1.0F);
   }

   private void b(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt) {
      if (this.settingGlowShader.getValue() && !this.settingListMode.isMode("Adjust") && !(paramFloat3 <= 0.0F) && !(paramFloat4 <= 0.0F)) {
         int localInt = paramInt >> 16 & 0xFF;
         int localInt2 = paramInt >> 8 & 0xFF;
         int localInt3 = paramInt & 0xFF;
         float[][] localFloatArrayArray = new float[][]{{6.0F, 0.06F}, {4.0F, 0.1F}, {2.0F, 0.16F}};

         for (float[] localFloatArray : localFloatArrayArray) {
            float localFloat = localFloatArray[0];
            int localInt4 = (int)(localFloatArray[1] * 255.0F);
            RenderUtils.b(paramGuiGraphics, paramFloat - localFloat, paramFloat2 - localFloat, paramFloat3 + 2.0F * localFloat, paramFloat4 + 2.0F * localFloat, 3.0F + localFloat, new Color(localInt, localInt2, localInt3, localInt4).getRGB());
         }
      }
   }

   private float c() {
      return this.settingListMode.isMode("Adjust") ? 0.65F : this.settingFontSize.getValue();
   }

   private float c(Module paramModule) {
      AnimatedFloat localAnimatedFloat = paramModule.getAnimation();
      boolean localBoolean = paramModule.isEnabled();
      localAnimatedFloat.a = localBoolean ? 100.0F : 0.0F;
      if (this.settingAnimationScale.isMode("Direct")) {
         localAnimatedFloat.c = localAnimatedFloat.a;
      } else {
         localAnimatedFloat.a(true);
      }

      return localAnimatedFloat.c / 100.0F;
   }

   private float b(float paramFloat, float paramFloat2) {
      if (!this.settingAnimationScale.isMode("Move")) {
         return 0.0F;
      } else {
         float localFloat = paramFloat * (1.0F - paramFloat2);
         return this.settingDirection.isMode("Right") ? localFloat : -localFloat;
      }
   }

   private float c(float paramFloat, float paramFloat2) {
      return this.settingAnimationScale.isMode("Zoom") ? paramFloat * paramFloat2 : paramFloat;
   }

   private float b(float paramFloat) {
      return this.settingAnimationScale.isMode("Zoom") ? paramFloat : 1.0F;
   }

   private float b(float paramFloat, float paramFloat2, float paramFloat3) {
      if (this.settingAnimationScale.isMode("Direct")) {
         return paramFloat3 > 0.0F ? paramFloat + paramFloat2 : 0.0F;
      } else {
         return (paramFloat + paramFloat2) * paramFloat3;
      }
   }
}

