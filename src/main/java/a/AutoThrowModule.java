package a;

import java.util.Comparator;
import java.util.Optional;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "AutoThrow",
   c = "Automatically throw snowballs and eggs.",
   d = ModuleCategory.COMBAT
)
public class AutoThrowModule extends Module {
   private final cm__636d m = cI__6349.a(this, "Min Distance").a(3.0F).d(1.0F).b(3.0F).c(10.0F).a().d();
   private final cm__636d o = cI__6349.a(this, "Max Distance").a(8.0F).d(1.0F).b(3.0F).c(30.0F).a().d();
   private final cm__636d p = cI__6349.a(this, "Delay").a(500.0F).d(50.0F).b(50.0F).c(2000.0F).a().d();
   private final cm__636d q = cI__6349.a(this, "Predict").a(0.8F).d(0.1F).b(0.0F).c(2.0F).a().d();
   private final c_ r = new c_();
   public bh__6268 s;
   private int t;
   private boolean u = false;
   private InteractionHand v;

   @b
   public void a(bx__6278 var1) {
      if (this.m() && b.player != null && b.level != null) {
         if (b.screen != null) {
            this.s();
         } else if (this.q()) {
            this.b(false);
         } else if (b.player.isUsingItem()) {
            this.s = null;
            this.v = null;
         } else {
            ItemStack var2 = b.player.getMainHandItem();
            if (var2.is(Items.CROSSBOW)) {
               this.s();
            } else {
               ScaffoldModule var3 = (ScaffoldModule)NavenClient.b().h().a(ScaffoldModule.class);
               StuckModule var4 = (StuckModule)NavenClient.b().h().a(StuckModule.class);
               BlinkModule var5 = (BlinkModule)NavenClient.b().h().a(BlinkModule.class);
               AutoMLGModule var6 = (AutoMLGModule)NavenClient.b().h().a(AutoMLGModule.class);
               LongJumpModule var7 = (LongJumpModule)NavenClient.b().h().a(LongJumpModule.class);
               CrystalAuraModule var8 = (CrystalAuraModule)NavenClient.b().h().a(CrystalAuraModule.class);
               KillAuraModule var9 = (KillAuraModule)NavenClient.b().h().a(KillAuraModule.class);
               HelperModule var10 = (HelperModule)NavenClient.b().h().a(HelperModule.class);
               PearlPredictionModule var11 = (PearlPredictionModule)NavenClient.b().h().a(PearlPredictionModule.class);
               if ((var3 == null || !var3.m()) && (var4 == null || !var4.m()) && (var5 == null || !var5.m())) {
                  if ((var6 == null || !var6.m() || !var6.o)
                     && (var7 == null || !var7.m() || LongJumpModule.m == null)
                     && (var8 == null || !var8.m() || CrystalAuraModule.m == null)
                     && (var9 == null || !var9.m() || KillAuraModule.r == null || KillAuraModule.u == null)
                     && (var10 == null || !var10.m() || var10.B == null)
                     && (var11 == null || !var11.m() || !PearlPredictionModule.o || PearlPredictionModule.m == null)) {
                     ItemStack var12 = b.player.getOffhandItem();
                     if ((var12.is(Items.ENCHANTED_GOLDEN_APPLE) || var12.is(Items.GOLDEN_APPLE))
                        && b.player.isUsingItem()
                        && b.player.getUsedItemHand() == InteractionHand.OFF_HAND) {
                        this.b(false);
                     } else if (this.v == null) {
                        boolean var13 = a(var2);
                        boolean var14 = a(var12);
                        boolean var15 = !var13 && var14;
                        byte var16 = -1;
                        if (!var15) {
                           var16 = (byte)(var13 ? b.player.getInventory().getSelectedSlot() : this.c());
                           if (var16 == -1) {
                              this.b(false);
                              return;
                           }
                        } else if (this.u) {
                           dT__6454.b(b.player.getInventory(), this.t);
                           this.u = false;
                        }

                        if (!this.r.a((double)this.p.p())) {
                           this.b(false);
                        } else {
                           Optional var17 = this.r();
                           if (var17.isEmpty()) {
                              this.b(false);
                           } else if (!var15 && !b(var2)) {
                              this.b(false);
                           } else {
                              Entity var18 = (Entity)var17.get();
                              bh__6268 var19 = this.a(var18);
                              if (var19 == null) {
                                 this.b(false);
                              } else {
                                 var19.b = Math.max(-90.0F, Math.min(90.0F, var19.b));
                                 double var20 = (double)b.player.distanceTo(var18);
                                 if (this.a(var19, Math.min(3.0, var20))) {
                                    this.b(false);
                                 } else {
                                    this.s = var19;
                                    if (var15) {
                                       this.v = InteractionHand.OFF_HAND;
                                    } else if (!this.u) {
                                       if (b.player.getInventory().getSelectedSlot() == var16) {
                                          this.v = InteractionHand.MAIN_HAND;
                                       } else {
                                          this.t = b.player.getInventory().getSelectedSlot();
                                          dT__6454.b(b.player.getInventory(), var16);
                                          this.u = true;
                                       }
                                    } else if (b.player.getInventory().getSelectedSlot() != var16) {
                                       this.b(false);
                                    } else {
                                       if (a(b.player.getMainHandItem())) {
                                          dT__6454.b(b.gameMode, b.player, InteractionHand.MAIN_HAND);
                                          this.a(InteractionHand.MAIN_HAND);
                                          this.r.a();
                                       }

                                       dT__6454.b(b.player.getInventory(), this.t);
                                       this.u = false;
                                    }
                                 }
                              }
                           }
                        }
                     } else if (!this.r.a((double)this.p.p())) {
                        this.b(false);
                     } else {
                        Optional var22 = this.r();
                        if (!var22.isEmpty() && this.s != null) {
                           Entity var23 = (Entity)var22.get();
                           double var24 = (double)b.player.distanceTo(var23);
                           if (this.a(this.s, Math.min(3.0, var24))) {
                              this.b(false);
                           } else if (this.v == InteractionHand.MAIN_HAND && !a(b.player.getMainHandItem())) {
                              this.b(false);
                           } else if (this.v == InteractionHand.OFF_HAND && !a(var12)) {
                              this.b(false);
                           } else {
                              dT__6454.b(b.gameMode, b.player, this.v);
                              this.a(this.v);
                              this.r.a();
                              this.s = null;
                              this.v = null;
                           }
                        } else {
                           this.b(false);
                        }
                     }
                  } else {
                     this.b(false);
                  }
               } else {
                  this.b(false);
               }
            }
         }
      }
   }

