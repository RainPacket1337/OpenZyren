package a;

public final class PacketDispatchEvent extends DispatchEvent {
   private final PacketDirection direction;
   private final Object packet;

   public PacketDispatchEvent(PacketDirection paramPacketDirection, Object paramObject) {
      this.direction = paramPacketDirection;
      this.packet = paramObject;
   }

   public PacketDirection getDirection() {
      return this.direction;
   }

   public Object getPacket() {
      return this.packet;
   }
}
