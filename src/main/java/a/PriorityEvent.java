package a;

public abstract class PriorityEvent implements Event, Prioritized {
   private final byte priority;

   protected PriorityEvent(byte paramByte) {
      this.priority = paramByte;
   }

   @Override
   public byte a() {
      return this.priority;
   }
}
