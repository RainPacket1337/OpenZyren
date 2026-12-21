package a;

import java.util.HashMap;

class SettingAnimationMap extends HashMap<Value, AnimatedFloat> {
   final ClickGuiScreen b;

   SettingAnimationMap(ClickGuiScreen paramClickGuiScreen) {
      this.b = paramClickGuiScreen;

      for (Value localValue : NavenClient.getInstance().getValueManager().getAllValues()) {
         this.put(localValue, new AnimatedFloat(0.0F));
      }
   }
}
