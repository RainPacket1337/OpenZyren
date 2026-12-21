package a;

import net.minecraft.network.chat.Component;

public class ScoreboardTextEvent implements Event {
   private Component text;

   public ScoreboardTextEvent(Component paramComponent) {
      this.text = paramComponent;
   }

   public Component getText() {
      return this.text;
   }

   public void setText(Component paramComponent) {
      this.text = paramComponent;
   }
}
