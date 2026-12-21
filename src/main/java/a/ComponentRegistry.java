package a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ComponentRegistry {
   private final List<NamedComponent> components = new ArrayList<>();
   private final Map<String, NamedComponent> componentsByName = new HashMap<>();

   public void register(NamedComponent paramNamedComponent) {
      this.components.add(paramNamedComponent);
      this.componentsByName.put(paramNamedComponent.getName().toLowerCase(), paramNamedComponent);
   }

   public NamedComponent getComponent(String paramString) {
      return this.componentsByName.get(paramString.toLowerCase());
   }

   public List<NamedComponent> getComponents() {
      return this.components;
   }
}
