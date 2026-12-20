package tech.mixin;

import a.NavenClient;
import a.c2;
import a.cz__637a;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({KeyboardInput.class})
public class MixinKeyboardInput extends ClientInput {
   @Inject(
      at = {@At("TAIL")},
      method = {"tick"}
   )
   private void onTickTail(CallbackInfo var1) {
      Input var2 = this.keyPresses;
      float var3 = var2.forward() == var2.backward() ? 0.0F : (var2.forward() ? 1.0F : -1.0F);
      float var4 = var2.left() == var2.right() ? 0.0F : (var2.left() ? 1.0F : -1.0F);
      cz__637a var5 = new cz__637a(var3, var4, var2.jump(), var2.shift(), 0.3);
      NavenClient.b().c().a((c2)var5);
      var3 = var5.a();
      var4 = var5.b();
      this.keyPresses = new Input(var3 > 0.0F, var3 < 0.0F, var4 > 0.0F, var4 < 0.0F, var5.c(), var5.d(), var2.sprint());
      this.moveVector = new Vec2(var4, var3);
   }
}
