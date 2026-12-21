package a;

import java.util.function.Consumer;

public final class EventSubscriptionFactory {
   private EventSubscriptionFactory() {
   }

   public static <T> EventSubscription<T> a(Object paramObject, Class<T> paramClass, short paramShort, Consumer<T> paramConsumer) {
      EventSubscription localEventSubscription = new EventSubscription(paramObject, paramClass, paramShort, paramConsumer);
      DispatchEventBus.a.a(localEventSubscription);
      return localEventSubscription;
   }
}
