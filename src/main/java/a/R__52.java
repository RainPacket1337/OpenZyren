package a;

import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;

public class R__52 extends N__4e {
   private Packet<ClientGamePacketListener> b;

   public Packet<ClientGamePacketListener> c() {
      return this.b;
   }

   public void a(Packet<ClientGamePacketListener> var1) {
      this.b = var1;
   }

   public R__52(Packet<ClientGamePacketListener> var1) {
      this.b = var1;
   }
}
