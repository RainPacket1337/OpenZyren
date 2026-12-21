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
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "InventoryManager",
   description = "Automatically manage your inventory",
   category = ModuleCategory.MISC
)
public class InventoryManagerModule extends Module {
   private static final MillisTimer timer = new MillisTimer();
   private int o = 0;
   private boolean p = false;
   private int q = 999;
   private final FloatValue r = ValueBuilder.create(this, "Delay (ms)").defaultValue(110.0F).increment(10.0F).minimum(0.0F).maximum(500.0F).build().asFloat();
   ModeValue s = ValueBuilder.create(this, "Offhand Items").modes("None", "Golden Apple", "Projectile", "Fishing Rod", "Block").build().asMode();
   BooleanValue t = ValueBuilder.create(this, "Auto Armor").defaultValue(true).build().asBoolean();
   BooleanValue u = ValueBuilder.create(this, "Inventory Only").defaultValue(false).build().asBoolean();
   BooleanValue v = ValueBuilder.create(this, "Pause On KillAura").defaultValue(true).build().asBoolean();
   BooleanValue w = ValueBuilder.create(this, "ACA Bypass").defaultValue(true).build().asBoolean();
   BooleanValue x = ValueBuilder.create(this, "Switch Sword").defaultValue(true).build().asBoolean();
   FloatValue y = ValueBuilder.create(this, "Sword Slot").defaultValue(1.0F).increment(1.0F).minimum(1.0F).maximum(9.0F).visibleWhen(this::W).build().asFloat();
   BooleanValue z = ValueBuilder.create(this, "Switch Block").visibleWhen(this::V).defaultValue(true).build().asBoolean();
   FloatValue settingBlockSlot = ValueBuilder.create(this, "Block Slot").defaultValue(2.0F).increment(1.0F).minimum(1.0F).maximum(9.0F).visibleWhen(this::U).build().asFloat();
   FloatValue settingMaxBlockSize = ValueBuilder.create(this, "Max Block Size").defaultValue(256.0F).increment(64.0F).minimum(64.0F).maximum(512.0F).visibleWhen(this::T).build().asFloat();
   BooleanValue settingSwitchPickaxe = ValueBuilder.create(this, "Switch Pickaxe").defaultValue(true).build().asBoolean();
   FloatValue settingPickaxeSlot = ValueBuilder.create(this, "Pickaxe Slot").defaultValue(3.0F).increment(1.0F).minimum(1.0F).maximum(9.0F).visibleWhen(this::S).build().asFloat();
   BooleanValue settingSwitchAxe = ValueBuilder.create(this, "Switch Axe").defaultValue(true).build().asBoolean();
   FloatValue settingAxeSlot = ValueBuilder.create(this, "Axe Slot").defaultValue(4.0F).increment(1.0F).minimum(1.0F).maximum(9.0F).visibleWhen(this::R).build().asFloat();
   BooleanValue settingSwitchBowOrCrossbow = ValueBuilder.create(this, "Switch Bow or Crossbow").defaultValue(true).build().asBoolean();
   FloatValue settingBowSlot = ValueBuilder.create(this, "Bow Slot").defaultValue(5.0F).increment(1.0F).minimum(1.0F).maximum(9.0F).visibleWhen(this::Q).build().asFloat();
   ModeValue settingBowPriority = ValueBuilder.create(this, "Bow Priority").modes("Crossbow", "Power Bow", "Punch Bow").visibleWhen(this::P).build().asMode();
   FloatValue settingMaxArrowSize = ValueBuilder.create(this, "Max Arrow Size").defaultValue(256.0F).increment(64.0F).minimum(64.0F).maximum(512.0F).visibleWhen(this::O).build().asFloat();
   BooleanValue settingSwitchWaterBucket = ValueBuilder.create(this, "Switch Water Bucket").defaultValue(true).build().asBoolean();
   FloatValue settingWaterBucketSlot = ValueBuilder.create(this, "Water Bucket Slot").defaultValue(6.0F).increment(1.0F).minimum(1.0F).maximum(9.0F).visibleWhen(this::N).build().asFloat();
   BooleanValue settingSwitchEnderPearl = ValueBuilder.create(this, "Switch Ender Pearl").defaultValue(true).build().asBoolean();
   FloatValue settingEnderPearlSlot = ValueBuilder.create(this, "Ender Pearl Slot").defaultValue(7.0F).increment(1.0F).minimum(1.0F).maximum(9.0F).visibleWhen(this::M).build().asFloat();
   BooleanValue settingSwitchFireball = ValueBuilder.create(this, "Switch Fireball").defaultValue(true).build().asBoolean();
   FloatValue settingFireballSlot = ValueBuilder.create(this, "Fireball Slot").defaultValue(8.0F).increment(1.0F).minimum(1.0F).maximum(9.0F).visibleWhen(this::L).build().asFloat();
   BooleanValue settingSwitchGoldenApple = ValueBuilder.create(this, "Switch Golden Apple").visibleWhen(this::K).defaultValue(true).build().asBoolean();
   FloatValue settingGoldenAppleSlot = ValueBuilder.create(this, "Golden Apple Slot").defaultValue(9.0F).increment(1.0F).minimum(1.0F).maximum(9.0F).visibleWhen(this::J).build().asFloat();
   BooleanValue settingThrowItems = ValueBuilder.create(this, "Throw Items").defaultValue(true).build().asBoolean();
   FloatValue settingKeepWaterBuckets = ValueBuilder.create(this, "Keep Water Buckets").defaultValue(1.0F).increment(1.0F).minimum(0.0F).maximum(5.0F).visibleWhen(this::I).build().asFloat();
   FloatValue settingKeepLavaBuckets = ValueBuilder.create(this, "Keep Lava Buckets").defaultValue(1.0F).increment(1.0F).minimum(0.0F).maximum(5.0F).visibleWhen(this::H).build().asFloat();
   BooleanValue settingKeepEggsSnowballs = ValueBuilder.create(this, "Keep Eggs & Snowballs").defaultValue(true).build().asBoolean();
   BooleanValue settingSwitchEggsSnowballs = ValueBuilder.create(this, "Switch Eggs & Snowballs").defaultValue(false).visibleWhen(this::G).build().asBoolean();
   FloatValue settingEggsSnowballsSlot = ValueBuilder.create(this, "Eggs & Snowballs Slot").defaultValue(9.0F).increment(1.0F).minimum(1.0F).maximum(9.0F).visibleWhen(this::F).build().asFloat();
   FloatValue settingMaxEggsSnowballsSize = ValueBuilder.create(this, "Max Eggs & Snowballs Size").defaultValue(64.0F).increment(16.0F).minimum(16.0F).maximum(256.0F).visibleWhen(this::E).build().asFloat();
   BooleanValue settingSwitchRod = ValueBuilder.create(this, "Switch Rod").visibleWhen(this::D).defaultValue(false).build().asBoolean();
   FloatValue settingRodSlot = ValueBuilder.create(this, "Rod Slot").defaultValue(9.0F).increment(1.0F).minimum(1.0F).maximum(9.0F).visibleWhen(this::C).build().asFloat();
   int ab = 0;
   private static final EquipmentSlot[] ac = new EquipmentSlot[]{EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD};
   private boolean ad = false;
   private boolean ae = false;
   private Screen af;
   private long ag;
   private long ah;
   private long ai;

