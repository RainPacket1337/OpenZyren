package a;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.options.LanguageSelectScreen;
import tech.naven.c.a.b;

class bC__6243 {
   bC__6243(bI__6249 var1) {
   }

   @b
   public void a(Z__5a var1) {
      if (var1.c() == n__6e.PRE) {
         Minecraft.getInstance().setScreen(new LanguageSelectScreen(null, Minecraft.getInstance().options, Minecraft.getInstance().getLanguageManager()));
         NavenClient.b().c().b(this);
      }
   }
}
