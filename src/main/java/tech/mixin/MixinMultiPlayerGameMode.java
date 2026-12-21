package tech.mixin;

import a.NavenClient;
import a.UseItemPacketEvent;
import a.AttackEntityEvent;
import a.Event;
import a.EventPhase;
import a.BlockInteractionEvent;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({MultiPlayerGameMode.class})
public class MixinMultiPlayerGameMode {
   @Redirect(
      method = {"startPrediction"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;send(Lnet/minecraft/network/protocol/Packet;)V"
      )
   )
   public void onSendPacket(ClientPacketListener paramClientPacketListener, Packet<?> paramPacket) {
      if (paramPacket instanceof ServerboundUseItemPacket) {
         UseItemPacketEvent localUseItemPacketEvent = new UseItemPacketEvent(paramPacket);
         NavenClient.getInstance().getEventBus().post((Event)localUseItemPacketEvent);
         if (localUseItemPacketEvent.isCancelled()) {
            return;
         }

         paramClientPacketListener.send(localUseItemPacketEvent.getPacket());
      } else {
         paramClientPacketListener.send(paramPacket);
      }
   }

   @Inject(
      method = {"startDestroyBlock"},
      at = {@At("HEAD")}
   )
   public void onStartDestroyBlock(BlockPos paramBlockPos, Direction paramDirection, CallbackInfoReturnable<Boolean> paramCallbackInfoReturnable) {
      NavenClient.getInstance().getEventBus().post((Event)(new BlockInteractionEvent(paramBlockPos, paramDirection)));
   }

   @Inject(
      method = {"attack(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/entity/Entity;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void onAttackPre(Player paramPlayer, Entity paramEntity, CallbackInfo paramCallbackInfo) {
      AttackEntityEvent localAttackEntityEvent = new AttackEntityEvent(paramEntity, EventPhase.PRE);
      NavenClient.getInstance().getEventBus().post((Event)localAttackEntityEvent);
      if (localAttackEntityEvent.isCancelled()) {
         paramCallbackInfo.cancel();
      }
   }

   @Inject(
      method = {"attack(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/entity/Entity;)V"},
      at = {@At("RETURN")}
   )
   public void onAttackPost(Player paramPlayer, Entity paramEntity, CallbackInfo paramCallbackInfo) {
      NavenClient.getInstance().getEventBus().post((Event)(new AttackEntityEvent(paramEntity, EventPhase.POST)));
   }
}
