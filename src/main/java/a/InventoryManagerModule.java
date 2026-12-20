package a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.apache.commons.lang3.tuple.Pair;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "InventoryManager",
   c = "Automatically manage your inventory",
   d = ModuleCategory.MISC
)
public class InventoryManagerModule extends Module {
   private static final c_ m = new c_();
   private int o = 0;
   private boolean p = false;
   private int q = 999;
   private final cm__636d r = cI__6349.a(this, "Delay (ms)").a(110.0F).d(10.0F).b(0.0F).c(500.0F).a().d();
   ck__636b s = cI__6349.a(this, "Offhand Items").a("None", "Golden Apple", "Projectile", "Fishing Rod", "Block").a().f();
   cl__636c t = cI__6349.a(this, "Auto Armor").a(true).a().c();
   cl__636c u = cI__6349.a(this, "Inventory Only").a(false).a().c();
   cl__636c v = cI__6349.a(this, "Pause On KillAura").a(true).a().c();
   cl__636c w = cI__6349.a(this, "ACA Bypass").a(true).a().c();
   cl__636c x = cI__6349.a(this, "Switch Sword").a(true).a().c();
   cm__636d y = cI__6349.a(this, "Sword Slot").a(1.0F).d(1.0F).b(1.0F).c(9.0F).a(this::W).a().d();
   cl__636c z = cI__6349.a(this, "Switch Block").a(this::V).a(true).a().c();
   cm__636d A = cI__6349.a(this, "Block Slot").a(2.0F).d(1.0F).b(1.0F).c(9.0F).a(this::U).a().d();
   cm__636d B = cI__6349.a(this, "Max Block Size").a(256.0F).d(64.0F).b(64.0F).c(512.0F).a(this::T).a().d();
   cl__636c C = cI__6349.a(this, "Switch Pickaxe").a(true).a().c();
   cm__636d D = cI__6349.a(this, "Pickaxe Slot").a(3.0F).d(1.0F).b(1.0F).c(9.0F).a(this::S).a().d();
   cl__636c E = cI__6349.a(this, "Switch Axe").a(true).a().c();
   cm__636d F = cI__6349.a(this, "Axe Slot").a(4.0F).d(1.0F).b(1.0F).c(9.0F).a(this::R).a().d();
   cl__636c G = cI__6349.a(this, "Switch Bow or Crossbow").a(true).a().c();
   cm__636d H = cI__6349.a(this, "Bow Slot").a(5.0F).d(1.0F).b(1.0F).c(9.0F).a(this::Q).a().d();
   ck__636b I = cI__6349.a(this, "Bow Priority").a("Crossbow", "Power Bow", "Punch Bow").a(this::P).a().f();
   cm__636d J = cI__6349.a(this, "Max Arrow Size").a(256.0F).d(64.0F).b(64.0F).c(512.0F).a(this::O).a().d();
   cl__636c K = cI__6349.a(this, "Switch Water Bucket").a(true).a().c();
   cm__636d L = cI__6349.a(this, "Water Bucket Slot").a(6.0F).d(1.0F).b(1.0F).c(9.0F).a(this::N).a().d();
   cl__636c M = cI__6349.a(this, "Switch Ender Pearl").a(true).a().c();
   cm__636d N = cI__6349.a(this, "Ender Pearl Slot").a(7.0F).d(1.0F).b(1.0F).c(9.0F).a(this::M).a().d();
   cl__636c O = cI__6349.a(this, "Switch Fireball").a(true).a().c();
   cm__636d P = cI__6349.a(this, "Fireball Slot").a(8.0F).d(1.0F).b(1.0F).c(9.0F).a(this::L).a().d();
   cl__636c Q = cI__6349.a(this, "Switch Golden Apple").a(this::K).a(true).a().c();
   cm__636d R = cI__6349.a(this, "Golden Apple Slot").a(9.0F).d(1.0F).b(1.0F).c(9.0F).a(this::J).a().d();
   cl__636c S = cI__6349.a(this, "Throw Items").a(true).a().c();
   cm__636d T = cI__6349.a(this, "Keep Water Buckets").a(1.0F).d(1.0F).b(0.0F).c(5.0F).a(this::I).a().d();
   cm__636d U = cI__6349.a(this, "Keep Lava Buckets").a(1.0F).d(1.0F).b(0.0F).c(5.0F).a(this::H).a().d();
   cl__636c V = cI__6349.a(this, "Keep Eggs & Snowballs").a(true).a().c();
   cl__636c W = cI__6349.a(this, "Switch Eggs & Snowballs").a(false).a(this::G).a().c();
   cm__636d X = cI__6349.a(this, "Eggs & Snowballs Slot").a(9.0F).d(1.0F).b(1.0F).c(9.0F).a(this::F).a().d();
   cm__636d Y = cI__6349.a(this, "Max Eggs & Snowballs Size").a(64.0F).d(16.0F).b(16.0F).c(256.0F).a(this::E).a().d();
   cl__636c Z = cI__6349.a(this, "Switch Rod").a(this::D).a(false).a().c();
   cm__636d aa = cI__6349.a(this, "Rod Slot").a(9.0F).d(1.0F).b(1.0F).c(9.0F).a(this::C).a().d();
   int ab = 0;
   private static final EquipmentSlot[] ac = new EquipmentSlot[]{EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD};
   private boolean ad = false;
   private boolean ae = false;
   private Screen af;
   private long ag;
   private long ah;
   private long ai;

