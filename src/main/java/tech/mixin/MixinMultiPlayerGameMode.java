package tech.mixin;

import a.NavenClient;
import a.T__54;
import a.W__57;
import a.c2;
import a.n__6e;
import a.w__77;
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
   public void onSendPacket(ClientPacketListener var1, Packet<?> var2) {
      if (var2 instanceof ServerboundUseItemPacket) {
         T__54 var3 = new T__54(var2);
         NavenClient.b().c().a((c2)var3);
         if (var3.b()) {
            return;
         }

         var1.send(var3.c());
      } else {
         var1.send(var2);
      }
   }

   @Inject(
      method = {"startDestroyBlock"},
      at = {@At("HEAD")}
   )
   public void onStartDestroyBlock(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      NavenClient.b().c().a((c2)(new w__77(var1, var2)));
   }

   @Inject(
      method = {"attack(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/entity/Entity;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void onAttackPre(Player var1, Entity var2, CallbackInfo var3) {
      W__57 var4 = new W__57(var2, n__6e.PRE);
      NavenClient.b().c().a((c2)var4);
      if (var4.b()) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"attack(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/entity/Entity;)V"},
      at = {@At("RETURN")}
   )
   public void onAttackPost(Player var1, Entity var2, CallbackInfo var3) {
      NavenClient.b().c().a((c2)(new W__57(var2, n__6e.POST)));
   }
}
