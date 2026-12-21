package a;

import net.minecraft.client.CameraType;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "ViewClip",
   description = "Allows you to see through blocks",
   category = ModuleCategory.RENDER
)
public class ViewClipModule extends Module {
   public FloatValue settingScale = ValueBuilder.create(this, "Scale").minimum(0.5F).maximum(2.0F).defaultValue(1.0F).increment(0.01F).build().asFloat();
   public BooleanValue settingAnimation = ValueBuilder.create(this, "Animation").defaultValue(true).build().asBoolean();
   public FloatValue settingAnimationSpeed = ValueBuilder.create(this, "Animation Speed").minimum(0.01F).maximum(0.5F).defaultValue(0.3F).increment(0.01F).visibleWhen(this::c).build().asFloat();
   public AnimatedFloat animation = new AnimatedFloat(100.0F);
   CameraType r;

   @Subscribe
   public void onRenderHud(RenderHudEvent paramRenderHudEvent) {
      if (this.r != minecraft.options.getCameraType()) {
         this.r = minecraft.options.getCameraType();
         if (this.r == CameraType.FIRST_PERSON || this.r == CameraType.THIRD_PERSON_BACK) {
            this.animation.c = 0.0F;
         }
      }

      this.animation.b = this.settingAnimationSpeed.getValue();
      this.animation.a(true);
   }

   private Boolean c() {
      return this.settingAnimation.getValue();
   }
}
