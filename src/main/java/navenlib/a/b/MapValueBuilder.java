package navenlib.a.b;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class MapValueBuilder {
   private final Map<Value, Value> b = new LinkedHashMap<>();

   public MapValue b() {
      return ValueFactory.b(this.b);
   }

   public MapValueBuilder b(Entry<? extends Value, ? extends Value> paramEntry) {
      this.b((Value)paramEntry.getKey(), (Value)paramEntry.getValue());
      return this;
   }

   public MapValueBuilder b(Value paramValue, Value paramValue2) {
      this.b.put(paramValue, paramValue2);
      return this;
   }

   public MapValueBuilder b(Iterable<? extends Entry<? extends Value, ? extends Value>> paramIterable) {
      for (Entry localEntry : paramIterable) {
         this.b((Value)localEntry.getKey(), (Value)localEntry.getValue());
      }

      return this;
   }

   public MapValueBuilder b(Map<? extends Value, ? extends Value> paramMap) {
      for (Entry localEntry : paramMap.entrySet()) {
         this.b(localEntry);
      }

      return this;
   }
}


