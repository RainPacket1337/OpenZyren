package a;

import java.awt.Color;
import java.util.Set;
import net.minecraft.world.entity.Entity;

public class BaseProjectileProfile implements ProjectileProfile {
   private final Color color;
   private final Set<Class<?>> b;

   public BaseProjectileProfile(Set<Class<?>> paramSet) {
      this(paramSet, new Color(255, 255, 255));
   }

   public BaseProjectileProfile(Set<Class<?>> paramSet, Color paramColor) {
      this.b = paramSet;
      this.color = paramColor;
   }

   @Override
   public Color a(Object paramObject) {
      return this.color;
   }

   @Override
   public boolean a(Entity paramEntity) {
      for (Class localClass : this.b) {
         if (localClass.isInstance(paramEntity)) {
            return true;
         }
      }

      return false;
   }
}