   @b
   public void a(cf__6366 var1) {
      if (this.u && var1.a() == InteractionHand.MAIN_HAND && b.player != null) {
         var1.a(b.player.getInventory().getItem(this.t));
      }
   }

   private bh__6268 a(Entity var1) {
      if (this.b(var1)) {
         return null;
      } else {
         double var2 = (double)b.player.distanceTo(var1);
         double var4 = var2 * (double)this.q.p();
         double var6 = var1.getX() + (var1.getX() - var1.xOld) * var4;
         double var8 = var1.getY() + (var1.getY() - var1.yOld) * var4;
         double var10 = var1.getZ() + (var1.getZ() - var1.zOld) * var4;
         double var12 = var6 - b.player.getX();
         double var14 = var8 + 1.2 - (b.player.getY() + (double)b.player.getEyeHeight());
         double var16 = var10 - b.player.getZ();
         double var18 = Math.sqrt(var12 * var12 + var16 * var16);
         float var20 = (float)(Math.atan2(var16, var12) * 180.0 / Math.PI) - 90.0F;
         float var21 = -this.a((float)var18, (float)var14, 0.6F, 0.006F);
         return new bh__6268(var20, var21);
      }
   }

   private float a(float var1, float var2, float var3, float var4) {
      float var5 = var3 * var3 * var3 * var3 - var4 * (var4 * var1 * var1 + 2.0F * var2 * var3 * var3);
      return var5 < 0.0F ? 0.0F : (float)Math.toDegrees(Math.atan(((double)(var3 * var3) - Math.sqrt((double)var5)) / (double)(var4 * var1)));
   }