   public static int c() {
      return (int)((InventoryManagerModule)NavenClient.b().h().a(InventoryManagerModule.class)).B.p();
   }

   public static boolean q() {
      return ((InventoryManagerModule)NavenClient.b().h().a(InventoryManagerModule.class)).V.l();
   }

   public static int r() {
      return (int)((InventoryManagerModule)NavenClient.b().h().a(InventoryManagerModule.class)).Y.p();
   }

   public static int s() {
      return (int)((InventoryManagerModule)NavenClient.b().h().a(InventoryManagerModule.class)).J.p();
   }

   public static int t() {
      return (int)((InventoryManagerModule)NavenClient.b().h().a(InventoryManagerModule.class)).T.p();
   }

   public static int u() {
      return (int)((InventoryManagerModule)NavenClient.b().h().a(InventoryManagerModule.class)).U.p();
   }

   public boolean a(ItemStack var1) {
      if (var1.isEmpty()) {
         return false;
      } else if (b4.C(var1)) {
         return true;
      } else if (var1.getDisplayName().getString().contains("点击使用")) {
         return true;
      } else if (b4.f(var1)) {
         EquipmentSlot var2 = b4.e(var1);
         float var3 = b4.A(var1);
         if (b4.b(var2) >= var3) {
            return false;
         } else {
            float var4 = b4.a(var2);
            return !(var3 < var4);
         }
      } else if (b4.a(var1)) {
         return b4.f() == var1;
      } else if (b4.b(var1)) {
         return b4.o() == var1;
      } else if (b4.c(var1) && !b4.j(var1)) {
         return b4.q() == var1;
      } else if (b4.d(var1)) {
         return b4.t() == var1;
      } else if (var1.getItem() instanceof CrossbowItem) {
         return b4.v() == var1;
      } else if (var1.getItem() instanceof BowItem && b4.t(var1)) {
         return b4.x() == var1;
      } else if (var1.getItem() instanceof BowItem && b4.u(var1)) {
         return b4.z() == var1;
      } else if (var1.getItem() instanceof BowItem && b4.c(Items.BOW) > 1) {
         return false;
      } else if (var1.getItem() == Items.WATER_BUCKET && b4.c(Items.WATER_BUCKET) > t()) {
         return false;
      } else if (var1.getItem() == Items.LAVA_BUCKET && b4.c(Items.LAVA_BUCKET) > u()) {
         return false;
      } else if (var1.getItem() instanceof FishingRodItem && b4.c(Items.FISHING_ROD) > 1) {
         return false;
      } else if ((var1.getItem() == Items.SNOWBALL || var1.getItem() == Items.EGG) && !q()) {
         return false;
      } else {
         return b4.h(var1) ? false : b4.D(var1);
      }
   }

   @b
   public void a(V__56 var1) {
      if (var1.c() == n__6e.SEND) {
         if (var1.e() instanceof ServerboundContainerClosePacket) {
            this.ae = false;
         }

         if (this.ae && !this.u.l()) {
            if (var1.e() instanceof ServerboundMovePlayerPacket) {
               if (cO__634f.a()) {
                  b.getConnection().send(new ServerboundContainerClosePacket(b.player.inventoryMenu.containerId));
               }
            } else if (var1.e() instanceof ServerboundUseItemOnPacket
               || var1.e() instanceof ServerboundUseItemPacket
               || var1.e() instanceof ServerboundInteractPacket
               || var1.e() instanceof ServerboundPlayerActionPacket) {
               b.getConnection().send(new ServerboundContainerClosePacket(b.player.inventoryMenu.containerId));
            }
         }
      }
   }

