package navenlib.a.b;

import java.util.Iterator;
import java.util.List;

public interface ArrayValue extends Value, Iterable<Value> {
   int size();

   Value get(int paramInt);

   Value getOrNilValue(int paramInt);

   @Override
   Iterator<Value> iterator();

   List<Value> list();
}


