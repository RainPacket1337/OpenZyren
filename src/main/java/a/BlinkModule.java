package a;

import java.awt.Color;
import java.util.Collections;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.Snowball;
import net.minecraft.world.entity.projectile.ThrownEgg;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "Blink",
   d = ModuleCategory.MOVEMENT,
   c = "Suspends all movement packets for teleporting!"
)
public class BlinkModule extends Module {
   private final A m = new A();
   private final z__7a o = new z__7a(Collections.singleton(ThrownEgg.class), new Color(255, 238, 154));
   private final z__7a p = new z__7a(Collections.singleton(Snowball.class), new Color(255, 255, 255));
   private static final int q = new Color(150, 45, 45, 255).getRGB();
   public static final Set<Class<?>> r = new ek();
   private final Queue<Packet<?>> s = new ConcurrentLinkedQueue<>();
   private final bJ__624a t = new bJ__624a(0.0F, 0.2F);
   public cm__636d u = cI__6349.a(this, "Release Ticks on Damage").b(0.0F).c(50.0F).a(20.0F).d(1.0F).a().d();
   public cm__636d v = cI__6349.a(this, "Release Speed (Tick)").b(3.0F).c(20.0F).a(10.0F).d(1.0F).a().d();
   public cm__636d w = cI__6349.a(this, "Max Ticks").b(10.0F).c(500.0F).a(200.0F).d(1.0F).a().d();
   public cm__636d x = cI__6349.a(this, "Player Distance").b(3.0F).c(10.0F).a(4.0F).d(0.1F).a().d();
   public cm__636d y = cI__6349.a(this, "TNT Distance").b(3.0F).c(10.0F).a(5.0F).d(0.1F).a().d();
   public cm__636d z = cI__6349.a(this, "Fake Player HitBoxes").b(0.0F).c(3.0F).a(0.2F).d(0.01F).a().d();
   private boolean A = false;
   private RemotePlayer B;
   private int C = 0;
   private int D = 0;

   private long c() {
      return this.s.stream().filter(BlinkModule::a).count();
   }

   private void a(ServerboundMovePlayerPacket var1) {
      this.B
         .moveOrInterpolateTo(
            new Vec3(var1.getX(this.B.getX()), var1.getY(this.B.getY()), var1.getZ(this.B.getZ())),
            var1.getYRot(this.B.getYRot()),
            var1.getXRot(this.B.getXRot())
         );
      if (var1.hasRotation()) {
         this.B.setYRot(var1.getYRot(this.B.getYRot()));
         this.B.setYHeadRot(var1.getYRot(this.B.getYRot()));
         this.B.setXRot(var1.getXRot(this.B.getXRot()));
      }
   }

   private void q() {
      while (!this.s.isEmpty()) {
         Packet var1 = this.s.poll();
         bk__626b.a(var1);
         if (var1 instanceof ServerboundMovePlayerPacket) {
            this.D++;
            this.a((ServerboundMovePlayerPacket)var1);
            break;
         }
      }
   }

   @Override
   public void e() {
      this.s.clear();
      this.C = 0;
      this.A = false;
      this.B = new en(b.player);
      this.B.setSprinting(b.player.isSprinting());
      b.level.addEntity(this.B);
   }

   @Override
   public void f() {
      if (this.B != null) {
         b.level.removeEntity(this.B.getId(), RemovalReason.DISCARDED);
         this.B = null;
      }
   }

   @b
   public void a(dz__647a var1) {
      int var2 = b.getWindow().getGuiScaledWidth() / 2 - 50;
      int var3 = b.getWindow().getGuiScaledHeight() / 2 + 15;
      this.t.a(true);
      dK__644b.b(var1.b(), (float)var2, (float)var3, 100.0F, 5.0F, 2.0F, Integer.MIN_VALUE);
      dK__644b.b(var1.b(), (float)var2, (float)var3, this.t.c, 5.0F, 2.0F, q);
   }

   private boolean a(double var1) {
      long var3 = b.level.players().stream().filter(candidate -> this.a(var1, candidate)).count();
      return var3 > 0L;
   }

   private boolean b(double var1) {
      Stream<Entity> var3 = StreamSupport.stream(b.level.entitiesForRendering().spliterator(), true);
      long var4 = var3.filter(candidate -> this.a(var1, candidate)).count();
      return var4 > 0L;
   }