   private boolean v() {
      ArrayList var1 = new ArrayList();
      if (!this.V.l()) {
         this.W.b(false);
      }

      var1.add(Pair.of(this.x, this.y));
      var1.add(Pair.of(this.C, this.D));
      var1.add(Pair.of(this.E, this.F));
      var1.add(Pair.of(this.G, this.H));
      var1.add(Pair.of(this.K, this.L));
      var1.add(Pair.of(this.M, this.N));
      var1.add(Pair.of(this.O, this.P));
      if (!this.s.b("Golden Apple")) {
         var1.add(Pair.of(this.Q, this.R));
      }

      if (!this.s.b("Projectile")) {
         var1.add(Pair.of(this.W, this.X));
      }

      if (!this.s.b("Fishing Rod")) {
         var1.add(Pair.of(this.Z, this.aa));
      }

      if (!this.s.b("Block")) {
         var1.add(Pair.of(this.z, this.A));
      }

      HashSet var2 = new HashSet();

      for (Pair var4 : (Iterable<Pair>)var1) {
         if (((cl__636c)var4.getKey()).l()) {
            int var5 = (int)(((cm__636d)var4.getValue()).p() - 1.0F);
            if (var2.contains(var5)) {
               return false;
            }

            var2.add(var5);
         }
      }

      return true;
   }

   @b
   public void a(cy__6379 var1) {
      if (!this.u.l() && b.player != null) {
         boolean var2 = b.player.isSprinting();
         if (this.p && !var2) {
            this.o = Math.max(this.o, 2);
         }

         this.p = var2;
         if (this.x()) {
            this.w();
         }
      }
   }

   public void w() {
      if (b.player != null) {
         b.options.keySprint.setDown(false);
         if (b.player.isSprinting()) {
            b.player.setSprinting(false);
            this.o = Math.max(this.o, 2);
         }
      }
   }

   public boolean x() {
      return this.m() && !this.u.l() && !this.y() && (this.z() || this.o > 0 || this.ae);
   }

   public boolean y() {
      if (b.player == null) {
         return true;
      } else if (b4.a()) {
         return true;
      } else if (ChestStealerModule.c()) {
         return true;
      } else if (NavenClient.b().h().a(ScaffoldModule.class).m()) {
         return true;
      } else if (b9.b()) {
         return true;
      } else {
         return this.v.l() && KillAuraModule.r != null ? true : this.u.l() && !(b.screen instanceof InventoryScreen);
      }
   }

