package a;

import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.entity.animal.AbstractGolem;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Squid;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector4f;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "KillAura",
   c = "Automatically attacks entities.(Another Kill Aura)",
   d = ModuleCategory.COMBAT
)
public class KillAuraModule extends Module {
   public static KillAuraModule m;
   public static Entity o;
   public static Entity p;
   public static List<Entity> q = new ArrayList<>();
   public static Entity r;
   public static Entity s;
   public static List<Entity> t = new ArrayList<>();
   public static bh__6268 u;
   public final cl__636c v = cI__6349.a(this, "Attack Player").a(true).a().c();
   public final cl__636c w = cI__6349.a(this, "Attack Invisible").a(false).a().c();
   public final cl__636c x = cI__6349.a(this, "Attack Animals").a(false).a().c();
   public final cl__636c y = cI__6349.a(this, "Attack Mobs").a(false).a().c();
   public final cl__636c z = cI__6349.a(this, "Multi Attack").a(false).a().c();
   public final cl__636c A = cI__6349.a(this, "Inf Switch").a(false).a().c();
   public final cl__636c B = cI__6349.a(this, "Prefer Baby").a(false).a().c();
   public final cl__636c C = cI__6349.a(this, "Target HUD").a(false).a().c();
   public final cl__636c D = cI__6349.a(this, "Sprint Sync").a(false).a().c();
   public final cl__636c E = cI__6349.a(this, "Target ESP").a(false).a().c();
   public final cl__636c F = cI__6349.a(this, "No Use Item").a(false).a().c();
   public final cl__636c G = cI__6349.a(this, "Above Target").a(false).a().c();
   public final cm__636d H = cI__6349.a(this, "Aim Range").a(6.0F).d(0.1F).b(1.0F).c(6.0F).a().d();
   public final cm__636d I = cI__6349.a(this, "APS").a(10.0F).d(3.0F).b(3.0F).c(20.0F).a().d();
   public final cm__636d J = cI__6349.a(this, "Switch Attack Times").a(10.0F).d(1.0F).b(1.0F).c(20.0F).a().d();
   public final cm__636d K = cI__6349.a(this, "Switch Size").a(1.0F).d(1.0F).b(1.0F).c(5.0F).a(() -> !this.A.l()).a().d();
   public final cm__636d L = cI__6349.a(this, "Switch Delay").a(1.0F).d(1.0F).b(1.0F).c(10.0F).a().d();
   public final cm__636d M = cI__6349.a(this, "FOV").a(360.0F).d(1.0F).b(10.0F).c(360.0F).a().d();
   public final cm__636d N = cI__6349.a(this, "Hurt Time").a(10.0F).d(1.0F).b(0.0F).c(10.0F).a().d();
   public final ck__636b O = cI__6349.a(this, "Rotations").a("Smooth", "Snap", "Smart", "Bite+").a(0).a().f();
   public final ck__636b P = cI__6349.a(this, "Sort").a("Distance", "FOV", "Health", "None").a(0).a().f();
   public final ck__636b Q = cI__6349.a(this, "Attack Mode").a("Single", "Switch", "Multi", "None").a(0).a().f();
   public final cl__636c R = cI__6349.a(this, "Bite Max").a(false).a().c();
   public final cl__636c S = cI__6349.a(this, "Bite Boost").a(false).a().c();
   public final cl__636c T = cI__6349.a(this, "HvHBite Boost").a(true).a().c();
   public final cm__636d U = cI__6349.a(this, "Bite Boost Multiplier").a(1.21F).d(0.01F).b(1.21F).c(1.5F).a().d();
   public final cl__636c V = cI__6349.a(this, "Turn Matrix").a(true).a().c();
   public final cl__636c W = cI__6349.a(this, "Full Turn").a(true).a().c();
   public final cl__636c X = cI__6349.a(this, "Angle Priority").a(true).a().c();
   public final cl__636c Y = cI__6349.a(this, "Prediction Stack").a(true).a().c();
   public final cl__636c Z = cI__6349.a(this, "Micro Snap").a(true).a().c();
   public final cl__636c aa = cI__6349.a(this, "Axis Sync").a(true).a().c();
   public final cm__636d ab = cI__6349.a(this, "Turn Matrix Power").a(180.0F).d(0.01F).b(180.0F).c(2000000.0F).a().d();
   public final cl__636c ac = cI__6349.a(this, "Full Turn 42x").a(false).a(() -> this.V.l()).a().c();
   public final cl__636c ad = cI__6349.a(this, "1 Tick Turn").a(false).a().c();
   public final cl__636c ae = cI__6349.a(this, "Absolute Turn").a(false).a().c();
   public final cl__636c af = cI__6349.a(this, "Rotation Speed").a(false).a(() -> this.V.l()).a().c();
   public final cl__636c ag = cI__6349.a(this, "Fast Rotate").a(true).a().c();
   public final cm__636d ah = cI__6349.a(this, "Rotation Prediction").a(30.0F).d(0.1F).b(0.0F).c(30.0F).a().d();
   public final cm__636d ai = cI__6349.a(this, "Face Lock Range").a(6.0F).d(0.1F).b(0.0F).c(6.0F).a().d();
   private float aj;
   private int ak;
   private int al;
   private int am;
   private o__6f an;
   private Vector4f ao;
   private double ap;
   public cl__636c ksKeep;

