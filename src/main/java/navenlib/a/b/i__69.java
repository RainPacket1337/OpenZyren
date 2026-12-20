package navenlib.a.b;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class i__69 {
   private final Map<g__67, g__67> b = new LinkedHashMap<>();

   public Q__51 b() {
      return h__68.b(this.b);
   }

   public i__69 b(Entry<? extends g__67, ? extends g__67> var1) {
      this.b((g__67)var1.getKey(), (g__67)var1.getValue());
      return this;
   }

   public i__69 b(g__67 var1, g__67 var2) {
      this.b.put(var1, var2);
      return this;
   }

   public i__69 b(Iterable<? extends Entry<? extends g__67, ? extends g__67>> var1) {
      for (Entry var3 : var1) {
         this.b((g__67)var3.getKey(), (g__67)var3.getValue());
      }

      return this;
   }

   public i__69 b(Map<? extends g__67, ? extends g__67> var1) {
      for (Entry var3 : var1.entrySet()) {
         this.b(var3);
      }

      return this;
   }
}


