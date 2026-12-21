package a;

public enum PacketDirection {
   SEND,
   RECEIVE;

   private static final PacketDirection[] b = a();

   private static PacketDirection[] a() {
      return new PacketDirection[]{SEND, RECEIVE};
   }
}
