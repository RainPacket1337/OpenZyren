package a;

import java.util.HashMap;

class ModuleHoverAnimationMap extends HashMap<Module, AnimatedFloat> {
   final ClickGuiScreen b;

   ModuleHoverAnimationMap(ClickGuiScreen paramClickGuiScreen) {
      this.b = paramClickGuiScreen;

      for (Module localModule : NavenClient.getInstance().getModuleManager().getModules()) {
         this.put(localModule, new AnimatedFloat(0.0F, 255.0F));
      }
   }
}
