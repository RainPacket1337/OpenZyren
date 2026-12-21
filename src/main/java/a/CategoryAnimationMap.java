package a;

import java.util.HashMap;

class CategoryAnimationMap extends HashMap<ModuleCategory, AnimatedFloat> {
   final ClickGuiScreen b;

   CategoryAnimationMap(ClickGuiScreen paramClickGuiScreen) {
      this.b = paramClickGuiScreen;

      for (ModuleCategory localModuleCategory : ModuleCategory.values()) {
         this.put(localModuleCategory, new AnimatedFloat(0.0F));
      }
   }
}