   public boolean z() {
      if (b.player == null || b.level == null) {
         return false;
      } else if (this.q < 5) {
         return true;
      } else {
         if (this.t.l()) {
            for (int var1 = 0; var1 < ac.length; var1++) {
               ItemStack var2 = b.player.getItemBySlot(ac[var1]);
               if (b4.f(var2) && !var2.isEmpty() && b4.a(b4.e(var2)) > b4.A(var2)) {
                  return true;
               }
            }

            for (int var8 = 0; var8 < 36; var8++) {
               ItemStack var21 = b.player.getInventory().getItem(var8);
               if (!var21.isEmpty() && b4.f(var21)) {
                  EquipmentSlot var3 = b4.e(var21);
                  float var4 = b4.A(var21);
                  if (b4.a(var3) == var4 && b4.b(var3) < var4) {
                     return true;
                  }
               }
            }
         }

         if (this.ad) {
            return true;
         } else {
            if (this.s.b("Golden Apple")) {
               ItemStack var9 = b.player.getItemBySlot(EquipmentSlot.OFFHAND);
               int var22 = b4.a(Items.GOLDEN_APPLE);
               if (var22 != -1) {
                  if (var9.getItem() != Items.GOLDEN_APPLE) {
                     return true;
                  }

                  ItemStack var33 = b.player.getInventory().getItem(var22);
                  if (var9.getCount() + var33.getCount() <= 64) {
                     return true;
                  }
               }
            } else if (this.s.b("Projectile")) {
               ItemStack var10 = b.player.getItemBySlot(EquipmentSlot.OFFHAND);
               ItemStack var23 = b4.g();
               if (var23 != null && b4.r(var23) != -1) {
                  if (var10.getItem() != Items.EGG && var10.getItem() != Items.SNOWBALL) {
                     return true;
                  }

                  if (var10.getCount() < var23.getCount()) {
                     return true;
                  }
               }
            } else if (this.s.b("Fishing Rod")) {
               ItemStack var11 = b.player.getItemBySlot(EquipmentSlot.OFFHAND);
               if (b4.a(Items.FISHING_ROD) != -1 && var11.getItem() != Items.FISHING_ROD) {
                  return true;
               }
            } else if (this.s.b("Block")) {
               ItemStack var12 = b.player.getItemBySlot(EquipmentSlot.OFFHAND);
               ItemStack var24 = b4.m();
               if (var24 != null && b4.r(var24) != -1 && (!ScaffoldModule.a(var12) || var12.getCount() < var24.getCount())) {
                  return true;
               }
            }

            if (this.Q.l() && !this.s.b("Golden Apple") && this.a((int)(this.R.p() - 1.0F), Items.GOLDEN_APPLE)) {
               return true;
            } else {
               if (this.z.l()) {
                  int var25 = (int)(this.A.p() - 1.0F);
                  ItemStack var34 = b.player.getInventory().getItem(var25);
                  ItemStack var40 = b4.m();
                  if (var40 != null
                     && (var40.getCount() > var34.getCount() || !ScaffoldModule.a(var34))
                     && !this.s.b("Block")
                     && b4.s(var34)
                     && b4.r(var40) != -1) {
                     return true;
                  }

                  ItemStack var13;
                  if ((float)b4.i() > this.B.p() && b4.s(var13 = b4.l()) && b4.r(var13) != -1) {
                     return true;
                  }
               }

               if (this.x.l()) {
                  int var14 = (int)(this.y.p() - 1.0F);
                  ItemStack var26 = b.player.getInventory().getItem(var14);
                  ItemStack var35 = b4.f();
                  ItemStack var41 = b4.r();
                  if (b4.y(var41) > b4.z(var35)) {
                     var35 = var41;
                  }

                  if (var35 != null && b4.s(var26) && b4.r(var35) != -1) {
                     float var6 = b4.a(var26) ? b4.z(var26) : b4.y(var26);
                     float var5 = b4.a(var35) ? b4.z(var35) : b4.y(var35);
                     if (var5 > var6) {
                        return true;
                     }
                  }
               }

               if (this.C.l()) {
                  int var15 = (int)(this.D.p() - 1.0F);
                  ItemStack var27 = b4.o();
                  ItemStack var36 = b.player.getInventory().getItem(var15);
                  if (var27 != null && b4.b(var27) && b4.s(var36) && b4.r(var27) != -1 && (b4.x(var27) > b4.x(var36) || !b4.b(var36))) {
                     return true;
                  }
               }

               if (this.E.l()) {
                  int var16 = (int)(this.F.p() - 1.0F);
                  ItemStack var28 = b4.q();
                  ItemStack var37 = b.player.getInventory().getItem(var16);
                  if (var28 != null && b4.c(var28) && b4.s(var37) && b4.r(var28) != -1 && (b4.x(var28) > b4.x(var37) || !b4.c(var37))) {
                     return true;
                  }
               }

               if (this.Z.l() && !this.s.b("Fishing Rod")) {
                  int var17 = (int)(this.aa.p() - 1.0F);
                  ItemStack var29 = b4.h();
                  ItemStack var38 = b.player.getInventory().getItem(var17);
                  if (var29 != null && b4.s(var38) && !(var38.getItem() instanceof FishingRodItem) && b4.r(var29) != -1) {
                     return true;
                  }
               }

               if (this.G.l()) {
                  int var43 = (int)(this.H.p() - 1.0F);
                  ItemStack var44 = b.player.getInventory().getItem(var43);
                  float var30;
                  float var39;
                  ItemStack var42;
                  if (this.I.b("Crossbow")) {
                     var42 = b4.v();
                     var39 = b4.B(var42);
                     var30 = b4.B(var44);
                  } else if (this.I.b("Power Bow")) {
                     var42 = b4.z();
                     var39 = b4.w(var42);
                     var30 = b4.w(var44);
                  } else {
                     var42 = b4.x();
                     var39 = b4.v(var42);
                     var30 = b4.v(var44);
                  }

                  if (var42 == null) {
                     var42 = b4.v();
                     var39 = b4.B(var42);
                     var30 = b4.B(var44);
                  }

                  if (var42 == null) {
                     var42 = b4.z();
                     var39 = b4.w(var42);
                     var30 = b4.w(var44);
                  }

                  if (var42 == null) {
                     var42 = b4.x();
                     var39 = b4.v(var42);
                     var30 = b4.v(var44);
                  }

                  if (var42 != null && var39 > var30 && b4.s(var44) && b4.r(var42) != -1) {
                     return true;
                  }

                  ItemStack var18;
                  if ((float)b4.c(Items.ARROW) > this.J.p() && b4.s(var18 = b4.k()) && b4.r(var18) != -1) {
                     return true;
                  }
               }

               if (this.M.l() && this.a((int)(this.N.p() - 1.0F), Items.ENDER_PEARL)) {
                  return true;
               } else if (this.K.l() && this.a((int)(this.L.p() - 1.0F), Items.WATER_BUCKET)) {
                  return true;
               } else if (this.O.l() && this.a((int)(this.P.p() - 1.0F), Items.FIRE_CHARGE)) {
                  return true;
               } else {
                  if (this.V.l()) {
                     ItemStack var19;
                     if ((float)(b4.c(Items.EGG) + b4.c(Items.SNOWBALL)) > this.Y.p() && b4.s(var19 = b4.j()) && b4.r(var19) != -1) {
                        return true;
                     }

                     if (this.W.l() && !this.s.b("Projectile")) {
                        int var31 = (int)(this.X.p() - 1.0F);
                        if (b4.c(Items.EGG) > 0 ? this.a(var31, Items.EGG) : b4.c(Items.SNOWBALL) > 0 && this.a(var31, Items.SNOWBALL)) {
                           return true;
                        }
                     }
                  }

                  if (!this.S.l()) {
                     return false;
                  } else {
                     for (int var20 = 0; var20 < 36; var20++) {
                        ItemStack var32 = b.player.getInventory().getItem(var20);
                        if (!var32.isEmpty() && !this.a(var32) && b4.s(var32) && b4.r(var32) != -1) {
                           return true;
                        }
                     }

                     return false;
                  }
               }
            }
         }
      }
   }

