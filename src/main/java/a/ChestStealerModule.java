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
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "ChestStealer",
   description = "Automatically steals items from chests",
   category = ModuleCategory.MISC
)
public class ChestStealerModule extends Module {
   private static final MillisTimer timer = new MillisTimer();
   private final FloatValue settingDelayMs = ValueBuilder.create(this, "Delay (ms)").defaultValue(110.0F).increment(10.0F).minimum(0.0F).maximum(500.0F).build().asFloat();
   private final BooleanValue settingEnderChest = ValueBuilder.create(this, "Ender Chest").defaultValue(false).build().asBoolean();
   private final BooleanValue settingACABypass = ValueBuilder.create(this, "ACA Bypass").defaultValue(true).build().asBoolean();
   private Screen r;
   private long s;
   private long t;
   private long u;

   public static boolean c() {
      return !timer.a(150.0);
   }

   @Subscribe(1)
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (!InteractionUtils.b()) {
         if (paramMovementPacketEvent.getPhase() == EventPhase.PRE && minecraft.player != null) {
            long localLong = System.currentTimeMillis();
            Screen localScreen = minecraft.screen;
            if (localScreen instanceof ContainerScreen localContainerScreen) {
               ChestMenu localChestMenu = (ChestMenu)localContainerScreen.getMenu();
               if (localScreen != this.r) {
                  timer.a();
                  this.s = localLong;
                  this.t = 0L;
                  this.u = 0L;
               } else {
                  String localString = localContainerScreen.getTitle().getString();
                  String localString2 = Component.translatable("container.chest").getString();
                  String localString3 = Component.translatable("container.chestDouble").getString();
                  String localString4 = Component.translatable("container.enderchest").getString();
                  if (localString.equals(localString2) || localString.equals(localString3) || localString.equals("Chest") || this.settingEnderChest.getValue() && localString.equals(localString4)) {
                     if (this.a(localChestMenu) && this.b(localLong)) {
                        minecraft.player.closeContainer();
                     } else {
                        List localList = IntStream.range(0, localChestMenu.getRowCount() * 9).boxed().collect(Collectors.toList());
                        Collections.shuffle(localList);

                        for (Integer localInteger : (Iterable<Integer>)localList) {
                           ItemStack localItemStack = localChestMenu.getSlot(localInteger).getItem();
                           if (a(localItemStack) && this.a(localChestMenu, localItemStack) && this.a(localLong)) {
                              minecraft.gameMode.handleInventoryMouseClick(localChestMenu.containerId, localInteger, 0, ClickType.QUICK_MOVE, minecraft.player);
                              this.c(localLong);
                              timer.a();
                              break;
                           }
                        }
                     }
                  }
               }
            }

            this.r = localScreen;
         }
      }
   }

   private boolean a(long paramLong) {
      if (!this.settingACABypass.getValue()) {
         return timer.a((double)this.settingDelayMs.getValue());
      } else if (minecraft.player.isShiftKeyDown()) {
         return false;
      } else if (minecraft.player.isSprinting()) {
         minecraft.player.setSprinting(false);
         minecraft.options.keySprint.setDown(false);
         return false;
      } else {
         return paramLong - this.s < 300L ? false : this.t == 0L || paramLong - this.t >= this.u;
      }
   }

   private boolean b(long paramLong) {
      return !this.settingACABypass.getValue() ? timer.a((double)this.settingDelayMs.getValue()) : paramLong - this.s >= 500L && (this.t == 0L || paramLong - this.t >= 220L);
   }

   private void c(long paramLong) {
      long localLong = Math.max(150L, (long)this.settingDelayMs.getValue());
      double localDouble = Math.pow(Math.random(), 1.4);
      double localDouble2 = 1.0 + 2.6 * localDouble;
      if (Math.random() < 0.07) {
         localDouble2 += 2.5 + Math.random() * 3.5;
      }

      this.u = (long)((double)localLong * localDouble2);
      this.t = paramLong;
   }

   private boolean a(ChestMenu paramChestMenu, ItemStack paramItemStack) {
      if (!InventoryItemUtils.C(paramItemStack) && !InventoryItemUtils.j(paramItemStack)) {
         for (int index = 0; index < paramChestMenu.getRowCount() * 9; index++) {
            ItemStack localItemStack = paramChestMenu.getSlot(index).getItem();
            if (InventoryItemUtils.f(paramItemStack) && InventoryItemUtils.f(localItemStack)
               ? InventoryItemUtils.e(paramItemStack) == InventoryItemUtils.e(localItemStack) && InventoryItemUtils.A(localItemStack) > InventoryItemUtils.A(paramItemStack)
               : (
                  InventoryItemUtils.a(paramItemStack) && InventoryItemUtils.a(localItemStack)
                     ? InventoryItemUtils.z(localItemStack) > InventoryItemUtils.z(paramItemStack)
                     : (
                        InventoryItemUtils.b(paramItemStack) && InventoryItemUtils.b(localItemStack)
                           ? InventoryItemUtils.x(localItemStack) > InventoryItemUtils.x(paramItemStack)
                           : (InventoryItemUtils.c(paramItemStack) && InventoryItemUtils.c(localItemStack) ? InventoryItemUtils.x(localItemStack) > InventoryItemUtils.x(paramItemStack) : InventoryItemUtils.d(paramItemStack) && InventoryItemUtils.d(localItemStack) && InventoryItemUtils.x(localItemStack) > InventoryItemUtils.x(paramItemStack))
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

   private boolean a(ChestMenu paramChestMenu) {
      for (int index = 0; index < paramChestMenu.getRowCount() * 9; index++) {
         ItemStack localItemStack = paramChestMenu.getSlot(index).getItem();
         if (!localItemStack.isEmpty() && a(localItemStack) && this.a(paramChestMenu, localItemStack)) {
            return false;
         }
      }

      return true;
   }

   public static boolean a(ItemStack paramItemStack) {
      if (paramItemStack.isEmpty()) {
         return false;
      } else if (InventoryItemUtils.C(paramItemStack) || InventoryItemUtils.j(paramItemStack)) {
         return true;
      } else if (InventoryItemUtils.f(paramItemStack)) {
         EquipmentSlot localEquipmentSlot = InventoryItemUtils.e(paramItemStack);
         float localFloat = InventoryItemUtils.A(paramItemStack);
         return !(localFloat <= InventoryItemUtils.a(localEquipmentSlot));
      } else if (InventoryItemUtils.a(paramItemStack)) {
         float localFloat2 = InventoryItemUtils.z(paramItemStack);
         return !(localFloat2 <= InventoryItemUtils.e());
      } else if (InventoryItemUtils.b(paramItemStack)) {
         float localFloat3 = InventoryItemUtils.x(paramItemStack);
         return !(localFloat3 <= InventoryItemUtils.n());
      } else if (InventoryItemUtils.c(paramItemStack)) {
         float localFloat4 = InventoryItemUtils.x(paramItemStack);
         return !(localFloat4 <= InventoryItemUtils.p());
      } else if (InventoryItemUtils.d(paramItemStack)) {
         float localFloat5 = InventoryItemUtils.x(paramItemStack);
         return !(localFloat5 <= InventoryItemUtils.s());
      } else if (paramItemStack.getItem() instanceof CrossbowItem) {
         float localFloat6 = InventoryItemUtils.B(paramItemStack);
         return !(localFloat6 <= InventoryItemUtils.u());
      } else if (paramItemStack.getItem() instanceof BowItem && InventoryItemUtils.t(paramItemStack)) {
         float localFloat7 = InventoryItemUtils.v(paramItemStack);
         return !(localFloat7 <= InventoryItemUtils.w());
      } else if (paramItemStack.getItem() instanceof BowItem && InventoryItemUtils.u(paramItemStack)) {
         float localFloat8 = InventoryItemUtils.w(paramItemStack);
         return !(localFloat8 <= InventoryItemUtils.y());
      } else if (paramItemStack.getItem() == Items.COMPASS) {
         return !InventoryItemUtils.b(paramItemStack.getItem());
      } else if (paramItemStack.getItem() == Items.WATER_BUCKET && InventoryItemUtils.c(Items.WATER_BUCKET) >= InventoryManagerModule.t()) {
         return false;
      } else if (paramItemStack.getItem() == Items.LAVA_BUCKET && InventoryItemUtils.c(Items.LAVA_BUCKET) >= InventoryManagerModule.u()) {
         return false;
      } else if (paramItemStack.getItem() instanceof BlockItem && ScaffoldModule.a(paramItemStack) && InventoryItemUtils.i() + paramItemStack.getCount() >= InventoryManagerModule.c()) {
         return false;
      } else if (paramItemStack.getItem() == Items.ARROW && InventoryItemUtils.c(Items.ARROW) + paramItemStack.getCount() >= InventoryManagerModule.s()) {
         return false;
      } else if (paramItemStack.getItem() instanceof FishingRodItem && InventoryItemUtils.c(Items.FISHING_ROD) >= 1) {
         return false;
      } else if (paramItemStack.getItem() != Items.SNOWBALL && paramItemStack.getItem() != Items.EGG
         || InventoryItemUtils.c(Items.SNOWBALL) + InventoryItemUtils.c(Items.EGG) + paramItemStack.getCount() < InventoryManagerModule.r() && InventoryManagerModule.q()) {
         return InventoryItemUtils.h(paramItemStack) ? false : InventoryItemUtils.D(paramItemStack);
      } else {
         return false;
      }
   }
}

