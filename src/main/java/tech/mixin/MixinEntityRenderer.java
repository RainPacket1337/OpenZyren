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
   private void naven$hideOrProtectNameTag(T paramValue, S paramValue2, float paramFloat, CallbackInfo paramCallbackInfo) {
      if (paramValue instanceof Player && NavenClient.getInstance().getModuleManager().getModule(NameTagsModule.class).isEnabled()) {
         paramValue2.nameTag = null;
      } else {
         paramValue2.nameTag = NameProtectModule.a(paramValue, paramValue2.nameTag);
      }
   }
}