   private boolean a(int var1, Item var2) {
      ItemStack var3 = b.player.getInventory().getItem(var1);
      if (!b4.s(var3)) {
         return false;
      } else {
         int var4 = b4.a(var2);
         if (var4 == -1) {
            return false;
         } else {
            ItemStack var5 = b.player.getInventory().getItem(var4);
            return var3.getItem() != var2 || var3.getCount() < var5.getCount();
         }
      }
   }

   private void a(int var1, int var2, ClickType var3) {
      if (!dT__6454.b()) {
         b.gameMode.handleInventoryMouseClick(b.player.inventoryMenu.containerId, var1, var2, var3, b.player);
         this.B();
      }
   }

   private boolean A() {
      if (b.player == null) {
         return false;
      } else if (!this.w.l()) {
         return m.a((double)this.r.p());
      } else {
         long var1 = System.currentTimeMillis();
         if (this.u.l() && var1 - this.ag < 300L) {
            return false;
         } else {
            return !b.player.isSprinting() && !b.player.isShiftKeyDown() ? this.ah == 0L || var1 - this.ah >= this.ai : false;
         }
      }
   }

   private void B() {
      long var1 = Math.max(150L, (long)this.r.p());
      double var3 = Math.pow(Math.random(), 1.4);
      double var5 = 1.0 + 2.6 * var3;
      if (Math.random() < 0.07) {
         var5 += 2.5 + Math.random() * 3.5;
      }

      this.ai = (long)((double)var1 * var5);
      this.ah = System.currentTimeMillis();
   }

   public static void c(int var0) {
      if (b.player != null && b.screen == null && b.getConnection() != null) {
         InventoryManagerModule var1 = (InventoryManagerModule)NavenClient.b().h().a(InventoryManagerModule.class);
         if (var1.m() && !var1.u.l()) {
            if (!var1.w.l() || System.currentTimeMillis() - var1.ah >= 200L) {
               bk__626b.a(new ServerboundContainerClosePacket(var0));
               var1.ae = false;
               var1.q = 0;
            }
         }
      }
   }

   @b
   public void a(Z__5a var1) {
      if (var1.c() == n__6e.POST && b.player != null) {
         if (this.ae) {
            this.ae = false;
            this.q = 0;
         } else {
            this.q++;
         }
      }
   }

