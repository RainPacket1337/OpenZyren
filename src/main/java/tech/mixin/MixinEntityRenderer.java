package tech.mixin;

import a.NameProtectModule;
import a.NameTagsModule;
import a.NavenClient;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({EntityRenderer.class})
public class MixinEntityRenderer<T extends Entity, S extends EntityRenderState> {
   @Inject(
      method = {"extractRenderState(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/client/renderer/entity/state/EntityRenderState;F)V"},
      at = {@At("RETURN")}
   )
   private void naven$hideOrProtectNameTag(T var1, S var2, float var3, CallbackInfo var4) {
      if (var1 instanceof Player && NavenClient.b().h().a(NameTagsModule.class).m()) {
         var2.nameTag = null;
      } else {
         var2.nameTag = NameProtectModule.a(var1, var2.nameTag);
      }
   }
}
