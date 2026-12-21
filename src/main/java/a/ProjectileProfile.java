package a;

import java.awt.Color;
import net.minecraft.world.entity.Entity;

public interface ProjectileProfile {
   Color a(Object paramObject);

   default float a() {
      return 0.125F;
   }

   boolean a(Entity paramEntity);

   default float b() {
      return 0.25F;
   }

   default float c() {
      return 0.03F;
   }
}
