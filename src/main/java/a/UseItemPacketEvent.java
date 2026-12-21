package a;

import net.minecraft.network.protocol.Packet;

public class UseItemPacketEvent extends CancelableClientEvent {
   private Packet<?> packet;

   public Packet<?> getPacket() {
      return this.packet;
   }

   public void setPacket(Packet<?> paramPacket) {
      this.packet = paramPacket;
   }

   public UseItemPacketEvent(Packet<?> paramPacket) {
      this.packet = paramPacket;
   }
}
