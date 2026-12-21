package a;

import net.minecraft.client.Options;
import net.minecraft.client.player.ClientInput;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;

public class CustomKeyboardInput extends ClientInput {
   private final Options a;
   private boolean b;

   public CustomKeyboardInput(Options paramOptions) {
      this.a = paramOptions;
      this.b = false;
   }

   public void tick() {
      this.keyPresses = new Input(
         this.a.keyUp.isDown(),
         this.a.keyDown.isDown(),
         this.a.keyLeft.isDown(),
         this.a.keyRight.isDown(),
         this.a.keyJump.isDown(),
         this.a.keyShift.isDown(),
         this.a.keySprint.isDown()
      );
      float localFloat = a(this.keyPresses.forward(), this.keyPresses.backward());
      float localFloat2 = a(this.keyPresses.left(), this.keyPresses.right());
      if (this.b) {
         localFloat = 0.0F;
         localFloat2 = 0.0F;
      }

      this.moveVector = new Vec2(localFloat2, localFloat);
   }

   public void a(boolean paramBoolean) {
      this.b = paramBoolean;
   }

   private static float a(boolean paramBoolean, boolean paramBoolean2) {
      if (paramBoolean == paramBoolean2) {
         return 0.0F;
      } else {
         return paramBoolean ? 1.0F : -1.0F;
      }
   }
}
