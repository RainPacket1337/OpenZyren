package a;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ThrownEnderpearl;
import net.minecraft.world.phys.Vec3;

class b2 {
   final UUID b;
   private final Vec3 c;
   private final int d;
   private final int e;
   private final String f;
   private int g;
   bh__6268 h;
   final List<String> i;
   private float j;
   float k;
   float l;
   float m;
   float n;
   final PearlPredictionModule o;

   b2(PearlPredictionModule var1, ThrownEnderpearl var2) {
      this.o = var1;
      this.i = new ArrayList<>();
      this.b = var2.getUUID();
      this.e = var2.tickCount;
      Object[] var3 = ce__6365.a(var2, PearlPredictionModule.s().level);
      this.c = (Vec3)var3[0];
      this.d = (Integer)var3[1];
      this.g = this.d;
      Entity var4 = var2.getOwner();
      String var5;
      if (var4 != null) {
         var5 = var4.getName().getString();
      } else {
         boolean var6 = PearlPredictionModule.t().player != null && var1.r.contains(this.b);
         var5 = var6 ? PearlPredictionModule.u().player.getName().getString() : "Unknown";
      }

      this.f = NameProtectModule.d(var5);
   }

   void a(ThrownEnderpearl var1) {
      int var2 = Math.max(0, var1.tickCount - this.e);
      this.g = Math.max(0, this.d - var2);
   }

   void a(float var1) {
      if (this.c == null) {
         this.k = 0.0F;
         this.l = 0.0F;
      } else {
         this.h = dw__6477.a(this.c.x, this.c.y, this.c.z, var1);
         if (this.h != null && this.h.a != Float.MAX_VALUE && this.h.b != Float.MAX_VALUE) {
            this.i.clear();
            this.i.add("Thrown by: " + this.f);
            this.i.add(String.format("Lands in: %.1f s", (double)this.g / 20.0));
            this.i
               .add(
                  String.format(
                     "Distance: %.1f m", PearlPredictionModule.v().player == null ? 0.0 : PearlPredictionModule.w().player.position().distanceTo(this.c)
                  )
               );
            float var2 = (float)bl__626c.c.a(true, (double)this.o.p.p());
            this.j = var2 * 0.875F * (float)(this.i.size() - 1) + var2;
            float var3 = 0.0F;

            for (String var5 : this.i) {
               var3 = Math.max(var3, bl__626c.c.a(var5, (double)this.o.p.p()));
            }

            this.k = var3 + 8.0F;
            this.l = this.j + 4.0F;
            this.m = this.h.a - this.k / 2.0F;
            this.n = this.h.b - this.l / 2.0F;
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

