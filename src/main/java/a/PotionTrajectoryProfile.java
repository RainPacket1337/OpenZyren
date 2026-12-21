package a;

import java.awt.Color;
import java.util.Collections;
import java.util.HashSet;
import net.minecraft.world.entity.projectile.AbstractThrownPotion;

public class PotionTrajectoryProfile extends BaseProjectileProfile {
   public PotionTrajectoryProfile() {
      super(new HashSet<>(Collections.singleton(AbstractThrownPotion.class)), new Color(255, 66, 249));
   }

   @Override
   public float c() {
      return 0.05F;
   }
}