   public static int c() {
      return (int)((InventoryManagerModule)NavenClient.getInstance().getModuleManager().getModule(InventoryManagerModule.class)).settingMaxBlockSize.getValue();
   }

   public static boolean q() {
      return ((InventoryManagerModule)NavenClient.getInstance().getModuleManager().getModule(InventoryManagerModule.class)).settingKeepEggsSnowballs.getValue();
   }

   public static int r() {
      return (int)((InventoryManagerModule)NavenClient.getInstance().getModuleManager().getModule(InventoryManagerModule.class)).settingMaxEggsSnowballsSize.getValue();
   }

   public static int s() {
      return (int)((InventoryManagerModule)NavenClient.getInstance().getModuleManager().getModule(InventoryManagerModule.class)).settingMaxArrowSize.getValue();
   }

   public static int t() {
      return (int)((InventoryManagerModule)NavenClient.getInstance().getModuleManager().getModule(InventoryManagerModule.class)).settingKeepWaterBuckets.getValue();
   }

   public static int u() {
      return (int)((InventoryManagerModule)NavenClient.getInstance().getModuleManager().getModule(InventoryManagerModule.class)).settingKeepLavaBuckets.getValue();
   }

   public boolean a(ItemStack paramItemStack) {
      if (paramItemStack.isEmpty()) {
         return false;
      } else if (InventoryItemUtils.C(paramItemStack)) {
         return true;
      } else if (paramItemStack.getDisplayName().getString().contains("点击使用")) {
         return true;
      } else if (InventoryItemUtils.f(paramItemStack)) {
         EquipmentSlot localEquipmentSlot = InventoryItemUtils.e(paramItemStack);
         float localFloat = InventoryItemUtils.A(paramItemStack);
         if (InventoryItemUtils.b(localEquipmentSlot) >= localFloat) {
            return false;
         } else {
            float localFloat2 = InventoryItemUtils.a(localEquipmentSlot);
            return !(localFloat < localFloat2);
         }
      } else if (InventoryItemUtils.a(paramItemStack)) {
         return InventoryItemUtils.f() == paramItemStack;
      } else if (InventoryItemUtils.b(paramItemStack)) {
         return InventoryItemUtils.o() == paramItemStack;
      } else if (InventoryItemUtils.c(paramItemStack) && !InventoryItemUtils.j(paramItemStack)) {
         return InventoryItemUtils.q() == paramItemStack;
      } else if (InventoryItemUtils.d(paramItemStack)) {
         return InventoryItemUtils.t() == paramItemStack;
      } else if (paramItemStack.getItem() instanceof CrossbowItem) {
         return InventoryItemUtils.v() == paramItemStack;
      } else if (paramItemStack.getItem() instanceof BowItem && InventoryItemUtils.t(paramItemStack)) {
         return InventoryItemUtils.x() == paramItemStack;
      } else if (paramItemStack.getItem() instanceof BowItem && InventoryItemUtils.u(paramItemStack)) {
         return InventoryItemUtils.z() == paramItemStack;
      } else if (paramItemStack.getItem() instanceof BowItem && InventoryItemUtils.c(Items.BOW) > 1) {
         return false;
      } else if (paramItemStack.getItem() == Items.WATER_BUCKET && InventoryItemUtils.c(Items.WATER_BUCKET) > t()) {
         return false;
      } else if (paramItemStack.getItem() == Items.LAVA_BUCKET && InventoryItemUtils.c(Items.LAVA_BUCKET) > u()) {
         return false;
      } else if (paramItemStack.getItem() instanceof FishingRodItem && InventoryItemUtils.c(Items.FISHING_ROD) > 1) {
         return false;
      } else if ((paramItemStack.getItem() == Items.SNOWBALL || paramItemStack.getItem() == Items.EGG) && !q()) {
         return false;
      } else {
         return InventoryItemUtils.h(paramItemStack) ? false : InventoryItemUtils.D(paramItemStack);
      }
   }

   @Subscribe
   public void onMonitoredPacket(MonitoredPacketEvent paramMonitoredPacketEvent) {
      if (paramMonitoredPacketEvent.getPhase() == EventPhase.SEND) {
         if (paramMonitoredPacketEvent.getPacket() instanceof ServerboundContainerClosePacket) {
            this.ae = false;
         }

         if (this.ae && !this.u.getValue()) {
            if (paramMonitoredPacketEvent.getPacket() instanceof ServerboundMovePlayerPacket) {
               if (MovementDirectionUtils.a()) {
                  minecraft.getConnection().send(new ServerboundContainerClosePacket(minecraft.player.inventoryMenu.containerId));
               }
            } else if (paramMonitoredPacketEvent.getPacket() instanceof ServerboundUseItemOnPacket
               || paramMonitoredPacketEvent.getPacket() instanceof ServerboundUseItemPacket
               || paramMonitoredPacketEvent.getPacket() instanceof ServerboundInteractPacket
               || paramMonitoredPacketEvent.getPacket() instanceof ServerboundPlayerActionPacket) {
               minecraft.getConnection().send(new ServerboundContainerClosePacket(minecraft.player.inventoryMenu.containerId));
            }
         }
      }
   }

