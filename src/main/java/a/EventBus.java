package a;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CopyOnWriteArrayList;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import tech.naven.c.a.Subscribe;

public final class EventBus {
   private static final Logger logger = LogManager.getLogger(EventBus.class);
   private final Map<Class<? extends Event>, List<EventSubscriber>> subscribers = new HashMap<>();

   public void register(Object paramObject) {
      for (Method localMethod : paramObject.getClass().getDeclaredMethods()) {
         if (!this.isInvalidSubscriber(localMethod)) {
            this.registerMethod(localMethod, paramObject);
         }
      }
   }

   public void register(Object paramObject, Class<? extends Event> paramClass) {
      for (Method localMethod : paramObject.getClass().getDeclaredMethods()) {
         if (!this.isInvalidSubscriber(localMethod, paramClass)) {
            this.registerMethod(localMethod, paramObject);
         }
      }
   }

   public void unregister(Object paramObject) {
      for (List localList : this.subscribers.values()) {
         for (EventSubscriber localEventSubscriber : (Iterable<EventSubscriber>)localList) {
            if (localEventSubscriber.getListener().equals(paramObject)) {
               localList.remove(localEventSubscriber);
            }
         }
      }

      this.a(true);
   }

   public void unregister(Object paramObject, Class<? extends Event> paramClass) {
      if (this.subscribers.containsKey(paramClass)) {
         for (EventSubscriber localEventSubscriber : this.subscribers.get(paramClass)) {
            if (localEventSubscriber.getListener().equals(paramObject)) {
               this.subscribers.get(paramClass).remove(localEventSubscriber);
            }
         }

         this.a(true);
      }
   }

   private void registerMethod(Method paramMethod, Object paramObject) {
      Class localClass = paramMethod.getParameterTypes()[0];
      EventSubscriber localEventSubscriber = new EventSubscriber(paramObject, paramMethod, paramMethod.getAnnotation(Subscribe.class).value());
      if (!localEventSubscriber.getMethod().isAccessible()) {
         localEventSubscriber.getMethod().setAccessible(true);
      }

      if (this.subscribers.containsKey(localClass)) {
         if (!this.subscribers.get(localClass).contains(localEventSubscriber)) {
            this.subscribers.get(localClass).add(localEventSubscriber);
            this.b(localClass);
         }
      } else {
         this.subscribers.put(localClass, new EventSubscriberList(this, localEventSubscriber));
      }
   }

   public void a(Class<? extends Event> paramClass) {
      Iterator localIterator = this.subscribers.entrySet().iterator();

      while (localIterator.hasNext()) {
         if (((Class)((Entry)localIterator.next()).getKey()).equals(paramClass)) {
            localIterator.remove();
            break;
         }
      }
   }

   public void a(boolean paramBoolean) {
      Iterator localIterator = this.subscribers.entrySet().iterator();

      while (localIterator.hasNext()) {
         if (!paramBoolean || ((List)((Entry)localIterator.next()).getValue()).isEmpty()) {
            localIterator.remove();
         }
      }
   }

   private void b(Class<? extends Event> paramClass) {
      CopyOnWriteArrayList localCopyOnWriteArrayList = new CopyOnWriteArrayList();

      for (byte localByte : EventPriority.f) {
         for (EventSubscriber localEventSubscriber : this.subscribers.get(paramClass)) {
            if (localEventSubscriber.getPriority() == localByte) {
               localCopyOnWriteArrayList.add(localEventSubscriber);
            }
         }
      }

      this.subscribers.put(paramClass, localCopyOnWriteArrayList);
   }

   private boolean isInvalidSubscriber(Method paramMethod) {
      return paramMethod.getParameterTypes().length != 1 || !paramMethod.isAnnotationPresent(Subscribe.class);
   }

   private boolean isInvalidSubscriber(Method paramMethod, Class<? extends Event> paramClass) {
      return this.isInvalidSubscriber(paramMethod) || !paramMethod.getParameterTypes()[0].equals(paramClass);
   }

   public Event post(Event paramEvent) {
      List localList = this.subscribers.get(paramEvent.getClass());
      if (localList != null) {
         if (paramEvent instanceof CancellableEvent localCancellableEvent) {
            for (EventSubscriber localEventSubscriber : (Iterable<EventSubscriber>)localList) {
               this.invokeSubscriber(localEventSubscriber, paramEvent);
               if (localCancellableEvent.isCancelled()) {
                  break;
               }
            }
         } else {
            for (EventSubscriber localEventSubscriber2 : (Iterable<EventSubscriber>)localList) {
               this.invokeSubscriber(localEventSubscriber2, paramEvent);
            }
         }
      }

      return paramEvent;
   }

   private void invokeSubscriber(EventSubscriber paramEventSubscriber, Event paramEvent) {
      try {
         paramEventSubscriber.getMethod().invoke(paramEventSubscriber.getListener(), paramEvent);
      } catch (InvocationTargetException caughtInvocationTargetException) {
         Object localObject = caughtInvocationTargetException.getCause() == null ? caughtInvocationTargetException : caughtInvocationTargetException.getCause();
         logger.error("Failed to invoke " + paramEventSubscriber.method + " on " + paramEventSubscriber.listener, (Throwable)localObject);
      } catch (Exception caughtException) {
         logger.error("Failed to invoke " + paramEventSubscriber.method + " on " + paramEventSubscriber.listener, caughtException);
      }
   }
}


