package a;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ThrownEnderpearl;
import net.minecraft.world.phys.Vec3;

class PearlLandingPrediction {
   final UUID uuid;
   private final Vec3 c;
   private final int d;
   private final int e;
   private final String f;
   private int g;
   ClientVector2 screenPosition;
   final List<String> i;
   private float j;
   float k;
   float l;
   float m;
   float n;
   final PearlPredictionModule o;

   PearlLandingPrediction(PearlPredictionModule paramPearlPredictionModule, ThrownEnderpearl paramThrownEnderpearl) {
      this.o = paramPearlPredictionModule;
      this.i = new ArrayList<>();
      this.uuid = paramThrownEnderpearl.getUUID();
      this.e = paramThrownEnderpearl.tickCount;
      Object[] localObjectArray = EnderPearlPhysics.a(paramThrownEnderpearl, PearlPredictionModule.s().level);
      this.c = (Vec3)localObjectArray[0];
      this.d = (Integer)localObjectArray[1];
      this.g = this.d;
      Entity localEntity = paramThrownEnderpearl.getOwner();
      String localString;
      if (localEntity != null) {
         localString = localEntity.getName().getString();
      } else {
         boolean localBoolean = PearlPredictionModule.t().player != null && paramPearlPredictionModule.r.contains(this.uuid);
         localString = localBoolean ? PearlPredictionModule.u().player.getName().getString() : "Unknown";
      }

      this.f = NameProtectModule.d(localString);
   }

   void a(ThrownEnderpearl paramThrownEnderpearl) {
      int localInt = Math.max(0, paramThrownEnderpearl.tickCount - this.e);
      this.g = Math.max(0, this.d - localInt);
   }

   void a(float paramFloat) {
      if (this.c == null) {
         this.k = 0.0F;
         this.l = 0.0F;
      } else {
         this.screenPosition = WorldProjectionUtils.a(this.c.x, this.c.y, this.c.z, paramFloat);
         if (this.screenPosition != null && this.screenPosition.x != Float.MAX_VALUE && this.screenPosition.y != Float.MAX_VALUE) {
            this.i.clear();
            this.i.add("Thrown by: " + this.f);
            this.i.add(String.format("Lands in: %.1f s", (double)this.g / 20.0));
            this.i
               .add(
                  String.format(
                     "Distance: %.1f m", PearlPredictionModule.v().player == null ? 0.0 : PearlPredictionModule.w().player.position().distanceTo(this.c)
                  )
               );
            float localFloat = (float)FontRegistry.c.a(true, (double)this.o.settingHUDSize.getValue());
            this.j = localFloat * 0.875F * (float)(this.i.size() - 1) + localFloat;
            float localFloat2 = 0.0F;

            for (String localString : this.i) {
               localFloat2 = Math.max(localFloat2, FontRegistry.c.a(localString, (double)this.o.settingHUDSize.getValue()));
            }

            this.k = localFloat2 + 8.0F;
            this.l = this.j + 4.0F;
            this.m = this.screenPosition.x - this.k / 2.0F;
            this.n = this.screenPosition.y - this.l / 2.0F;
         } else {
            this.k = 0.0F;
            this.l = 0.0F;
         }
      }
   }

   void a() {
      this.k = 0.0F;
      this.l = 0.0F;
   }
}