   public KillAuraModule() {
      m = this;
      this.ksKeep = cI__6349.a(this, "Keep Sprint").a(false).a().c();
   }

   @Override
   public void e() {
      this.w();
   }

   @Override
   public void f() {
      this.w();
   }

   @b
   public void a(df__6466 var1) {
      this.w();
      this.a(false);
   }

   @b
   public void a(dQ__6451 var1) {
      if (var1.a() == n__6e.PRE) {
         this.aj = Math.max(0.0F, this.aj);
         Minecraft var2 = Minecraft.getInstance();
         if (var2.player == null || var2.level == null) {
            this.v();
         } else if (var2.screen != null) {
            this.v();
         } else if (var2.screen instanceof AbstractContainerScreen || b(StuckModule.class) || b4.a()) {
            this.v();
         } else if (!this.x() && !b(ScaffoldModule.class)) {
            this.r();
            if (q.isEmpty()) {
               this.v();
            } else {
               this.ak = Math.max(0, Math.min(this.ak, q.size() - 1));
               boolean var3 = this.aj >= this.J.p();
               boolean var4 = this.ap > 3.0;
               boolean var5 = this.K.p() > 1.0F;
               if (q.size() > 1 && (var3 || var4)) {
                  this.aj = 0.0F;

                  for (int var6 = 0; var6 < q.size(); var6++) {
                     this.ak++;
                     if (this.ak >= q.size()) {
                        this.ak = 0;
                     }

                     Entity var7 = q.get(this.ak);
                     if (this.g(var7) < 3.0) {
                        break;
                     }
                  }
               }

               if (this.ak >= q.size() || !var5) {
                  this.ak = 0;
               }

               o = q.get(this.ak);
               p = this.q();
               r = o;
               s = p;
               t.clear();
               t.addAll(q);
               this.t();
               this.aj = this.aj + this.I.p() / 20.0F;
            }
         } else {
            this.v();
         }
      }
   }

