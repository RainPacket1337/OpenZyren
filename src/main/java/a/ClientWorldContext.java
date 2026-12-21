package a;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientGamePacketListener;

final class ClientWorldContext {
   final ClientGamePacketListener a;
   final ClientLevel clientLevel;
   final LocalPlayer localPlayer;

   ClientWorldContext(ClientGamePacketListener paramClientGamePacketListener, ClientLevel paramClientLevel, LocalPlayer paramLocalPlayer) {
      this.a = paramClientGamePacketListener;
      this.clientLevel = paramClientLevel;
      this.localPlayer = paramLocalPlayer;
   }
}
