package a;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "ChestStealer",
   c = "Automatically steals items from chests",
   d = ModuleCategory.MISC
)
public class ChestStealerModule extends Module {
   private static final c_ m = new c_();
   private final cm__636d o = cI__6349.a(this, "Delay (ms)").a(110.0F).d(10.0F).b(0.0F).c(500.0F).a().d();
   private final cl__636c p = cI__6349.a(this, "Ender Chest").a(false).a().c();
   private final cl__636c q = cI__6349.a(this, "ACA Bypass").a(true).a().c();
   private Screen r;
   private long s;
   private long t;
   private long u;

   public static boolean c() {
      return !m.a(150.0);
   }

   @b(1)
   public void a(Z__5a var1) {
      if (!dT__6454.b()) {
         if (var1.c() == n__6e.PRE && b.player != null) {
            long var2 = System.currentTimeMillis();
            Screen var4 = b.screen;
            if (var4 instanceof ContainerScreen var5) {
               ChestMenu var6 = (ChestMenu)var5.getMenu();
               if (var4 != this.r) {
                  m.a();
                  this.s = var2;
                  this.t = 0L;
                  this.u = 0L;
               } else {
                  String var7 = var5.getTitle().getString();
                  String var8 = Component.translatable("container.chest").getString();
                  String var9 = Component.translatable("container.chestDouble").getString();
                  String var10 = Component.translatable("container.enderchest").getString();
                  if (var7.equals(var8) || var7.equals(var9) || var7.equals("Chest") || this.p.l() && var7.equals(var10)) {
                     if (this.a(var6) && this.b(var2)) {
                        b.player.closeContainer();
                     } else {
                        List var11 = IntStream.range(0, var6.getRowCount() * 9).boxed().collect(Collectors.toList());
                        Collections.shuffle(var11);

                        for (Integer var13 : (Iterable<Integer>)var11) {
                           ItemStack var14 = var6.getSlot(var13).getItem();
                           if (a(var14) && this.a(var6, var14) && this.a(var2)) {
                              b.gameMode.handleInventoryMouseClick(var6.containerId, var13, 0, ClickType.QUICK_MOVE, b.player);
                              this.c(var2);
                              m.a();
                              break;
                           }
                        }
                     }
                  }
               }
            }

            this.r = var4;
         }
      }
   }

   private boolean a(long var1) {
      if (!this.q.l()) {
         return m.a((double)this.o.p());
      } else if (b.player.isShiftKeyDown()) {
         return false;
      } else if (b.player.isSprinting()) {
         b.player.setSprinting(false);
         b.options.keySprint.setDown(false);
         return false;
      } else {
         return var1 - this.s < 300L ? false : this.t == 0L || var1 - this.t >= this.u;
      }
   }

   private boolean b(long var1) {
      return !this.q.l() ? m.a((double)this.o.p()) : var1 - this.s >= 500L && (this.t == 0L || var1 - this.t >= 220L);
   }

   private void c(long var1) {
      long var3 = Math.max(150L, (long)this.o.p());
      double var5 = Math.pow(Math.random(), 1.4);
      double var7 = 1.0 + 2.6 * var5;
      if (Math.random() < 0.07) {
         var7 += 2.5 + Math.random() * 3.5;
      }

      this.u = (long)((double)var3 * var7);
      this.t = var1;
   }

   private boolean a(ChestMenu var1, ItemStack var2) {
      if (!b4.C(var2) && !b4.j(var2)) {
         for (int var3 = 0; var3 < var1.getRowCount() * 9; var3++) {
            ItemStack var6 = var1.getSlot(var3).getItem();
            if (b4.f(var2) && b4.f(var6)
               ? b4.e(var2) == b4.e(var6) && b4.A(var6) > b4.A(var2)
               : (
                  b4.a(var2) && b4.a(var6)
                     ? b4.z(var6) > b4.z(var2)
                     : (
                        b4.b(var2) && b4.b(var6)
                           ? b4.x(var6) > b4.x(var2)
                           : (b4.c(var2) && b4.c(var6) ? b4.x(var6) > b4.x(var2) : b4.d(var2) && b4.d(var6) && b4.x(var6) > b4.x(var2))
                     )
               )) {
               return false;
            }
         }

         return true;
      } else {
         return true;
      }
   }

   private boolean a(ChestMenu var1) {
      for (int var2 = 0; var2 < var1.getRowCount() * 9; var2++) {
         ItemStack var3 = var1.getSlot(var2).getItem();
         if (!var3.isEmpty() && a(var3) && this.a(var1, var3)) {
            return false;
         }
      }

      return true;
   }

   public static boolean a(ItemStack var0) {
      if (var0.isEmpty()) {
         return false;
      } else if (b4.C(var0) || b4.j(var0)) {
         return true;
      } else if (b4.f(var0)) {
         EquipmentSlot var10 = b4.e(var0);
         float var3 = b4.A(var0);
         return !(var3 <= b4.a(var10));
      } else if (b4.a(var0)) {
         float var9 = b4.z(var0);
         return !(var9 <= b4.e());
      } else if (b4.b(var0)) {
         float var8 = b4.x(var0);
         return !(var8 <= b4.n());
      } else if (b4.c(var0)) {
         float var7 = b4.x(var0);
         return !(var7 <= b4.p());
      } else if (b4.d(var0)) {
         float var6 = b4.x(var0);
         return !(var6 <= b4.s());
      } else if (var0.getItem() instanceof CrossbowItem) {
         float var5 = b4.B(var0);
         return !(var5 <= b4.u());
      } else if (var0.getItem() instanceof BowItem && b4.t(var0)) {
         float var4 = b4.v(var0);
         return !(var4 <= b4.w());
      } else if (var0.getItem() instanceof BowItem && b4.u(var0)) {
         float var2 = b4.w(var0);
         return !(var2 <= b4.y());
      } else if (var0.getItem() == Items.COMPASS) {
         return !b4.b(var0.getItem());
      } else if (var0.getItem() == Items.WATER_BUCKET && b4.c(Items.WATER_BUCKET) >= InventoryManagerModule.t()) {
         return false;
      } else if (var0.getItem() == Items.LAVA_BUCKET && b4.c(Items.LAVA_BUCKET) >= InventoryManagerModule.u()) {
         return false;
      } else if (var0.getItem() instanceof BlockItem && ScaffoldModule.a(var0) && b4.i() + var0.getCount() >= InventoryManagerModule.c()) {
         return false;
      } else if (var0.getItem() == Items.ARROW && b4.c(Items.ARROW) + var0.getCount() >= InventoryManagerModule.s()) {
         return false;
      } else if (var0.getItem() instanceof FishingRodItem && b4.c(Items.FISHING_ROD) >= 1) {
         return false;
      } else if (var0.getItem() != Items.SNOWBALL && var0.getItem() != Items.EGG
         || b4.c(Items.SNOWBALL) + b4.c(Items.EGG) + var0.getCount() < InventoryManagerModule.r() && InventoryManagerModule.q()) {
         return b4.h(var0) ? false : b4.D(var0);
      } else {
         return false;
      }
   }
}

