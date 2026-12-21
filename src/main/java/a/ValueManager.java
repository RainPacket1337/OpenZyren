package a;

import java.util.ArrayList;
import java.util.List;

public class ValueManager {
   private final List<Value> values = new ArrayList<>();

   public void register(Value paramValue) {
      this.values.add(paramValue);
   }

   public List<Value> getValues(NamedComponent paramNamedComponent) {
      ArrayList localArrayList = new ArrayList();

      for (Value localValue : this.values) {
         if (localValue.getOwner() == paramNamedComponent) {
            localArrayList.add(localValue);
         }
      }

      return localArrayList;
   }

   public Value getValue(NamedComponent paramNamedComponent, String paramString) {
      for (Value localValue : this.values) {
         if (localValue.getOwner() == paramNamedComponent && localValue.getName().equals(paramString)) {
            return localValue;
         }
      }

      throw new ValueNotFoundException();
   }

   public List<Value> getAllValues() {
      return this.values;
   }
}
