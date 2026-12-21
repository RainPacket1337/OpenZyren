package a;

import com.mojang.blaze3d.vertex.PoseStack;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "PostProcess",
   description = "Post process effects",
   category = ModuleCategory.RENDER
)
public class PostProcessModule extends Module {
   private static final boolean m = false;
   private final BooleanValue settingBlur = ValueBuilder.create(this, "Blur").defaultValue(true).build().asBoolean();
   private final FloatValue settingBlurFPS = ValueBuilder.create(this, "Blur FPS").visibleWhen(this.settingBlur::getValue).increment(1.0F).defaultValue(90.0F).minimum(15.0F).maximum(120.0F).build().asFloat();
   private final FloatValue settingBlurStrength = ValueBuilder.create(this, "Blur Strength").visibleWhen(this.settingBlur::getValue).defaultValue(2.0F).minimum(0.0F).maximum(19.0F).increment(1.0F).build().asFloat();
   private final BooleanValue settingBloom = ValueBuilder.create(this, "Bloom").defaultValue(true).build().asBoolean();
   private final FloatValue settingBloomFPS = ValueBuilder.create(this, "Bloom FPS").visibleWhen(this.settingBloom::getValue).increment(1.0F).defaultValue(90.0F).minimum(15.0F).maximum(120.0F).build().asFloat();

   public void a(PoseStack paramPoseStack) {
      if (c()) {
         if (this.settingBlur.getValue()) {
            HudBackdropBlur.a(paramPoseStack, this.settingBlurFPS.getValue(), (int)this.settingBlurStrength.getValue());
         }

         if (this.settingBloom.getValue()) {
         }
      }
   }

   private static boolean c() {
      ModuleManager localModuleManager = NavenClient.getInstance().getModuleManager();
      return a(localModuleManager, HUDModule.class)
         || a(localModuleManager, ItemTagsModule.class)
         || a(localModuleManager, NameTagsModule.class)
         || a(localModuleManager, EffectDisplayModule.class)
         || a(localModuleManager, KillAuraModule.class);
   }

   private static boolean a(ModuleManager paramModuleManager, Class<? extends Module> paramClass) {
      Module localModule = paramModuleManager.getModule(paramClass);
      return localModule != null && localModule.isEnabled();
   }
}