   private boolean v() {
      ArrayList localArrayList = new ArrayList();
      if (!this.settingKeepEggsSnowballs.getValue()) {
         this.settingSwitchEggsSnowballs.setValue(false);
      }

      localArrayList.add(Pair.of(this.x, this.y));
      localArrayList.add(Pair.of(this.settingSwitchPickaxe, this.settingPickaxeSlot));
      localArrayList.add(Pair.of(this.settingSwitchAxe, this.settingAxeSlot));
      localArrayList.add(Pair.of(this.settingSwitchBowOrCrossbow, this.settingBowSlot));
      localArrayList.add(Pair.of(this.settingSwitchWaterBucket, this.settingWaterBucketSlot));
      localArrayList.add(Pair.of(this.settingSwitchEnderPearl, this.settingEnderPearlSlot));
      localArrayList.add(Pair.of(this.settingSwitchFireball, this.settingFireballSlot));
      if (!this.s.isMode("Golden Apple")) {
         localArrayList.add(Pair.of(this.settingSwitchGoldenApple, this.settingGoldenAppleSlot));
      }

      if (!this.s.isMode("Projectile")) {
         localArrayList.add(Pair.of(this.settingSwitchEggsSnowballs, this.settingEggsSnowballsSlot));
      }

      if (!this.s.isMode("Fishing Rod")) {
         localArrayList.add(Pair.of(this.settingSwitchRod, this.settingRodSlot));
      }

      if (!this.s.isMode("Block")) {
         localArrayList.add(Pair.of(this.z, this.settingBlockSlot));
      }

      HashSet localHashSet = new HashSet();

      for (Pair localPair : (Iterable<Pair>)localArrayList) {
         if (((BooleanValue)localPair.getKey()).getValue()) {
            int localInt = (int)(((FloatValue)localPair.getValue()).getValue() - 1.0F);
            if (localHashSet.contains(localInt)) {
               return false;
            }

            localHashSet.add(localInt);
         }
      }

      return true;
   }

   @Subscribe
   public void onPlayerTick(PlayerTickEvent paramPlayerTickEvent) {
      if (!this.u.getValue() && minecraft.player != null) {
         boolean localBoolean = minecraft.player.isSprinting();
         if (this.p && !localBoolean) {
            this.o = Math.max(this.o, 2);
         }

         this.p = localBoolean;
         if (this.x()) {
            this.w();
         }
      }
   }

   public void w() {
      if (minecraft.player != null) {
         minecraft.options.keySprint.setDown(false);
         if (minecraft.player.isSprinting()) {
            minecraft.player.setSprinting(false);
            this.o = Math.max(this.o, 2);
         }
      }
   }

   public boolean x() {
      return this.isEnabled() && !this.u.getValue() && !this.y() && (this.z() || this.o > 0 || this.ae);
   }

   public boolean y() {
      if (minecraft.player == null) {
         return true;
      } else if (InventoryItemUtils.a()) {
         return true;
      } else if (ChestStealerModule.c()) {
         return true;
      } else if (NavenClient.getInstance().getModuleManager().getModule(ScaffoldModule.class).isEnabled()) {
         return true;
      } else if (InteractionDelayQuery.b()) {
         return true;
      } else {
         return this.v.getValue() && KillAuraModule.r != null ? true : this.u.getValue() && !(minecraft.screen instanceof InventoryScreen);
      }
   }

