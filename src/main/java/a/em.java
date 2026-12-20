package a;

import net.minecraft.client.Options;
import net.minecraft.client.player.ClientInput;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;

public class em extends ClientInput {
   private final Options a;
   private boolean b;

   public em(Options var1) {
      this.a = var1;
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
      float var1 = a(this.keyPresses.forward(), this.keyPresses.backward());
      float var2 = a(this.keyPresses.left(), this.keyPresses.right());
      if (this.b) {
         var1 = 0.0F;
         var2 = 0.0F;
      }

      this.moveVector = new Vec2(var2, var1);
   }

   public void a(boolean var1) {
      this.b = var1;
   }

   private static float a(boolean var0, boolean var1) {
      if (var0 == var1) {
         return 0.0F;
      } else {
         return var0 ? 1.0F : -1.0F;
      }
   }
}
