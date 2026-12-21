package a;

import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "ClickGUI",
   category = ModuleCategory.RENDER,
   description = "The ClickGUI"
)
public class ClickGUIModule extends Module {
   ClickGuiScreen m = null;

   @Override
   protected void initializeModule() {
      super.initializeModule();
      this.setMouseBind(344);
   }

   @Override
   public void onEnable() {
      if (this.m == null) {
         this.m = new ClickGuiScreen();
      }

      minecraft.setScreen(this.m);
      this.toggle();
   }
}
