package a;

import java.util.concurrent.CopyOnWriteArrayList;

class EventSubscriberList extends CopyOnWriteArrayList<EventSubscriber> {
   private static final long b = 666L;
   final EventSubscriber c;
   final EventBus d;

   EventSubscriberList(EventBus paramEventBus, EventSubscriber paramEventSubscriber) {
      this.d = paramEventBus;
      this.c = paramEventSubscriber;
      this.add(this.c);
   }
}