   @b
   public void b(Z__5a var1) {
      if (Module.b == null || Module.b.player == null || !Module.b.player.isUsingItem()) {
         if (var1.c() == n__6e.PRE) {
            Screen var2 = b.screen;
            if (var2 != this.af) {
               this.af = var2;
               this.ag = System.currentTimeMillis();
            }

            if (!(b.screen instanceof el) && !this.v()) {
               dE__6445 var11 = new dE__6445(f__66.ERROR, "Duplicate slot config in Inventory Manager! Please check your config!", 8000L);
               NavenClient.b().k().a(var11);
               this.g();
               return;
            }

            if (b4.a()) {
               return;
            }

            this.ab = cO__634f.a() ? 0 : ++this.ab;
            if (this.y()) {
               this.ad = false;
               return;
            }

            if (b.screen instanceof AbstractContainerScreen var4 && var4.getMenu().containerId != b.player.inventoryMenu.containerId) {
               return;
            }

            if (!this.u.l()) {
               if (b.player.isSprinting()) {
                  if (this.z()) {
                     this.w();
                  }

                  return;
               }

               if (this.o > 0) {
                  this.o--;
                  return;
               }
            }

            if (this.t.l()) {
               for (int var6 = 0; var6 < ac.length; var6++) {
                  ItemStack var5 = b.player.getItemBySlot(ac[var6]);
                  if (b4.f(var5)) {
                     EquipmentSlot var12 = b4.e(var5);
                     if (!var5.isEmpty() && this.A() && b4.a(var12) > b4.A(var5)) {
                        this.a(4 + (4 - var6), 1, ClickType.THROW);
                        this.ae = true;
                        m.a();
                     }
                  }
               }

               for (int var39 = 0; var39 < 36; var39++) {
                  ItemStack var27 = b.player.getInventory().getItem(var39);
                  if (!var27.isEmpty() && b4.f(var27)) {
                     EquipmentSlot var13 = b4.e(var27);
                     float var8 = b4.A(var27);
                     boolean var9 = b4.a(var13) == var8;
                     boolean var7 = b4.b(var13) < var8;
                     if (var9 && var7 && this.A()) {
                        if (var39 < 9) {
                           this.a(var39 + 36, 0, ClickType.QUICK_MOVE);
                        } else {
                           this.a(var39, 0, ClickType.QUICK_MOVE);
                        }

                        this.ae = true;
                        m.a();
                     }
                  }
               }
            }

            if (this.ad && this.A()) {
               this.a(45, 0, ClickType.PICKUP);
               this.ae = true;
               this.ad = false;
               m.a();
            }

            if (this.s.b("Golden Apple")) {
               ItemStack var17 = b.player.getItemBySlot(EquipmentSlot.OFFHAND);
               int var31 = b4.a(Items.GOLDEN_APPLE);
               if (var31 != -1 && this.A()) {
                  if (var17.getItem() == Items.GOLDEN_APPLE) {
                     ItemStack var42 = b.player.getInventory().getItem(var31);
                     if (var17.getCount() + var42.getCount() <= 64) {
                        if (var31 < 9) {
                           this.a(var31 + 36, 0, ClickType.PICKUP);
                        } else {
                           this.a(var31, 0, ClickType.PICKUP);
                        }

                        this.ae = true;
                        this.ad = true;
                        m.a();
                     }
                  } else {
                     this.d(var31);
                  }
               }
            } else if (this.s.b("Projectile")) {
               ItemStack var16 = b.player.getItemBySlot(EquipmentSlot.OFFHAND);
               ItemStack var30 = b4.g();
               if (var30 != null) {
                  int var41 = b4.r(var30);
                  boolean var51 = false;
                  if (var16.getItem() != Items.EGG && var16.getItem() != Items.SNOWBALL) {
                     var51 = true;
                  } else if (var16.getCount() < var30.getCount()) {
                     var51 = true;
                  }

                  if (var51 && var41 != -1 && this.A()) {
                     this.d(var41);
                  }
               }
            } else if (this.s.b("Fishing Rod")) {
               ItemStack var14 = b.player.getItemBySlot(EquipmentSlot.OFFHAND);
               int var28 = b4.a(Items.FISHING_ROD);
               if (var28 != -1 && this.A() && var14.getItem() != Items.FISHING_ROD) {
                  this.d(var28);
               }
            } else if (this.s.b("Block")) {
               ItemStack var15 = b.player.getItemBySlot(EquipmentSlot.OFFHAND);
               ItemStack var29 = b4.m();
               if (var29 != null) {
                  int var40 = b4.r(var29);
                  boolean var50 = false;
                  if (ScaffoldModule.a(var15)) {
                     if (var15.getCount() < var29.getCount()) {
                        var50 = true;
                     }
                  } else {
                     var50 = true;
                  }

                  if (var50 && var40 != -1 && this.A()) {
                     this.d(var40);
                  }
               }
            }

            if (this.Q.l() && !this.s.b("Golden Apple")) {
               this.b((int)(this.R.p() - 1.0F), Items.GOLDEN_APPLE);
            }

            if (this.z.l()) {
               int var18 = (int)(this.A.p() - 1.0F);
               ItemStack var32 = b.player.getInventory().getItem(var18);
               ItemStack var43 = b4.m();
               if (var43 != null && (var43.getCount() > var32.getCount() || !ScaffoldModule.a(var32)) && !this.s.b("Block")) {
                  this.a(var18, var43);
               }

               if ((float)b4.i() > this.B.p()) {
                  ItemStack var52 = b4.l();
                  this.b(var52);
               }
            }

            if (this.x.l()) {
               int var19 = (int)(this.y.p() - 1.0F);
               ItemStack var33 = b.player.getInventory().getItem(var19);
               ItemStack var44 = b4.f();
               ItemStack var53 = b4.r();
               if (b4.y(var53) > b4.z(var44)) {
                  var44 = var53;
               }

               if (var44 != null) {
                  float var58 = b4.a(var33) ? b4.z(var33) : b4.y(var33);
                  float var56 = b4.a(var44) ? b4.z(var44) : b4.y(var44);
                  if (var56 > var58) {
                     this.a(var19, var44);
                  }
               }
            }

            if (this.C.l()) {
               int var20 = (int)(this.D.p() - 1.0F);
               ItemStack var34 = b4.o();
               ItemStack var45 = b.player.getInventory().getItem(var20);
               if (var34 != null && b4.b(var34) && (b4.x(var34) > b4.x(var45) || !b4.b(var45))) {
                  this.a(var20, var34);
               }
            }

            if (this.E.l()) {
               int var21 = (int)(this.F.p() - 1.0F);
               ItemStack var35 = b4.q();
               ItemStack var46 = b.player.getInventory().getItem(var21);
               if (var35 != null && b4.c(var35) && (b4.x(var35) > b4.x(var46) || !b4.c(var46))) {
                  this.a(var21, var35);
               }
            }

            if (this.Z.l() && !this.s.b("Fishing Rod")) {
               int var22 = (int)(this.aa.p() - 1.0F);
               ItemStack var36 = b4.h();
               ItemStack var47 = b.player.getInventory().getItem(var22);
               if (!(var47.getItem() instanceof FishingRodItem)) {
                  this.a(var22, var36);
               }
            }

            if (this.G.l()) {
               int var54 = (int)(this.H.p() - 1.0F);
               ItemStack var57 = b.player.getInventory().getItem(var54);
               float var23;
               float var37;
               ItemStack var48;
               if (this.I.b("Crossbow")) {
                  var48 = b4.v();
                  var37 = b4.B(var48);
                  var23 = b4.B(var57);
               } else if (this.I.b("Power Bow")) {
                  var48 = b4.z();
                  var37 = b4.w(var48);
                  var23 = b4.w(var57);
               } else {
                  var48 = b4.x();
                  var37 = b4.v(var48);
                  var23 = b4.v(var57);
               }

               if (var48 == null) {
                  var48 = b4.v();
                  var37 = b4.B(var48);
                  var23 = b4.B(var57);
               }

               if (var48 == null) {
                  var48 = b4.z();
                  var37 = b4.w(var48);
                  var23 = b4.w(var57);
               }

               if (var48 == null) {
                  var48 = b4.x();
                  var37 = b4.v(var48);
                  var23 = b4.v(var57);
               }

               if (var48 != null && var37 > var23) {
                  this.a(var54, var48);
               }

               if ((float)b4.c(Items.ARROW) > this.J.p()) {
                  ItemStack var59 = b4.k();
                  this.b(var59);
               }
            }

            if (this.M.l()) {
               this.b((int)(this.N.p() - 1.0F), Items.ENDER_PEARL);
            }

            if (this.K.l()) {
               this.b((int)(this.L.p() - 1.0F), Items.WATER_BUCKET);
            }

            if (this.O.l()) {
               this.b((int)(this.P.p() - 1.0F), Items.FIRE_CHARGE);
            }

            if (this.V.l()) {
               if ((float)(b4.c(Items.EGG) + b4.c(Items.SNOWBALL)) > this.Y.p()) {
                  ItemStack var24 = b4.j();
                  this.b(var24);
               }

               if (this.W.l() && !this.s.b("Projectile")) {
                  int var25 = (int)(this.X.p() - 1.0F);
                  if (b4.c(Items.EGG) > 0) {
                     this.b(var25, Items.EGG);
                  } else if (b4.c(Items.SNOWBALL) > 0) {
                     this.b(var25, Items.SNOWBALL);
                  }
               }
            }

            if (this.S.l()) {
               List var26 = IntStream.range(0, 36).boxed().collect(Collectors.toList());
               Collections.shuffle(var26);

               for (Integer var49 : (Iterable<Integer>)var26) {
                  ItemStack var55 = b.player.getInventory().getItem(var49);
                  if (!var55.isEmpty() && !this.a(var55)) {
                     this.b(var55);
                  }
               }
            }
         }
      }
   }