   private boolean c(double var1) {
      for (Entity var4 : b.level.entitiesForRendering()) {
         Object var5;
         if (var4 instanceof Arrow) {
            var5 = this.m;
         } else if (var4 instanceof ThrownEgg) {
            var5 = this.o;
         } else {
            if (!(var4 instanceof Snowball)) {
               continue;
            }

            var5 = this.p;
         }

         if (var5 != null && this.a(var4, (dt__6474)var5, var1)) {
            return true;
         }
      }

      return false;
   }

   private boolean a(Entity var1, dt__6474 var2, double var3) {
      LocalPlayer var5 = b.player;
      ClientLevel var6 = b.level;
      double var7 = var1.getX();
      double var9 = var1.getY();
      double var11 = var1.getZ();
      double var13 = var1.getDeltaMovement().x;
      double var15 = var1.getDeltaMovement().y;
      double var17 = var1.getDeltaMovement().z;

      while (true) {
         float var19 = var2.a();
         float var20 = var2.b();
         AABB var21 = new AABB(var7 - (double)var19, var9, var11 - (double)var19, var7 + (double)var19, var9 + (double)var20, var11 + (double)var19);
         Vec3 var22 = new Vec3(var7, var9, var11);
         Vec3 var23 = new Vec3(var7 + var13, var9 + var15, var11 + var17);
         HitResult var24 = dA__6441.a(var22, var23, false, var1 instanceof Arrow, false, var1);
         List var25 = var6.getEntities(var5, var21.contract(var13, var15, var17).expandTowards(1.0, 1.0, 1.0).inflate(var3, var3, var3));
         if (var25.contains(this.B)) {
            return true;
         }

         var7 += var13;
         var9 += var15;
         var11 += var17;
         if (!var24.getType().equals(Type.MISS) || var9 < -128.0) {
            return false;
         }

         var13 *= var1.isInWater() ? 0.8 : 0.99;
         double var26 = var15 * (var1.isInWater() ? 0.8 : 0.99);
         var17 *= var1.isInWater() ? 0.8 : 0.99;
         var15 = var26 - (double)var2.c();
      }
   }

   private boolean r() {
      return this.b((double)this.y.p()) || this.a((double)this.x.p()) || this.c((double)this.z.p());
   }

   @Override
   public void a(boolean var1) {
      if (b.player != null) {
         if (var1) {
            super.a(true);
         } else if (!this.A) {
            this.A = true;
         } else if (this.s.isEmpty()) {
            super.a(false);
         }
      }
   }

   @b
   public void a(Z__5a var1) {
      if (var1.c() == n__6e.PRE && b.player != null) {
         this.a(this.c() + " Ticks Behind");
         this.t.a = Mth.clamp((float)this.c() / this.w.p() * 100.0F, 0.0F, 100.0F);
         this.D = 0;
         if (b.player.hurtTime == 10) {
            this.C = this.C + (int)this.u.p();
         }

         while ((float)this.D < this.v.p() && this.C > 0 && !this.s.isEmpty()) {
            this.q();
            this.C--;
         }

         while ((float)this.D < this.v.p() && this.r() && !this.s.isEmpty()) {
            this.q();
         }

         while ((float)this.D < this.v.p() && (float)this.c() >= this.w.p() && !this.s.isEmpty()) {
            this.q();
         }

         if (this.A) {
            while ((float)this.D < this.v.p() && !this.s.isEmpty()) {
               this.q();
            }

            if (this.s.isEmpty()) {
               this.a(false);
            }
         }
      }
   }

   @b(4)
   public void a(V__56 var1) {
      if (var1.c() == n__6e.SEND && b.player != null && !var1.b()) {
         if (r.contains(var1.e().getClass())) {
            return;
         }

         var1.a(true);
         this.s.offer(var1.e());
      }
   }

   private boolean a(double var1, Entity var3) {
      return var3 instanceof PrimedTnt && (double)this.B.distanceTo(var3) <= var1;
   }

   private boolean a(double var1, AbstractClientPlayer var3) {
      if (var3 == b.player) {
         return false;
      } else if (var3 instanceof en) {
         return false;
      } else if (TeamsModule.a(var3)) {
         return false;
      } else if (cG__6347.a((Entity)var3)) {
         return false;
      } else if (AntiBotsModule.b(var3)) {
         return false;
      } else {
         Vec3 var4 = var3.getEyePosition();
         Vec3 var5 = dG__6447.a(var4, this.B.getBoundingBox());
         return var4.distanceTo(var5) < var1;
      }
   }

   private static boolean a(Packet var0) {
      return var0 instanceof ServerboundMovePlayerPacket;
   }
}

