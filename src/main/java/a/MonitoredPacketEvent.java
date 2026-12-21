package a;

import net.minecraft.network.protocol.Packet;

public class MonitoredPacketEvent extends CancelableClientEvent {
   private final EventPhase phase;
   private Packet<?> packet;

   public EventPhase getPhase() {
      return this.phase;
   }

   public Packet<?> getPacket() {
      return this.packet;
   }

   public void setPacket(Packet<?> paramPacket) {
      this.packet = paramPacket;
   }

   public MonitoredPacketEvent(EventPhase paramEventPhase, Packet<?> paramPacket) {
      this.phase = paramEventPhase;
      this.packet = paramPacket;
   }
}
