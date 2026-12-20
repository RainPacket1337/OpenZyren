package a;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientGamePacketListener;

final class J__4a {
   final ClientGamePacketListener a;
   final ClientLevel b;
   final LocalPlayer c;

   J__4a(ClientGamePacketListener var1, ClientLevel var2, LocalPlayer var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
   }
}