   public static boolean a(ItemStack var0) {
      return var0.is(Items.EGG) || var0.is(Items.SNOWBALL);
   }

   private static boolean b(ItemStack var0) {
      return var0.isEmpty() || !var0.is(Items.ENDER_PEARL) && !var0.is(Items.BOW) && !var0.has(DataComponents.FOOD) && !c(var0);
   }

   private static boolean c(ItemStack var0) {
      return var0.is(Items.POTION) || var0.is(Items.SPLASH_POTION) || var0.is(Items.LINGERING_POTION);
   }

   private int c() {
      int var1 = b4.a(Items.EGG);
      if (var1 != -1 && var1 < 9) {
         return var1;
      } else {
         int var2 = b4.a(Items.SNOWBALL);
         return var2 != -1 && var2 < 9 ? var2 : -1;
      }
   }

   private boolean a(bh__6268 var1, double var2) {
      HitResult var4 = b5.a(new cA__6341(var1.c(), var1.d()), var2, 0.0F, b.player, null, false);
      return var4 != null && var4.getType() == Type.BLOCK;
   }

   private boolean q() {
      return b.gameMode == null
         ? false
         : b.gameMode.isDestroying() || b.options.keyAttack.isDown() && b.hitResult != null && b.hitResult.getType() == Type.BLOCK;
   }

   private Optional<AbstractClientPlayer> r() {
      return b.level
         .players()
         .stream()
         .filter(AutoThrowModule::i)
         .filter(AutoThrowModule::h)
         .filter(AutoThrowModule::g)
         .filter(this::f)
         .filter(this::e)
         .filter(this::d)
         .filter(AutoThrowModule::c)
         .filter(AutoThrowModule::b)
         .min(Comparator.comparingDouble(AutoThrowModule::a));
   }

   private boolean a(Player var1) {
      return AntiBotsModule.b(var1);
   }

   private boolean b(Entity var1) {
      if (var1 instanceof en) {
         return true;
      } else {
         return var1 instanceof RemotePlayer ? var1.getId() < 0 : false;
      }
   }

   private void a(InteractionHand var1) {
      if (b.getConnection() != null) {
         b.getConnection().send(new ServerboundSwingPacket(var1));
      }
   }

   private void s() {
      this.s = null;
      if (this.u && b.player != null && !b.player.isUsingItem()) {
         dT__6454.b(b.player.getInventory(), this.t);
         this.u = false;
      }

      this.v = null;
      this.r.a();
   }

   private void b(boolean var1) {
      this.s = null;
      if (this.u && b.player != null && !b.player.isUsingItem()) {
         dT__6454.b(b.player.getInventory(), this.t);
         this.u = false;
      }

      this.v = null;
      if (var1) {
         this.r.a();
      }
   }

   @Override
   public void e() {
      this.s = null;
      this.u = false;
      this.v = null;
      this.r.a();
   }

   @Override
   public void f() {
      this.s();
   }

   private static double a(AbstractClientPlayer var0) {
      return (double)b.player.distanceTo(var0);
   }

   private static boolean b(AbstractClientPlayer var0) {
      return !var0.isInvisible();
   }

   private static boolean c(AbstractClientPlayer var0) {
      return b.player.hasLineOfSight(var0);
   }

   private boolean d(AbstractClientPlayer var1) {
      double var2 = (double)b.player.distanceTo(var1);
      return var2 <= (double)this.o.p() && var2 >= (double)this.m.p();
   }

   private boolean e(AbstractClientPlayer var1) {
      return !this.b((Entity)var1);
   }

   private boolean f(AbstractClientPlayer var1) {
      return !this.a((Player)var1);
   }

   private static boolean g(AbstractClientPlayer var0) {
      return !cG__6347.a((Entity)var0);
   }

   private static boolean h(AbstractClientPlayer var0) {
      return !TeamsModule.a(var0);
   }

   private static boolean i(AbstractClientPlayer var0) {
      return var0 != b.player;
   }
}