   private void d(int var1) {
      if (var1 < 9) {
         this.a(var1 + 36, 40, ClickType.SWAP);
      } else {
         this.a(var1, 40, ClickType.SWAP);
      }

      this.ae = true;
      m.a();
   }

   private void b(ItemStack var1) {
      int var2;
      if (b4.s(var1) && this.A() && (var2 = b4.r(var1)) != -1) {
         if (var2 < 9) {
            this.a(var2 + 36, 1, ClickType.THROW);
         } else {
            this.a(var2, 1, ClickType.THROW);
         }

         this.ae = true;
         m.a();
      }
   }

   private void a(int var1, ItemStack var2) {
      ItemStack var4 = b.player.getInventory().getItem(var1);
      int var3;
      if (b4.s(var4) && var2 != var4 && this.A() && (var3 = b4.r(var2)) != -1) {
         if (var3 < 9) {
            this.a(var3 + 36, var1, ClickType.SWAP);
         } else {
            this.a(var3, var1, ClickType.SWAP);
         }

         this.ae = true;
         m.a();
      }
   }

   private void b(int var1, Item var2) {
      ItemStack var4 = b.player.getInventory().getItem(var1);
      int var3;
      if (b4.s(var4) && this.A() && (var3 = b4.a(var2)) != -1) {
         ItemStack var5 = b.player.getInventory().getItem(var3);
         if (var4.getItem() != var2 || var4.getItem() == var2 && var4.getCount() < var5.getCount()) {
            if (var3 < 9) {
               this.a(var3 + 36, var1, ClickType.SWAP);
            } else {
               this.a(var3, var1, ClickType.SWAP);
            }

            this.ae = true;
            m.a();
         }
      }
   }

