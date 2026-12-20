package a;

import java.util.HashMap;

class ei extends HashMap<Module, bJ__624a> {
   final el b;

   ei(el var1) {
      this.b = var1;

      for (Module var3 : NavenClient.b().h().c()) {
         this.put(var3, new bJ__624a(0.0F, 255.0F));
      }
   }
}
