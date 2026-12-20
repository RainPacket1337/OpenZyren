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
import tech.naven.c.a.b;

public final class bM__624d {
   private static final Logger a = LogManager.getLogger(bM__624d.class);
   private final Map<Class<? extends c2>, List<bN__624e>> b = new HashMap<>();

   public void a(Object var1) {
      for (Method var5 : var1.getClass().getDeclaredMethods()) {
         if (!this.a(var5)) {
            this.a(var5, var1);
         }
      }
   }

   public void a(Object var1, Class<? extends c2> var2) {
      for (Method var6 : var1.getClass().getDeclaredMethods()) {
         if (!this.a(var6, var2)) {
            this.a(var6, var1);
         }
      }
   }

   public void b(Object var1) {
      for (List var3 : this.b.values()) {
         for (bN__624e var5 : (Iterable<bN__624e>)var3) {
            if (var5.a().equals(var1)) {
               var3.remove(var5);
            }
         }
      }

      this.a(true);
   }

   public void b(Object var1, Class<? extends c2> var2) {
      if (this.b.containsKey(var2)) {
         for (bN__624e var4 : this.b.get(var2)) {
            if (var4.a().equals(var1)) {
               this.b.get(var2).remove(var4);
            }
         }

         this.a(true);
      }
   }

   private void a(Method var1, Object var2) {
      Class var3 = var1.getParameterTypes()[0];
      bN__624e var4 = new bN__624e(var2, var1, var1.getAnnotation(b.class).value());
      if (!var4.b().isAccessible()) {
         var4.b().setAccessible(true);
      }

      if (this.b.containsKey(var3)) {
         if (!this.b.get(var3).contains(var4)) {
            this.b.get(var3).add(var4);
            this.b(var3);
         }
      } else {
         this.b.put(var3, new ed(this, var4));
      }
   }

   public void a(Class<? extends c2> var1) {
      Iterator var2 = this.b.entrySet().iterator();

      while (var2.hasNext()) {
         if (((Class)((Entry)var2.next()).getKey()).equals(var1)) {
            var2.remove();
            break;
         }
      }
   }

   public void a(boolean var1) {
      Iterator var2 = this.b.entrySet().iterator();

      while (var2.hasNext()) {
         if (!var1 || ((List)((Entry)var2.next()).getValue()).isEmpty()) {
            var2.remove();
         }
      }
   }

   private void b(Class<? extends c2> var1) {
      CopyOnWriteArrayList var2 = new CopyOnWriteArrayList();

      for (byte var6 : dC__6443.f) {
         for (bN__624e var8 : this.b.get(var1)) {
            if (var8.c() == var6) {
               var2.add(var8);
            }
         }
      }

      this.b.put(var1, var2);
   }

   private boolean a(Method var1) {
      return var1.getParameterTypes().length != 1 || !var1.isAnnotationPresent(b.class);
   }

   private boolean a(Method var1, Class<? extends c2> var2) {
      return this.a(var1) || !var1.getParameterTypes()[0].equals(var2);
   }

   public c2 a(c2 var1) {
      List var2 = this.b.get(var1.getClass());
      if (var2 != null) {
         if (var1 instanceof dx__6478 var3) {
            for (bN__624e var5 : (Iterable<bN__624e>)var2) {
               this.a(var5, var1);
               if (var3.b()) {
                  break;
               }
            }
         } else {
            for (bN__624e var7 : (Iterable<bN__624e>)var2) {
               this.a(var7, var1);
            }
         }
      }

      return var1;
   }

   private void a(bN__624e var1, c2 var2) {
      try {
         var1.b().invoke(var1.a(), var2);
      } catch (InvocationTargetException var5) {
         Object var4 = var5.getCause() == null ? var5 : var5.getCause();
         a.error("Failed to invoke " + var1.b + " on " + var1.a, (Throwable)var4);
      } catch (Exception var6) {
         a.error("Failed to invoke " + var1.b + " on " + var1.a, var6);
      }
   }
}