   private Boolean C() {
      return this.Z.l() && !this.s.b("Fishing Rod");
   }

   private Boolean D() {
      return !this.s.b("Fishing Rod");
   }

   private Boolean E() {
      return this.V.l();
   }

   private Boolean F() {
      return this.W.l() && this.V.l() && !this.s.b("Projectile");
   }

   private Boolean G() {
      return this.V.l() && !this.s.b("Projectile");
   }

   private Boolean H() {
      return this.S.l();
   }

   private Boolean I() {
      return this.S.l();
   }

   private Boolean J() {
      return this.Q.l() && !this.s.b("Golden Apple");
   }

   private Boolean K() {
      return !this.s.b("Golden Apple");
   }

   private Boolean L() {
      return this.O.l();
   }

   private Boolean M() {
      return this.M.l();
   }

   private Boolean N() {
      return this.K.l();
   }

   private Boolean O() {
      return this.G.l();
   }

   private Boolean P() {
      return this.G.l();
   }

   private Boolean Q() {
      return this.G.l();
   }

   private Boolean R() {
      return this.E.l();
   }

   private Boolean S() {
      return this.C.l();
   }

   private Boolean T() {
      return this.z.l();
   }

   private Boolean U() {
      return this.z.l() && !this.s.b("Block");
   }

   private Boolean V() {
      return !this.s.b("Block");
   }

   private Boolean W() {
      return this.x.l();
   }
}