   @b
   public void a(cy__6379 var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var2.player != null && var2.level != null && var2.screen == null) {
         if (NavenClient.t.isEmpty() && !bk__626b.a() && !b9.b() && !b(BlinkModule.class)) {
            if (!this.x() && !b(ScaffoldModule.class)) {
               if (var2.player.getUseItem().isEmpty()) {
                  if (this.E.l() || NavenClient.t.isEmpty()) {
                     while (this.aj >= 1.0F) {
                        this.c();
                        this.aj--;
                     }
                  }
               }
            }
         }
      }
   }

   @b
   public void a(U__55 var1) {
      if (!this.ksKeep.l() || !ZyKsKeep.attack(this, var1)) {
         if (this.D.l()) {
            this.al++;
            if (this.al % 2 == 0) {
               Minecraft var2 = Minecraft.getInstance();
               if (var2.player != null) {
                  var2.player.setSprinting(false);
               }
            }
         }
      }
   }

   @b
   public void a(dz__647a var1) {
      this.ao = null;
      Minecraft var2 = Minecraft.getInstance();
      if (this.C.l() && var2.player != null && o instanceof LivingEntity var3) {
         GuiGraphics var11 = var1.b();
         float var5 = (float)var2.getWindow().getGuiScaledWidth() / 2.0F + 10.0F;
         float var6 = (float)var2.getWindow().getGuiScaledHeight() / 2.0F + 10.0F;
         String var7 = o.getName().getString() + (var3.isBaby() ? " (Baby)" : "");
         float var8 = Math.max(bl__626c.c.a(var7, 0.4) + 10.0F, 60.0F);
         this.ao = new Vector4f(var5, var6, var8, 30.0F);
         dK__644b.b(var11, var5, var6, var8, 30.0F, 5.0F, -1876679644);
         float var9 = var3.getMaxHealth() > 0.0F ? Mth.clamp(var3.getHealth() / var3.getMaxHealth(), 0.0F, 1.0F) : 0.0F;
         dK__644b.b(var11, var5 + 3.0F, var6 + 24.0F, (var8 - 6.0F) * var9, 3.0F, 1.5F, -15634482);
         float var10 = var3.getAbsorptionAmount();
         bl__626c.c.a(var11, var7, (double)(var5 + 5.0F), (double)(var6 + 6.0F), Color.WHITE, true, 0.35);
         bl__626c.c
            .a(
               var11,
               "HP: " + Math.round(var3.getHealth()) + (var10 > 0.0F ? "+" + Math.round(var10) : ""),
               (double)(var5 + 5.0F),
               (double)(var6 + 17.0F),
               Color.WHITE,
               true,
               0.35
            );
      }
   }

   @b
   public void a(dD__6444 var1) {
      if (this.ao != null && this.C.l()) {
         n__6e var2 = var1.b();
         if (var2 == n__6e.BLUR || var2 == n__6e.BLUR_TARGETHUD || var2 == n__6e.SHADOW || var2 == n__6e.GLOW) {
            Vector4f var3 = this.ao;
            dK__644b.b(var1.a(), var3.x(), var3.y(), var3.z(), var3.w(), 3.0F, 1073741824);
         }
      }
   }

   @b
   public void b(bv__6276 var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (this.E.l() && var2.player != null && var2.level != null && !t.isEmpty()) {
         PoseStack var3 = var1.b();
         float var4 = var1.a();
         Vec3 var5 = dK__644b.b();
         var3.pushPose();

         for (Entity var7 : t) {
            if (var7 instanceof LivingEntity) {
               double var8 = var7.getX() - var7.xo;
               double var10 = var7.getY() - var7.yo;
               double var12 = var7.getZ() - var7.zo;
               AABB var14 = var7.getBoundingBox()
                  .move(-var8, -var10, -var12)
                  .move((double)var4 * var8, (double)var4 * var10, (double)var4 * var12)
                  .move(-var5.x, -var5.y, -var5.z);
               if (var7 == o) {
                  F__46.a(var3, var14, 0.78431374F, 0.0F, 0.0F, 0.235F);
                  F__46.b(var3, var14, 0.78431374F, 0.0F, 0.0F, 0.85F);
               } else {
                  F__46.a(var3, var14, 0.0F, 0.78431374F, 0.0F, 0.235F);
                  F__46.b(var3, var14, 0.0F, 0.78431374F, 0.0F, 0.85F);
               }
            }
         }

         var3.popPose();
      }
   }

   public void c() {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.player != null && var1.gameMode != null && !q.isEmpty()) {
         HitResult var2 = var1.hitResult;
         if (var2 instanceof EntityHitResult var3 && (!this.c(var3.getEntity()) || !this.h(var3.getEntity()))) {
            return;
         }

         if (this.z.l()) {
            int var6 = 0;

            for (Entity var5 : q) {
               if (this.c(var5) && this.h(var5)) {
                  this.d(var5);
                  if (++var6 >= 2) {
                     break;
                  }
               }
            }
         } else {
            if (var2 instanceof EntityHitResult var7) {
               Entity var8 = var7.getEntity();
               if (this.c(var8) && this.h(var8)) {
                  this.d(var8);
               }

               return;
            }

            if (o != null && this.c(o) && this.h(o)) {
               this.d(o);
            }
         }
      }
   }

   public Entity q() {
      Entity var1 = o;
      if (var1 == null && !q.isEmpty()) {
         var1 = q.get(0);
      }

      return var1 != null && i(var1) ? null : var1;
   }

   public void r() {
      q = this.s();
   }

   public boolean b(Entity var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var2.player == null || var2.level == null || var1 == var2.player) {
         return false;
      } else if (var1 instanceof LivingEntity var3) {
         if (i(var1)) {
            return false;
         } else if (var3.isDeadOrDying() || var3.getHealth() <= 0.0F) {
            return false;
         } else if (var1 instanceof ArmorStand) {
            return false;
         } else if (var1.isInvisible() && !this.w.l()) {
            return false;
         } else {
            if (var1 instanceof Player var4) {
               if (this.G.l() && var4.getY() >= var2.player.getY() + 0.05F) {
                  return true;
               }

               if (TeamsModule.a(var1)) {
                  return false;
               }
            }

            if (cG__6347.a(var1)) {
               return false;
            } else if (var1 instanceof Player && !this.v.l()) {
               return false;
            } else if (!(var1 instanceof Player) || !(var1.getBbWidth() < 0.5F) && !var3.isSleeping()) {
               if ((var1 instanceof Mob || var1 instanceof Slime || var1 instanceof Bat || var1 instanceof AbstractGolem) && !this.y.l()) {
                  return false;
               } else if ((var1 instanceof Animal || var1 instanceof Squid) && !this.x.l()) {
                  return false;
               } else {
                  return var1 instanceof Villager && !this.x.l() ? false : !(var1 instanceof Player) || !var1.isSpectator();
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public boolean c(Entity var1) {
      if (!ZyWall.visible(var1)) {
         return false;
      } else {
         Minecraft var2 = Minecraft.getInstance();
         if (var2.player != null && this.b(var1)) {
            if (var1 instanceof LivingEntity var3 && var3.hurtTime > (int)this.N.p()) {
               return false;
            }

            if (this.g(var1) > (double)Math.max(this.H.p(), this.ai.p())) {
               return false;
            } else {
               o__6f var6 = this.f(var1);
               if (var6 == null) {
                  return false;
               } else {
                  float var4 = Math.abs(p__70.b(var2.player.getYRot(), var6.b));
                  float var5 = dS__6453.b(this.M.p() / 2.0F, this.T.l() || this.S.l() || this.R.l());
                  var5 = r__72.b(var5, this.V.l(), this.W.l() || this.ac.l(), this.u(), this.ae.l());
                  return var4 <= var5;
               }
            }
         } else {
            return false;
         }
      }
   }

   public void d(Entity var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var1 != null && var2.player != null && var2.gameMode != null) {
         o__6f var3 = this.e(var1);
         if (var3 == null) {
            var3 = this.an;
         }

         float var4 = var2.player.getYRot();
         float var5 = var2.player.getXRot();
         if (var3 != null) {
            var2.player.setYRot(var3.b);
            var2.player.setXRot(var3.c);
         }

         var2.gameMode.attack(var2.player, var1);
         var2.player.swing(InteractionHand.MAIN_HAND);
         var2.player.setYRot(var4);
         var2.player.setXRot(var5);
      }
   }

   private List<Entity> s() {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.player != null && var1.level != null) {
         ArrayList<Entity> var2 = new ArrayList<>();

         for (Entity var4 : var1.level.entitiesForRendering()) {
            if (this.c(var4)) {
               var2.add(var4);
            }
         }

         if (this.P.b("Distance")) {
            var2.sort(Comparator.comparingDouble(KillAuraModule::j));
         } else if (this.P.b("FOV")) {
            var2.sort(Comparator.comparingDouble(KillAuraModule::k));
         } else if (this.P.b("Health")) {
            var2.sort(Comparator.comparingDouble(KillAuraModule::l));
         }

         if (this.B.l() && var2.stream().anyMatch(KillAuraModule::m)) {
            var2.removeIf(KillAuraModule::n);
         }

         if (this.V.l() && this.X.l() && !var2.isEmpty()) {
            Minecraft var6 = Minecraft.getInstance();
            bh__6268 var8 = var6.player == null ? null : new bh__6268(var6.player.getYRot(), var6.player.getXRot());
            Entity var5 = r__72.b(var2, var8, this.ab.p());
            if (var5 != null) {
               var2.remove(var5);
               var2.add(0, var5);
            }
         }

         var2.sort(Comparator.comparingInt(var0 -> var0 instanceof EndCrystal ? 0 : 1));
         if (this.A.l()) {
            return var2;
         } else {
            int var7 = Math.min(var2.size(), Math.max(1, (int)this.K.p()));
            return new ArrayList<>(var2.subList(0, var7));
         }
      } else {
         return new ArrayList<>();
      }
   }

   private void t() {
      o__6f var1 = o == null ? null : this.e(o);
      if (var1 != null && !this.ae.l() && !this.ad.l() && !this.ag.l()) {
         Minecraft var2 = Minecraft.getInstance();
         if (var2.options != null) {
            var1.b(((Double)var2.options.sensitivity().get()).floatValue());
         }
      }

      this.an = this.b(var1);
      p__70.b(this.an);
      u = this.an == null ? null : this.an.f();
      this.ap = this.an == null ? 0.0 : this.g(o);
   }

   private o__6f e(Entity var1) {
      if (var1 == null) {
         return null;
      } else {
         Minecraft var2 = Minecraft.getInstance();
         if (var2.player == null) {
            return null;
         } else {
            d3 var3 = d2.b(var2.player, var1, y());
            return var3 != null && (var3.e || p__70.b(var3.b, var3.c, (double)this.H.p(), var1)) ? this.f(var1) : null;
         }
      }
   }

   private o__6f f(Entity var1) {
      if (this.O.b("Smart")) {
         return aa__6161.a(this, var1);
      } else if (this.O.b("Bite+")) {
         return aa__6161.b(this, var1);
      } else if (var1 == null) {
         return null;
      } else {
         Minecraft var2 = Minecraft.getInstance();
         if (var2.player == null) {
            return null;
         } else {
            d3 var3 = d2.b(var2.player, var1, y());
            if (var3 == null) {
               return null;
            } else {
               double var4 = (double)this.ah.p();
               if (this.V.l() && this.Y.l()) {
                  var4 = r__72.b(var4, true, true, this.ab.p());
               }

               if (this.ae.l()) {
                  var4 = 1.0E150;
               }

               if (this.T.l()) {
                  var4 *= (double)this.U.p();
               }

               if (Double.isFinite(var4) && !(var4 <= 0.0)) {
                  var4 = Math.min(var4, 30.0);
                  AABB var6 = var1.getBoundingBox();
                  Vec3 var7 = var6.getCenter();
                  double var8 = (var1.getX() - var1.xo) * 0.65 + (var1.xo - var1.xOld) * 0.35;
                  double var10 = (var1.getY() - var1.yo) * 0.65 + (var1.yo - var1.yOld) * 0.35;
                  double var12 = (var1.getZ() - var1.zo) * 0.65 + (var1.zo - var1.zOld) * 0.35;
                  double var14 = var7.x + var8 * var4;
                  double var16 = var7.y + var10 * var4;
                  double var18 = var7.z + var12 * var4;
                  if (!this.T.l() && !this.S.l() && !this.R.l()) {
                     var14 = Mth.clamp(var14, var6.minX + 0.001, var6.maxX - 0.001);
                     var16 = Mth.clamp(var16, var6.minY + 0.001, var6.maxY - 0.001);
                     var18 = Mth.clamp(var18, var6.minZ + 0.001, var6.maxZ - 0.001);
                  } else {
                     var14 = dS__6453.c(var14, var6.minX + 0.001, var6.maxX - 0.001, this.S.l(), this.T.l(), (double)this.U.p());
                     var16 = dS__6453.c(var16, var6.minY + 0.001, var6.maxY - 0.001, this.S.l(), this.T.l(), (double)this.U.p());
                     var18 = dS__6453.c(var18, var6.minZ + 0.001, var6.maxZ - 0.001, this.S.l(), this.T.l(), (double)this.U.p());
                  }

                  return b(var2.player.getEyePosition(), new Vec3(var14, var16, var18));
               } else {
                  return new o__6f(var3.b, var3.c);
               }
            }
         }
      }
   }

   private o__6f b(o__6f var1) {
      if (var1 == null) {
         return null;
      } else if (!this.ae.l() && !this.ad.l() && !this.ag.l()) {
         Minecraft var2 = Minecraft.getInstance();
         if (var2.player == null) {
            return var1;
         } else {
            float var3 = this.af.l() ? 2000000.0F : 180.0F;
            bh__6268 var4 = cP__6350.d == null ? new bh__6268(var2.player.getYRot(), var2.player.getXRot()) : cP__6350.d;
            bh__6268 var5 = var1.f();
            if (!this.V.l()) {
               float var8 = var4.a + Mth.clamp(r__72.b(var4.a, var5.a), -var3, var3);
               float var7 = var4.b + Mth.clamp(var5.b - var4.b, -var3, var3);
               return new o__6f(Mth.wrapDegrees(var8), Mth.clamp(var7, -89.5F, 89.5F));
            } else {
               bh__6268 var6 = r__72.b(
                  var4, var5, var3, true, this.W.l() || this.ac.l(), this.Z.l(), this.aa.l(), this.ab.p(), this.u(), this.ab.p(), this.ab.p()
               );
               return new o__6f(Mth.wrapDegrees(var6.a), Mth.clamp(var6.b, -89.5F, 89.5F));
            }
         }
      } else {
         return var1;
      }
   }

   private float u() {
      if (this.ae.l()) {
         return 2000000.0F;
      } else {
         return this.ac.l() ? this.ab.p() * 42.0F : this.ab.p();
      }
   }

   private static o__6f b(Vec3 var0, Vec3 var1) {
      double var2 = var1.x - var0.x;
      double var4 = var1.y - var0.y;
      double var6 = var1.z - var0.z;
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      float var10 = (float)(Math.toDegrees(Math.atan2(var6, var2)) - 90.0);
      float var11 = (float)(-Math.toDegrees(Math.atan2(var4, var8)));
      return new o__6f(Mth.wrapDegrees(var10), Mth.clamp(Mth.wrapDegrees(var11), -89.5F, 89.5F));
   }

   private void v() {
      o = null;
      p = null;
      r = null;
      s = null;
      u = null;
      this.an = null;
      this.ap = Double.MAX_VALUE;
      q.clear();
      t.clear();
      p__70.b(null);
   }

   private void w() {
      this.aj = 0.0F;
      this.ak = 0;
      this.al = 0;
      this.am = 0;
      this.v();
   }

   private double g(Entity var1) {
      if (var1 == null) {
         return Double.MAX_VALUE;
      } else {
         Minecraft var2 = Minecraft.getInstance();
         if (var2.player == null) {
            return Double.MAX_VALUE;
         } else {
            Vec3 var3 = var2.player.getEyePosition();
            return p__70.b(var3, var1.getBoundingBox()).distanceTo(var3);
         }
      }
   }

   private boolean h(Entity var1) {
      return var1 != null && this.g(var1) <= 3.0;
   }

   private static boolean i(Entity var0) {
      Module var1 = c(AntiBotsModule.class);
      return var1 != null && var1.m() && (AntiBotsModule.a(var0) || AntiBotsModule.b(var0));
   }

   private boolean x() {
      Minecraft var1 = Minecraft.getInstance();
      return var1.player != null && (var1.player.getMainHandItem().is(Items.END_CRYSTAL) || var1.player.getOffhandItem().is(Items.END_CRYSTAL));
   }

   private static boolean b(Class<? extends Module> var0) {
      Module var1 = c(var0);
      return var1 != null && var1.m();
   }

   private static Module c(Class<? extends Module> var0) {
      try {
         return NavenClient.b() == null ? null : NavenClient.b().h().a(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   private static float y() {
      return Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
   }

   private static double j(Entity var0) {
      Minecraft var1 = Minecraft.getInstance();
      return var1.player == null ? Double.MAX_VALUE : (double)var0.distanceTo(var1.player);
   }

   private static double k(Entity var0) {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.player == null) {
         return Double.MAX_VALUE;
      } else {
         d3 var2 = d2.b(var1.player, var0, y());
         return var2 == null ? Double.MAX_VALUE : (double)Math.abs(p__70.b(var1.player.getYRot(), var2.b));
      }
   }

   private static double l(Entity var0) {
      return var0 instanceof LivingEntity var1 ? (double)var1.getHealth() : 0.0;
   }

   private static boolean m(Entity var0) {
      if (var0 instanceof LivingEntity var1 && var1.isBaby()) {
         return true;
      }

      return false;
   }

   private static boolean n(Entity var0) {
      if (var0 instanceof LivingEntity var1 && var1.isBaby()) {
         return false;
      }

      return true;
   }

   public o__6f z() {
      return this.an;
   }

   public boolean A() {
      return o != null && this.an != null;
   }

   public boolean o(Entity var1) {
      return var1 != null && this.an != null ? p__70.b(this.an.b, this.an.c, (double)this.H.p(), var1) : false;
   }
}

