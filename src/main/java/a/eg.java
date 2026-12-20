package a;

import java.util.HashMap;

class eg extends HashMap<ModuleCategory, bJ__624a> {
   final el b;

   eg(el var1) {
      this.b = var1;

      for (ModuleCategory var5 : ModuleCategory.values()) {
         this.put(var5, new bJ__624a(0.0F));
      }
   }
}
