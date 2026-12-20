package a;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.entity.animal.AbstractGolem;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Squid;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "AimAssist",
   c = "Automatically aims at the nearest entity",
   d = ModuleCategory.COMBAT
)
public class AimAssistModule extends Module {
   cl__636c m = cI__6349.a(this, "Attack Player").a(true).a().c();
   cl__636c o = cI__6349.a(this, "Attack Invisible").a(false).a().c();
   cl__636c p = cI__6349.a(this, "Attack Animals").a(false).a().c();
   cl__636c q = cI__6349.a(this, "Attack Mobs").a(false).a().c();
   cl__636c r = cI__6349.a(this, "Click Only").a(true).a().c();
   cl__636c s = cI__6349.a(this, "Slient Aim").a(true).a().c();
   cm__636d t = cI__6349.a(this, "Rotation Speed").a(10.0F).d(1.0F).b(1.0F).c(90.0F).a().d();
   cm__636d u = cI__6349.a(this, "Aim Range").a(5.0F).d(0.1F).b(1.0F).c(6.0F).a().d();
   cm__636d v = cI__6349.a(this, "FoV").a(360.0F).d(1.0F).b(10.0F).c(360.0F).a().d();
   ck__636b w = cI__6349.a(this, "Priority").a("Health", "FoV", "Range", "None").a().f();
   public bh__6268 x = new bh__6268();
   public boolean y = false;
   public boolean z = this.s.g;

   @b
   public void a(dQ__6451 var1) {
      if (var1.a() == n__6e.PRE && b.player != null) {
         if (this.r.g && !b.options.keyAttack.isDown()) {
            this.y = false;
            return;
         }

         Entity var2 = this.c();
         float var3;
         float var4;
         if (var2 != null) {
            bh__6268 var5 = dG__6447.c(var2);
            var3 = b.player.getYRot() + dG__6447.a(var5.c(), b.player.getYRot());
            var4 = var5.d();
            this.y = true;
         } else {
            var3 = b.player.getYRot();
            var4 = b.player.getXRot();
            if (this.x.c() % 360.0F == var3 % 360.0F) {
               this.y = false;
            }
         }

         if (this.y) {
            this.x.a(dG__6447.a(this.t.p(), this.x.c(), var3));
            this.x.b(var4);
         } else {
            this.x.a(var3);
            this.x.b(var4);
         }
      }
   }

   public boolean a(Entity var1) {
      if (var1 == b.player) {
         return false;
      } else if (var1 instanceof LivingEntity var2) {
         if (var2 instanceof en) {
            return false;
         } else {
            AntiBotsModule var3 = (AntiBotsModule)NavenClient.b().h().a(AntiBotsModule.class);
            if (var3 == null || !var3.m() || !AntiBotsModule.b(var1) && !AntiBotsModule.a(var1)) {
               if (TeamsModule.a(var2)) {
                  return false;
               } else if (cG__6347.a(var2)) {
                  return false;
               } else if (var2.isDeadOrDying() || var2.getHealth() <= 0.0F) {
                  return false;
               } else if (var1 instanceof ArmorStand) {
                  return false;
               } else if (var1.isInvisible() && !this.o.l()) {
                  return false;
               } else if (var1 instanceof Player && !this.m.l()) {
                  return false;
               } else if (!(var1 instanceof Player) || !((double)var1.getBbWidth() < 0.5) && !var2.isSleeping()) {
                  if ((var1 instanceof Mob || var1 instanceof Slime || var1 instanceof Bat || var1 instanceof AbstractGolem) && !this.q.l()) {
                     return false;
                  } else if ((var1 instanceof Animal || var1 instanceof Squid) && !this.p.l()) {
                     return false;
                  } else {
                     return var1 instanceof Villager && !this.p.l() ? false : !(var1 instanceof Player) || !var1.isSpectator();
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public boolean b(Entity var1) {
      if (!this.a(var1)) {
         return false;
      } else {
         Vec3 var2 = dG__6447.a(b.player.getEyePosition(), var1.getBoundingBox());
         if (var2.distanceTo(b.player.getEyePosition()) > (double)this.u.p()) {
            return false;
         } else {
            boolean var3 = dG__6447.a(var1, this.v.p() / 2.0F);
            if (var1.getName().getString().equals("Standing")) {
               System.out.println(var3);
            }

            return var3;
         }
      }
   }

   private Entity c() {
      Stream<Entity> var1 = StreamSupport.<Entity>stream(b.level.entitiesForRendering().spliterator(), true).filter(AimAssistModule::f).filter(this::b);
      List<Entity> var2 = var1.collect(Collectors.toList());
      if (this.w.b("Range")) {
         var2.sort(Comparator.comparingDouble(AimAssistModule::e));
      } else if (this.w.b("FoV")) {
         var2.sort(Comparator.comparingDouble(AimAssistModule::d));
      } else if (this.w.b("Health")) {
         var2.sort(Comparator.comparingDouble(AimAssistModule::c));
      }

      return var2.isEmpty() ? null : (Entity)var2.get(0);
   }

   private static double c(Entity var0) {
      return var0 instanceof LivingEntity var1 ? (double)var1.getHealth() : 0.0;
   }

   private static double d(Entity var0) {
      return (double)dG__6447.c(cP__6350.c.a, dG__6447.c(var0).a);
   }

   private static double e(Entity var0) {
      return (double)var0.distanceTo(b.player);
   }

   private static boolean f(Entity var0) {
      return var0 instanceof Entity;
   }
}