   public boolean z() {
      if (minecraft.player == null || minecraft.level == null) {
         return false;
      } else if (this.q < 5) {
         return true;
      } else {
         if (this.t.getValue()) {
            for (int index = 0; index < ac.length; index++) {
               ItemStack localItemStack = minecraft.player.getItemBySlot(ac[index]);
               if (InventoryItemUtils.f(localItemStack) && !localItemStack.isEmpty() && InventoryItemUtils.a(InventoryItemUtils.e(localItemStack)) > InventoryItemUtils.A(localItemStack)) {
                  return true;
               }
            }

            for (int index2 = 0; index2 < 36; index2++) {
               ItemStack localItemStack2 = minecraft.player.getInventory().getItem(index2);
               if (!localItemStack2.isEmpty() && InventoryItemUtils.f(localItemStack2)) {
                  EquipmentSlot localEquipmentSlot = InventoryItemUtils.e(localItemStack2);
                  float localFloat = InventoryItemUtils.A(localItemStack2);
                  if (InventoryItemUtils.a(localEquipmentSlot) == localFloat && InventoryItemUtils.b(localEquipmentSlot) < localFloat) {
                     return true;
                  }
               }
            }
         }

         if (this.ad) {
            return true;
         } else {
            if (this.s.isMode("Golden Apple")) {
               ItemStack localItemStack3 = minecraft.player.getItemBySlot(EquipmentSlot.OFFHAND);
               int localInt = InventoryItemUtils.a(Items.GOLDEN_APPLE);
               if (localInt != -1) {
                  if (localItemStack3.getItem() != Items.GOLDEN_APPLE) {
                     return true;
                  }

                  ItemStack localItemStack4 = minecraft.player.getInventory().getItem(localInt);
                  if (localItemStack3.getCount() + localItemStack4.getCount() <= 64) {
                     return true;
                  }
               }
            } else if (this.s.isMode("Projectile")) {
               ItemStack localItemStack5 = minecraft.player.getItemBySlot(EquipmentSlot.OFFHAND);
               ItemStack localItemStack6 = InventoryItemUtils.g();
               if (localItemStack6 != null && InventoryItemUtils.r(localItemStack6) != -1) {
                  if (localItemStack5.getItem() != Items.EGG && localItemStack5.getItem() != Items.SNOWBALL) {
                     return true;
                  }

                  if (localItemStack5.getCount() < localItemStack6.getCount()) {
                     return true;
                  }
               }
            } else if (this.s.isMode("Fishing Rod")) {
               ItemStack localItemStack7 = minecraft.player.getItemBySlot(EquipmentSlot.OFFHAND);
               if (InventoryItemUtils.a(Items.FISHING_ROD) != -1 && localItemStack7.getItem() != Items.FISHING_ROD) {
                  return true;
               }
            } else if (this.s.isMode("Block")) {
               ItemStack localItemStack8 = minecraft.player.getItemBySlot(EquipmentSlot.OFFHAND);
               ItemStack localItemStack9 = InventoryItemUtils.m();
               if (localItemStack9 != null && InventoryItemUtils.r(localItemStack9) != -1 && (!ScaffoldModule.a(localItemStack8) || localItemStack8.getCount() < localItemStack9.getCount())) {
                  return true;
               }
            }

            if (this.settingSwitchGoldenApple.getValue() && !this.s.isMode("Golden Apple") && this.a((int)(this.settingGoldenAppleSlot.getValue() - 1.0F), Items.GOLDEN_APPLE)) {
               return true;
            } else {
               if (this.z.getValue()) {
                  int localInt2 = (int)(this.settingBlockSlot.getValue() - 1.0F);
                  ItemStack localItemStack10 = minecraft.player.getInventory().getItem(localInt2);
                  ItemStack localItemStack11 = InventoryItemUtils.m();
                  if (localItemStack11 != null
                     && (localItemStack11.getCount() > localItemStack10.getCount() || !ScaffoldModule.a(localItemStack10))
                     && !this.s.isMode("Block")
                     && InventoryItemUtils.s(localItemStack10)
                     && InventoryItemUtils.r(localItemStack11) != -1) {
                     return true;
                  }

                  ItemStack localItemStack12;
                  if ((float)InventoryItemUtils.i() > this.settingMaxBlockSize.getValue() && InventoryItemUtils.s(localItemStack12 = InventoryItemUtils.l()) && InventoryItemUtils.r(localItemStack12) != -1) {
                     return true;
                  }
               }

               if (this.x.getValue()) {
                  int localInt3 = (int)(this.y.getValue() - 1.0F);
                  ItemStack localItemStack13 = minecraft.player.getInventory().getItem(localInt3);
                  ItemStack localItemStack14 = InventoryItemUtils.f();
                  ItemStack localItemStack15 = InventoryItemUtils.r();
                  if (InventoryItemUtils.y(localItemStack15) > InventoryItemUtils.z(localItemStack14)) {
                     localItemStack14 = localItemStack15;
                  }

                  if (localItemStack14 != null && InventoryItemUtils.s(localItemStack13) && InventoryItemUtils.r(localItemStack14) != -1) {
                     float localFloat2 = InventoryItemUtils.a(localItemStack13) ? InventoryItemUtils.z(localItemStack13) : InventoryItemUtils.y(localItemStack13);
                     float localFloat3 = InventoryItemUtils.a(localItemStack14) ? InventoryItemUtils.z(localItemStack14) : InventoryItemUtils.y(localItemStack14);
                     if (localFloat3 > localFloat2) {
                        return true;
                     }
                  }
               }

               if (this.settingSwitchPickaxe.getValue()) {
                  int localInt4 = (int)(this.settingPickaxeSlot.getValue() - 1.0F);
                  ItemStack localItemStack16 = InventoryItemUtils.o();
                  ItemStack localItemStack17 = minecraft.player.getInventory().getItem(localInt4);
                  if (localItemStack16 != null && InventoryItemUtils.b(localItemStack16) && InventoryItemUtils.s(localItemStack17) && InventoryItemUtils.r(localItemStack16) != -1 && (InventoryItemUtils.x(localItemStack16) > InventoryItemUtils.x(localItemStack17) || !InventoryItemUtils.b(localItemStack17))) {
                     return true;
                  }
               }

               if (this.settingSwitchAxe.getValue()) {
                  int localInt5 = (int)(this.settingAxeSlot.getValue() - 1.0F);
                  ItemStack localItemStack18 = InventoryItemUtils.q();
                  ItemStack localItemStack19 = minecraft.player.getInventory().getItem(localInt5);
                  if (localItemStack18 != null && InventoryItemUtils.c(localItemStack18) && InventoryItemUtils.s(localItemStack19) && InventoryItemUtils.r(localItemStack18) != -1 && (InventoryItemUtils.x(localItemStack18) > InventoryItemUtils.x(localItemStack19) || !InventoryItemUtils.c(localItemStack19))) {
                     return true;
                  }
               }

               if (this.settingSwitchRod.getValue() && !this.s.isMode("Fishing Rod")) {
                  int localInt6 = (int)(this.settingRodSlot.getValue() - 1.0F);
                  ItemStack localItemStack20 = InventoryItemUtils.h();
                  ItemStack localItemStack21 = minecraft.player.getInventory().getItem(localInt6);
                  if (localItemStack20 != null && InventoryItemUtils.s(localItemStack21) && !(localItemStack21.getItem() instanceof FishingRodItem) && InventoryItemUtils.r(localItemStack20) != -1) {
                     return true;
                  }
               }

               if (this.settingSwitchBowOrCrossbow.getValue()) {
                  int localInt7 = (int)(this.settingBowSlot.getValue() - 1.0F);
                  ItemStack localItemStack22 = minecraft.player.getInventory().getItem(localInt7);
                  float localFloat4;
                  float localFloat5;
                  ItemStack localItemStack23;
                  if (this.settingBowPriority.isMode("Crossbow")) {
                     localItemStack23 = InventoryItemUtils.v();
                     localFloat5 = InventoryItemUtils.B(localItemStack23);
                     localFloat4 = InventoryItemUtils.B(localItemStack22);
                  } else if (this.settingBowPriority.isMode("Power Bow")) {
                     localItemStack23 = InventoryItemUtils.z();
                     localFloat5 = InventoryItemUtils.w(localItemStack23);
                     localFloat4 = InventoryItemUtils.w(localItemStack22);
                  } else {
                     localItemStack23 = InventoryItemUtils.x();
                     localFloat5 = InventoryItemUtils.v(localItemStack23);
                     localFloat4 = InventoryItemUtils.v(localItemStack22);
                  }

                  if (localItemStack23 == null) {
                     localItemStack23 = InventoryItemUtils.v();
                     localFloat5 = InventoryItemUtils.B(localItemStack23);
                     localFloat4 = InventoryItemUtils.B(localItemStack22);
                  }

                  if (localItemStack23 == null) {
                     localItemStack23 = InventoryItemUtils.z();
                     localFloat5 = InventoryItemUtils.w(localItemStack23);
                     localFloat4 = InventoryItemUtils.w(localItemStack22);
                  }

                  if (localItemStack23 == null) {
                     localItemStack23 = InventoryItemUtils.x();
                     localFloat5 = InventoryItemUtils.v(localItemStack23);
                     localFloat4 = InventoryItemUtils.v(localItemStack22);
                  }

                  if (localItemStack23 != null && localFloat5 > localFloat4 && InventoryItemUtils.s(localItemStack22) && InventoryItemUtils.r(localItemStack23) != -1) {
                     return true;
                  }

                  ItemStack localItemStack24;
                  if ((float)InventoryItemUtils.c(Items.ARROW) > this.settingMaxArrowSize.getValue() && InventoryItemUtils.s(localItemStack24 = InventoryItemUtils.k()) && InventoryItemUtils.r(localItemStack24) != -1) {
                     return true;
                  }
               }

               if (this.settingSwitchEnderPearl.getValue() && this.a((int)(this.settingEnderPearlSlot.getValue() - 1.0F), Items.ENDER_PEARL)) {
                  return true;
               } else if (this.settingSwitchWaterBucket.getValue() && this.a((int)(this.settingWaterBucketSlot.getValue() - 1.0F), Items.WATER_BUCKET)) {
                  return true;
               } else if (this.settingSwitchFireball.getValue() && this.a((int)(this.settingFireballSlot.getValue() - 1.0F), Items.FIRE_CHARGE)) {
                  return true;
               } else {
                  if (this.settingKeepEggsSnowballs.getValue()) {
                     ItemStack localItemStack25;
                     if ((float)(InventoryItemUtils.c(Items.EGG) + InventoryItemUtils.c(Items.SNOWBALL)) > this.settingMaxEggsSnowballsSize.getValue() && InventoryItemUtils.s(localItemStack25 = InventoryItemUtils.j()) && InventoryItemUtils.r(localItemStack25) != -1) {
                        return true;
                     }

                     if (this.settingSwitchEggsSnowballs.getValue() && !this.s.isMode("Projectile")) {
                        int localInt8 = (int)(this.settingEggsSnowballsSlot.getValue() - 1.0F);
                        if (InventoryItemUtils.c(Items.EGG) > 0 ? this.a(localInt8, Items.EGG) : InventoryItemUtils.c(Items.SNOWBALL) > 0 && this.a(localInt8, Items.SNOWBALL)) {
                           return true;
                        }
                     }
                  }

                  if (!this.settingThrowItems.getValue()) {
                     return false;
                  } else {
                     for (int index3 = 0; index3 < 36; index3++) {
                        ItemStack localItemStack26 = minecraft.player.getInventory().getItem(index3);
                        if (!localItemStack26.isEmpty() && !this.a(localItemStack26) && InventoryItemUtils.s(localItemStack26) && InventoryItemUtils.r(localItemStack26) != -1) {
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

   private boolean a(int paramInt, Item paramItem) {
      ItemStack localItemStack = minecraft.player.getInventory().getItem(paramInt);
      if (!InventoryItemUtils.s(localItemStack)) {
         return false;
      } else {
         int localInt = InventoryItemUtils.a(paramItem);
         if (localInt == -1) {
            return false;
         } else {
            ItemStack localItemStack2 = minecraft.player.getInventory().getItem(localInt);
            return localItemStack.getItem() != paramItem || localItemStack.getCount() < localItemStack2.getCount();
         }
      }
   }

   private void a(int paramInt, int paramInt2, ClickType paramClickType) {
      if (!InteractionUtils.b()) {
         minecraft.gameMode.handleInventoryMouseClick(minecraft.player.inventoryMenu.containerId, paramInt, paramInt2, paramClickType, minecraft.player);
         this.B();
      }
   }

   private boolean A() {
      if (minecraft.player == null) {
         return false;
      } else if (!this.w.getValue()) {
         return timer.a((double)this.r.getValue());
      } else {
         long localLong = System.currentTimeMillis();
         if (this.u.getValue() && localLong - this.ag < 300L) {
            return false;
         } else {
            return !minecraft.player.isSprinting() && !minecraft.player.isShiftKeyDown() ? this.ah == 0L || localLong - this.ah >= this.ai : false;
         }
      }
   }

   private void B() {
      long localLong = Math.max(150L, (long)this.r.getValue());
      double localDouble = Math.pow(Math.random(), 1.4);
      double localDouble2 = 1.0 + 2.6 * localDouble;
      if (Math.random() < 0.07) {
         localDouble2 += 2.5 + Math.random() * 3.5;
      }

      this.ai = (long)((double)localLong * localDouble2);
      this.ah = System.currentTimeMillis();
   }

   public static void c(int paramInt) {
      if (minecraft.player != null && minecraft.screen == null && minecraft.getConnection() != null) {
         InventoryManagerModule localInventoryManagerModule = (InventoryManagerModule)NavenClient.getInstance().getModuleManager().getModule(InventoryManagerModule.class);
         if (localInventoryManagerModule.isEnabled() && !localInventoryManagerModule.u.getValue()) {
            if (!localInventoryManagerModule.w.getValue() || System.currentTimeMillis() - localInventoryManagerModule.ah >= 200L) {
               PacketMonitor.a(new ServerboundContainerClosePacket(paramInt));
               localInventoryManagerModule.ae = false;
               localInventoryManagerModule.q = 0;
            }
         }
      }
   }

   @Subscribe
   public void onPostMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (paramMovementPacketEvent.getPhase() == EventPhase.POST && minecraft.player != null) {
         if (this.ae) {
            this.ae = false;
            this.q = 0;
         } else {
            this.q++;
         }
      }
   }

   @Subscribe
   public void onPreMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (Module.minecraft == null || Module.minecraft.player == null || !Module.minecraft.player.isUsingItem()) {
         if (paramMovementPacketEvent.getPhase() == EventPhase.PRE) {
            Screen localScreen = minecraft.screen;
            if (localScreen != this.af) {
               this.af = localScreen;
               this.ag = System.currentTimeMillis();
            }

            if (!(minecraft.screen instanceof ClickGuiScreen) && !this.v()) {
               Notification localNotification = new Notification(NotificationLevel.ERROR, "Duplicate slot config in Inventory Manager! Please check your config!", 8000L);
               NavenClient.getInstance().getNotificationManager().a(localNotification);
               this.toggle();
               return;
            }

            if (InventoryItemUtils.a()) {
               return;
            }

            this.ab = MovementDirectionUtils.a() ? 0 : ++this.ab;
            if (this.y()) {
               this.ad = false;
               return;
            }

            if (minecraft.screen instanceof AbstractContainerScreen localAbstractContainerScreen && localAbstractContainerScreen.getMenu().containerId != minecraft.player.inventoryMenu.containerId) {
               return;
            }

            if (!this.u.getValue()) {
               if (minecraft.player.isSprinting()) {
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

            if (this.t.getValue()) {
               for (int index = 0; index < ac.length; index++) {
                  ItemStack localItemStack = minecraft.player.getItemBySlot(ac[index]);
                  if (InventoryItemUtils.f(localItemStack)) {
                     EquipmentSlot localEquipmentSlot = InventoryItemUtils.e(localItemStack);
                     if (!localItemStack.isEmpty() && this.A() && InventoryItemUtils.a(localEquipmentSlot) > InventoryItemUtils.A(localItemStack)) {
                        this.a(4 + (4 - index), 1, ClickType.THROW);
                        this.ae = true;
                        timer.a();
                     }
                  }
               }

               for (int index2 = 0; index2 < 36; index2++) {
                  ItemStack localItemStack2 = minecraft.player.getInventory().getItem(index2);
                  if (!localItemStack2.isEmpty() && InventoryItemUtils.f(localItemStack2)) {
                     EquipmentSlot localEquipmentSlot2 = InventoryItemUtils.e(localItemStack2);
                     float localFloat = InventoryItemUtils.A(localItemStack2);
                     boolean localBoolean = InventoryItemUtils.a(localEquipmentSlot2) == localFloat;
                     boolean localBoolean2 = InventoryItemUtils.b(localEquipmentSlot2) < localFloat;
                     if (localBoolean && localBoolean2 && this.A()) {
                        if (index2 < 9) {
                           this.a(index2 + 36, 0, ClickType.QUICK_MOVE);
                        } else {
                           this.a(index2, 0, ClickType.QUICK_MOVE);
                        }

                        this.ae = true;
                        timer.a();
                     }
                  }
               }
            }

            if (this.ad && this.A()) {
               this.a(45, 0, ClickType.PICKUP);
               this.ae = true;
               this.ad = false;
               timer.a();
            }

            if (this.s.isMode("Golden Apple")) {
               ItemStack localItemStack3 = minecraft.player.getItemBySlot(EquipmentSlot.OFFHAND);
               int localInt = InventoryItemUtils.a(Items.GOLDEN_APPLE);
               if (localInt != -1 && this.A()) {
                  if (localItemStack3.getItem() == Items.GOLDEN_APPLE) {
                     ItemStack localItemStack4 = minecraft.player.getInventory().getItem(localInt);
                     if (localItemStack3.getCount() + localItemStack4.getCount() <= 64) {
                        if (localInt < 9) {
                           this.a(localInt + 36, 0, ClickType.PICKUP);
                        } else {
                           this.a(localInt, 0, ClickType.PICKUP);
                        }

                        this.ae = true;
                        this.ad = true;
                        timer.a();
                     }
                  } else {
                     this.d(localInt);
                  }
               }
            } else if (this.s.isMode("Projectile")) {
               ItemStack localItemStack5 = minecraft.player.getItemBySlot(EquipmentSlot.OFFHAND);
               ItemStack localItemStack6 = InventoryItemUtils.g();
               if (localItemStack6 != null) {
                  int localInt2 = InventoryItemUtils.r(localItemStack6);
                  boolean localBoolean3 = false;
                  if (localItemStack5.getItem() != Items.EGG && localItemStack5.getItem() != Items.SNOWBALL) {
                     localBoolean3 = true;
                  } else if (localItemStack5.getCount() < localItemStack6.getCount()) {
                     localBoolean3 = true;
                  }

                  if (localBoolean3 && localInt2 != -1 && this.A()) {
                     this.d(localInt2);
                  }
               }
            } else if (this.s.isMode("Fishing Rod")) {
               ItemStack localItemStack7 = minecraft.player.getItemBySlot(EquipmentSlot.OFFHAND);
               int localInt3 = InventoryItemUtils.a(Items.FISHING_ROD);
               if (localInt3 != -1 && this.A() && localItemStack7.getItem() != Items.FISHING_ROD) {
                  this.d(localInt3);
               }
            } else if (this.s.isMode("Block")) {
               ItemStack localItemStack8 = minecraft.player.getItemBySlot(EquipmentSlot.OFFHAND);
               ItemStack localItemStack9 = InventoryItemUtils.m();
               if (localItemStack9 != null) {
                  int localInt4 = InventoryItemUtils.r(localItemStack9);
                  boolean localBoolean4 = false;
                  if (ScaffoldModule.a(localItemStack8)) {
                     if (localItemStack8.getCount() < localItemStack9.getCount()) {
                        localBoolean4 = true;
                     }
                  } else {
                     localBoolean4 = true;
                  }

                  if (localBoolean4 && localInt4 != -1 && this.A()) {
                     this.d(localInt4);
                  }
               }
            }

            if (this.settingSwitchGoldenApple.getValue() && !this.s.isMode("Golden Apple")) {
               this.b((int)(this.settingGoldenAppleSlot.getValue() - 1.0F), Items.GOLDEN_APPLE);
            }

            if (this.z.getValue()) {
               int localInt5 = (int)(this.settingBlockSlot.getValue() - 1.0F);
               ItemStack localItemStack10 = minecraft.player.getInventory().getItem(localInt5);
               ItemStack localItemStack11 = InventoryItemUtils.m();
               if (localItemStack11 != null && (localItemStack11.getCount() > localItemStack10.getCount() || !ScaffoldModule.a(localItemStack10)) && !this.s.isMode("Block")) {
                  this.a(localInt5, localItemStack11);
               }

               if ((float)InventoryItemUtils.i() > this.settingMaxBlockSize.getValue()) {
                  ItemStack localItemStack12 = InventoryItemUtils.l();
                  this.b(localItemStack12);
               }
            }

            if (this.x.getValue()) {
               int localInt6 = (int)(this.y.getValue() - 1.0F);
               ItemStack localItemStack13 = minecraft.player.getInventory().getItem(localInt6);
               ItemStack localItemStack14 = InventoryItemUtils.f();
               ItemStack localItemStack15 = InventoryItemUtils.r();
               if (InventoryItemUtils.y(localItemStack15) > InventoryItemUtils.z(localItemStack14)) {
                  localItemStack14 = localItemStack15;
               }

               if (localItemStack14 != null) {
                  float localFloat2 = InventoryItemUtils.a(localItemStack13) ? InventoryItemUtils.z(localItemStack13) : InventoryItemUtils.y(localItemStack13);
                  float localFloat3 = InventoryItemUtils.a(localItemStack14) ? InventoryItemUtils.z(localItemStack14) : InventoryItemUtils.y(localItemStack14);
                  if (localFloat3 > localFloat2) {
                     this.a(localInt6, localItemStack14);
                  }
               }
            }

            if (this.settingSwitchPickaxe.getValue()) {
               int localInt7 = (int)(this.settingPickaxeSlot.getValue() - 1.0F);
               ItemStack localItemStack16 = InventoryItemUtils.o();
               ItemStack localItemStack17 = minecraft.player.getInventory().getItem(localInt7);
               if (localItemStack16 != null && InventoryItemUtils.b(localItemStack16) && (InventoryItemUtils.x(localItemStack16) > InventoryItemUtils.x(localItemStack17) || !InventoryItemUtils.b(localItemStack17))) {
                  this.a(localInt7, localItemStack16);
               }
            }

            if (this.settingSwitchAxe.getValue()) {
               int localInt8 = (int)(this.settingAxeSlot.getValue() - 1.0F);
               ItemStack localItemStack18 = InventoryItemUtils.q();
               ItemStack localItemStack19 = minecraft.player.getInventory().getItem(localInt8);
               if (localItemStack18 != null && InventoryItemUtils.c(localItemStack18) && (InventoryItemUtils.x(localItemStack18) > InventoryItemUtils.x(localItemStack19) || !InventoryItemUtils.c(localItemStack19))) {
                  this.a(localInt8, localItemStack18);
               }
            }

            if (this.settingSwitchRod.getValue() && !this.s.isMode("Fishing Rod")) {
               int localInt9 = (int)(this.settingRodSlot.getValue() - 1.0F);
               ItemStack localItemStack20 = InventoryItemUtils.h();
               ItemStack localItemStack21 = minecraft.player.getInventory().getItem(localInt9);
               if (!(localItemStack21.getItem() instanceof FishingRodItem)) {
                  this.a(localInt9, localItemStack20);
               }
            }

            if (this.settingSwitchBowOrCrossbow.getValue()) {
               int localInt10 = (int)(this.settingBowSlot.getValue() - 1.0F);
               ItemStack localItemStack22 = minecraft.player.getInventory().getItem(localInt10);
               float localFloat4;
               float localFloat5;
               ItemStack localItemStack23;
               if (this.settingBowPriority.isMode("Crossbow")) {
                  localItemStack23 = InventoryItemUtils.v();
                  localFloat5 = InventoryItemUtils.B(localItemStack23);
                  localFloat4 = InventoryItemUtils.B(localItemStack22);
               } else if (this.settingBowPriority.isMode("Power Bow")) {
                  localItemStack23 = InventoryItemUtils.z();
                  localFloat5 = InventoryItemUtils.w(localItemStack23);
                  localFloat4 = InventoryItemUtils.w(localItemStack22);
               } else {
                  localItemStack23 = InventoryItemUtils.x();
                  localFloat5 = InventoryItemUtils.v(localItemStack23);
                  localFloat4 = InventoryItemUtils.v(localItemStack22);
               }

               if (localItemStack23 == null) {
                  localItemStack23 = InventoryItemUtils.v();
                  localFloat5 = InventoryItemUtils.B(localItemStack23);
                  localFloat4 = InventoryItemUtils.B(localItemStack22);
               }

               if (localItemStack23 == null) {
                  localItemStack23 = InventoryItemUtils.z();
                  localFloat5 = InventoryItemUtils.w(localItemStack23);
                  localFloat4 = InventoryItemUtils.w(localItemStack22);
               }

               if (localItemStack23 == null) {
                  localItemStack23 = InventoryItemUtils.x();
                  localFloat5 = InventoryItemUtils.v(localItemStack23);
                  localFloat4 = InventoryItemUtils.v(localItemStack22);
               }

               if (localItemStack23 != null && localFloat5 > localFloat4) {
                  this.a(localInt10, localItemStack23);
               }

               if ((float)InventoryItemUtils.c(Items.ARROW) > this.settingMaxArrowSize.getValue()) {
                  ItemStack localItemStack24 = InventoryItemUtils.k();
                  this.b(localItemStack24);
               }
            }

            if (this.settingSwitchEnderPearl.getValue()) {
               this.b((int)(this.settingEnderPearlSlot.getValue() - 1.0F), Items.ENDER_PEARL);
            }

            if (this.settingSwitchWaterBucket.getValue()) {
               this.b((int)(this.settingWaterBucketSlot.getValue() - 1.0F), Items.WATER_BUCKET);
            }

            if (this.settingSwitchFireball.getValue()) {
               this.b((int)(this.settingFireballSlot.getValue() - 1.0F), Items.FIRE_CHARGE);
            }

            if (this.settingKeepEggsSnowballs.getValue()) {
               if ((float)(InventoryItemUtils.c(Items.EGG) + InventoryItemUtils.c(Items.SNOWBALL)) > this.settingMaxEggsSnowballsSize.getValue()) {
                  ItemStack localItemStack25 = InventoryItemUtils.j();
                  this.b(localItemStack25);
               }

               if (this.settingSwitchEggsSnowballs.getValue() && !this.s.isMode("Projectile")) {
                  int localInt11 = (int)(this.settingEggsSnowballsSlot.getValue() - 1.0F);
                  if (InventoryItemUtils.c(Items.EGG) > 0) {
                     this.b(localInt11, Items.EGG);
                  } else if (InventoryItemUtils.c(Items.SNOWBALL) > 0) {
                     this.b(localInt11, Items.SNOWBALL);
                  }
               }
            }

            if (this.settingThrowItems.getValue()) {
               List localList = IntStream.range(0, 36).boxed().collect(Collectors.toList());
               Collections.shuffle(localList);

               for (Integer localInteger : (Iterable<Integer>)localList) {
                  ItemStack localItemStack26 = minecraft.player.getInventory().getItem(localInteger);
                  if (!localItemStack26.isEmpty() && !this.a(localItemStack26)) {
                     this.b(localItemStack26);
                  }
               }
            }
         }
      }
   }

   private void d(int paramInt) {
      if (paramInt < 9) {
         this.a(paramInt + 36, 40, ClickType.SWAP);
      } else {
         this.a(paramInt, 40, ClickType.SWAP);
      }

      this.ae = true;
      timer.a();
   }

   private void b(ItemStack paramItemStack) {
      int localInt;
      if (InventoryItemUtils.s(paramItemStack) && this.A() && (localInt = InventoryItemUtils.r(paramItemStack)) != -1) {
         if (localInt < 9) {
            this.a(localInt + 36, 1, ClickType.THROW);
         } else {
            this.a(localInt, 1, ClickType.THROW);
         }

         this.ae = true;
         timer.a();
      }
   }

   private void a(int paramInt, ItemStack paramItemStack) {
      ItemStack localItemStack = minecraft.player.getInventory().getItem(paramInt);
      int localInt;
      if (InventoryItemUtils.s(localItemStack) && paramItemStack != localItemStack && this.A() && (localInt = InventoryItemUtils.r(paramItemStack)) != -1) {
         if (localInt < 9) {
            this.a(localInt + 36, paramInt, ClickType.SWAP);
         } else {
            this.a(localInt, paramInt, ClickType.SWAP);
         }

         this.ae = true;
         timer.a();
      }
   }

   private void b(int paramInt, Item paramItem) {
      ItemStack localItemStack = minecraft.player.getInventory().getItem(paramInt);
      int localInt;
      if (InventoryItemUtils.s(localItemStack) && this.A() && (localInt = InventoryItemUtils.a(paramItem)) != -1) {
         ItemStack localItemStack2 = minecraft.player.getInventory().getItem(localInt);
         if (localItemStack.getItem() != paramItem || localItemStack.getItem() == paramItem && localItemStack.getCount() < localItemStack2.getCount()) {
            if (localInt < 9) {
               this.a(localInt + 36, paramInt, ClickType.SWAP);
            } else {
               this.a(localInt, paramInt, ClickType.SWAP);
            }

            this.ae = true;
            timer.a();
         }
      }
   }

   private Boolean C() {
      return this.settingSwitchRod.getValue() && !this.s.isMode("Fishing Rod");
   }

   private Boolean D() {
      return !this.s.isMode("Fishing Rod");
   }

   private Boolean E() {
      return this.settingKeepEggsSnowballs.getValue();
   }

   private Boolean F() {
      return this.settingSwitchEggsSnowballs.getValue() && this.settingKeepEggsSnowballs.getValue() && !this.s.isMode("Projectile");
   }

   private Boolean G() {
      return this.settingKeepEggsSnowballs.getValue() && !this.s.isMode("Projectile");
   }

   private Boolean H() {
      return this.settingThrowItems.getValue();
   }

   private Boolean I() {
      return this.settingThrowItems.getValue();
   }

   private Boolean J() {
      return this.settingSwitchGoldenApple.getValue() && !this.s.isMode("Golden Apple");
   }

   private Boolean K() {
      return !this.s.isMode("Golden Apple");
   }

   private Boolean L() {
      return this.settingSwitchFireball.getValue();
   }

   private Boolean M() {
      return this.settingSwitchEnderPearl.getValue();
   }

   private Boolean N() {
      return this.settingSwitchWaterBucket.getValue();
   }

   private Boolean O() {
      return this.settingSwitchBowOrCrossbow.getValue();
   }

   private Boolean P() {
      return this.settingSwitchBowOrCrossbow.getValue();
   }

   private Boolean Q() {
      return this.settingSwitchBowOrCrossbow.getValue();
   }

   private Boolean R() {
      return this.settingSwitchAxe.getValue();
   }

   private Boolean S() {
      return this.settingSwitchPickaxe.getValue();
   }

   private Boolean T() {
      return this.z.getValue();
   }

   private Boolean U() {
      return this.z.getValue() && !this.s.isMode("Block");
   }

   private Boolean V() {
      return !this.s.isMode("Block");
   }

   private Boolean W() {
      return this.x.getValue();
   }
}

