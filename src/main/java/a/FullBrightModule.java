package a;

import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "FullBright",
   description = "Make your world brighter.",
   category = ModuleCategory.RENDER
)
public class FullBrightModule extends Module {
   public FloatValue settingBrightness = ValueBuilder.create(this, "Brightness").defaultValue(1.0F).increment(0.1F).minimum(0.0F).maximum(1.0F).build().asFloat();
}
