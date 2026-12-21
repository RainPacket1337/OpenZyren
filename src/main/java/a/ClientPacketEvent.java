package a;

import net.minecraft.network.protocol.Packet;

public class ClientPacketEvent implements Event {
   private Packet<?> packet;

   public Packet<?> getPacket() {
      return this.packet;
   }

   public void setPacket(Packet<?> paramPacket) {
      this.packet = paramPacket;
   }

   public ClientPacketEvent(Packet<?> paramPacket) {
      this.packet = paramPacket;
   }
}
