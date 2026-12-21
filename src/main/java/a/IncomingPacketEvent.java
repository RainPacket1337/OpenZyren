package a;

import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;

public class IncomingPacketEvent extends CancelableClientEvent {
   private Packet<ClientGamePacketListener> packet;

   public Packet<ClientGamePacketListener> getPacket() {
      return this.packet;
   }

   public void setPacket(Packet<ClientGamePacketListener> paramPacket) {
      this.packet = paramPacket;
   }

   public IncomingPacketEvent(Packet<ClientGamePacketListener> paramPacket) {
      this.packet = paramPacket;
   }
}
