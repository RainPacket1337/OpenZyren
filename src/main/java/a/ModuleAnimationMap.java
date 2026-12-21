package a;

import java.util.HashMap;

class ModuleAnimationMap extends HashMap<Module, AnimatedFloat> {
   final ClickGuiScreen b;

   ModuleAnimationMap(ClickGuiScreen paramClickGuiScreen) {
      this.b = paramClickGuiScreen;

      for (Module localModule : NavenClient.getInstance().getModuleManager().getModules()) {
         this.put(localModule, new AnimatedFloat(0.0F));
      }
   }
}
