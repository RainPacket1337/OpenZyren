package a;

import java.util.HashMap;

class CategoryHoverAnimationMap extends HashMap<ModuleCategory, AnimatedFloat> {
   final ClickGuiScreen b;

   CategoryHoverAnimationMap(ClickGuiScreen paramClickGuiScreen) {
      this.b = paramClickGuiScreen;

      for (ModuleCategory localModuleCategory : ModuleCategory.values()) {
         this.put(localModuleCategory, new AnimatedFloat(0.0F));
      }
   }
}
