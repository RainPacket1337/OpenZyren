package a;

import java.util.function.Consumer;

public final class EventSubscription<T> {
   public final Object a;
   public final Class<T> b;
   public final short c;
   public final Consumer<T> d;

   public EventSubscription(Object paramObject, Class<T> paramClass, short paramShort, Consumer<T> paramConsumer) {
      this.a = paramObject;
      this.b = paramClass;
      this.c = paramShort;
      this.d = paramConsumer;
   }
}
