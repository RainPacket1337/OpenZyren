package a;

import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import tech.naven.c.a.Subscribe;

class PendingKeyBinding {
   final Module a;
   final String b;

   PendingKeyBinding(BindCommand paramBindCommand, Module paramModule, String paramString) {
      this.a = paramModule;
      this.b = paramString;
   }

   @Subscribe
   public void onClientKey(ClientKeyEvent paramClientKeyEvent) {
      if (paramClientKeyEvent.isPressed()) {
         this.a.setMouseBind(paramClientKeyEvent.getKeyCode());
         Key localKey = Type.KEYSYM.getOrCreate(paramClientKeyEvent.getKeyCode());
         String localString = localKey.getDisplayName().getString().toUpperCase();
         ChatMessages.a("Bound " + this.b + " to " + localString + ".");
         NavenClient.getInstance().getEventBus().unregister(this);
         NavenClient.getInstance().getConfigManager().d();
      }
   }
}
