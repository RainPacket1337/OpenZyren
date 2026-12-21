package a;

import java.util.HashMap;
import java.util.List;

class CategoryModuleMap extends HashMap<ModuleCategory, List<Module>> {
   final ClickGuiScreen b;

   CategoryModuleMap(ClickGuiScreen paramClickGuiScreen) {
      this.b = paramClickGuiScreen;

      for (ModuleCategory localModuleCategory : ModuleCategory.values()) {
         this.put(localModuleCategory, NavenClient.getInstance().getModuleManager().getModulesByCategory(localModuleCategory));
      }
   }
}
