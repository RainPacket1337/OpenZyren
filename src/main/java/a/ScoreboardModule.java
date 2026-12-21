package a;

import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "Scoreboard",
   description = "Modifies the scoreboard",
   category = ModuleCategory.RENDER
)
public class ScoreboardModule extends Module {
   public BooleanValue settingHideRedScore = ValueBuilder.create(this, "Hide Red Score").defaultValue(true).build().asBoolean();
   public FloatValue settingDown = ValueBuilder.create(this, "Down").defaultValue(120.0F).increment(1.0F).minimum(0.0F).maximum(300.0F).build().asFloat();
}
