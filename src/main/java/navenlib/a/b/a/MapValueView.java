package navenlib.a.b.a;

import navenlib.a.b.Value;
import java.util.AbstractMap;
import java.util.Set;
import java.util.Map.Entry;

class MapValueView extends AbstractMap<Value, Value> {
   private final Value[] b;

   public MapValueView(Value[] paramValueArray) {
      this.b = paramValueArray;
   }

   @Override
   public Set<Entry<Value, Value>> entrySet() {
      return new MapEntrySet(this.b);
   }
}


