package a;

import java.lang.reflect.Method;

final class EventSubscriber {
   final Object listener;
   final Method method;
   private final byte priority;

   public EventSubscriber(Object paramObject, Method paramMethod, byte paramByte) {
      this.listener = paramObject;
      this.method = paramMethod;
      this.priority = paramByte;
   }

   public Object getListener() {
      return this.listener;
   }

   public Method getMethod() {
      return this.method;
   }

   public byte getPriority() {
      return this.priority;
   }
}
