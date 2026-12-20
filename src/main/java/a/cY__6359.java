package a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class cY__6359 {
   private final List<NamedComponent> a = new ArrayList<>();
   private final Map<String, NamedComponent> b = new HashMap<>();

   public void a(NamedComponent var1) {
      this.a.add(var1);
      this.b.put(var1.b().toLowerCase(), var1);
   }

   public NamedComponent a(String var1) {
      return this.b.get(var1.toLowerCase());
   }

   public List<NamedComponent> a() {
      return this.a;
   }
}
