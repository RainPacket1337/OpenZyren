package a;

import java.util.HashMap;
import java.util.List;

class ef extends HashMap<ModuleCategory, List<Module>> {
   final el b;

   ef(el var1) {
      this.b = var1;

      for (ModuleCategory var5 : ModuleCategory.values()) {
         this.put(var5, NavenClient.b().h().a(var5));
      }
   }
}
