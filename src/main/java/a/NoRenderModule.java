package a;

import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "NoRender",
   description = "Disables rendering",
   category = ModuleCategory.RENDER
)
public class NoRenderModule extends Module {
   public BooleanValue settingDisableEffects = ValueBuilder.create(this, "Disable Effects").defaultValue(true).build().asBoolean();
}
