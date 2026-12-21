package a;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class DispatchEventBus {
   public static final DispatchEventBus a = new DispatchEventBus();
   private final List<EventSubscription<?>> b = new ArrayList<>();

   private DispatchEventBus() {
   }

   public synchronized <T> void a(EventSubscription<T> paramEventSubscription) {
      this.b.removeIf(candidate -> DispatchEventBus.a(paramEventSubscription, candidate));
      this.b.add(paramEventSubscription);
      this.b.sort(Comparator.comparingInt(DispatchEventBus::b));
   }

   public synchronized void a(Object paramObject) {
      this.b.removeIf(candidate -> DispatchEventBus.a(paramObject, candidate));
   }

   public void a(DispatchEvent paramDispatchEvent) {
      ArrayList localArrayList;
      synchronized (this) {
         localArrayList = new ArrayList<>(this.b);
      }

      for (EventSubscription localEventSubscription : (Iterable<EventSubscription>)localArrayList) {
         if (localEventSubscription.b.isInstance(paramDispatchEvent)) {
            try {
               localEventSubscription.d.accept(paramDispatchEvent);
            } catch (Throwable caughtThrowable) {
            }
         }
      }
   }

   private static boolean a(Object paramObject, EventSubscription paramEventSubscription) {
      return paramEventSubscription.a == paramObject;
   }

   private static int b(EventSubscription paramEventSubscription) {
      return paramEventSubscription.c;
   }

   private static boolean a(EventSubscription paramEventSubscription, EventSubscription paramEventSubscription2) {
      return paramEventSubscription2.a == paramEventSubscription.a && paramEventSubscription2.b == paramEventSubscription.b;
   }
}


