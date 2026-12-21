package a;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ExperienceBottleItem;
import net.minecraft.world.item.FireworkRocketItem;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PlayerHeadItem;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemAttributeModifiers.Entry;
import net.minecraft.world.item.enchantment.ConditionalEffect;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.effects.EnchantmentValueEffect;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.NetherWartBlock;
import net.minecraft.world.level.block.SkullBlock;
import net.minecraft.world.level.block.StemBlock;

public class InventoryItemUtils {
   private static final Minecraft client = Minecraft.getInstance();

   public static boolean a(ItemStack paramItemStack) {
      return paramItemStack != null && !paramItemStack.isEmpty() && paramItemStack.is(ItemTags.SWORDS);
   }

   public static boolean b(ItemStack paramItemStack) {
      return paramItemStack != null && !paramItemStack.isEmpty() && paramItemStack.is(ItemTags.PICKAXES);
   }

   public static boolean c(ItemStack paramItemStack) {
      return paramItemStack != null && !paramItemStack.isEmpty() && paramItemStack.is(ItemTags.AXES);
   }

   public static boolean d(ItemStack paramItemStack) {
      return paramItemStack != null && !paramItemStack.isEmpty() && paramItemStack.is(ItemTags.SHOVELS);
   }

   public static EquipmentSlot e(ItemStack paramItemStack) {
      if (paramItemStack != null && !paramItemStack.isEmpty()) {
         Equippable localEquippable = (Equippable)paramItemStack.get(DataComponents.EQUIPPABLE);
         return localEquippable == null ? null : localEquippable.slot();
      } else {
         return null;
      }
   }

   public static boolean f(ItemStack paramItemStack) {
      EquipmentSlot localEquipmentSlot = e(paramItemStack);
      return localEquipmentSlot != null && localEquipmentSlot.isArmor() && g(paramItemStack) > 0.0;
   }

   public static double g(ItemStack paramItemStack) {
      EquipmentSlot localEquipmentSlot = e(paramItemStack);
      return localEquipmentSlot != null && localEquipmentSlot.isArmor() ? a(paramItemStack, Attributes.ARMOR, localEquipmentSlot) : 0.0;
   }

   public static double a(ItemStack paramItemStack, Holder<Attribute> paramHolder, EquipmentSlot paramEquipmentSlot) {
      if (paramItemStack != null && !paramItemStack.isEmpty() && paramEquipmentSlot != null) {
         ItemAttributeModifiers localItemAttributeModifiers = (ItemAttributeModifiers)paramItemStack.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
         double localDouble = 0.0;

         for (Entry localEntry : localItemAttributeModifiers.modifiers()) {
            if (localEntry.slot().test(paramEquipmentSlot) && localEntry.attribute().is(paramHolder) && localEntry.modifier().operation() == Operation.ADD_VALUE) {
               localDouble += localEntry.modifier().amount();
            }
         }

         return localDouble;
      } else {
         return 0.0;
      }
   }

   public static boolean h(ItemStack paramItemStack) {
      if (paramItemStack != null && !paramItemStack.isEmpty()) {
         if (!(paramItemStack.getItem() instanceof BlockItem localBlockItem)) {
            return false;
         } else {
            Block localBlock = localBlockItem.getBlock();
            return localBlock instanceof CropBlock || localBlock instanceof StemBlock || localBlock instanceof NetherWartBlock;
         }
      } else {
         return false;
      }
   }

   public static Holder<Enchantment> a(ResourceKey<Enchantment> paramResourceKey) {
      return client.level == null ? null : (Holder)client.level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).get(paramResourceKey).orElse(null);
   }

   public static int a(ResourceKey<Enchantment> paramResourceKey, ItemStack paramItemStack) {
      if (paramItemStack != null && !paramItemStack.isEmpty()) {
         Holder localHolder = a(paramResourceKey);
         return localHolder == null ? 0 : EnchantmentHelper.getItemEnchantmentLevel(localHolder, paramItemStack);
      } else {
         return 0;
      }
   }

   public static float a(int paramInt) {
      if (paramInt <= 0) {
         return 0.0F;
      } else {
         Holder localHolder = a(Enchantments.SHARPNESS);
         if (localHolder == null) {
            return 0.5F * (float)paramInt + 0.5F;
         } else {
            float localFloat = 0.0F;

            for (ConditionalEffect localConditionalEffect : ((Enchantment)localHolder.value()).getEffects(EnchantmentEffectComponents.DAMAGE)) {
               localFloat = ((EnchantmentValueEffect)localConditionalEffect.effect()).process(paramInt, RandomSource.create(0L), localFloat);
            }

            return localFloat;
         }
      }
   }

   public static boolean a() {
      return d().stream().anyMatch(InventoryItemUtils::ai);
   }

   public static boolean i(ItemStack paramItemStack) {
      if (paramItemStack.isEmpty()) {
         return false;
      } else {
         if (paramItemStack.getItem() instanceof BlockItem) {
            BlockItem localBlockItem = (BlockItem)paramItemStack.getItem();
            if (localBlockItem.getBlock() instanceof SkullBlock) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean j(ItemStack paramItemStack) {
      if (paramItemStack.isEmpty()) {
         return false;
      } else if (!c(paramItemStack)) {
         return false;
      } else {
         int localInt = a(Enchantments.SHARPNESS, paramItemStack);
         return localInt >= 8 && localInt < 50;
      }
   }

   public static boolean k(ItemStack paramItemStack) {
      if (paramItemStack.isEmpty()) {
         return false;
      } else {
         return paramItemStack.getItem() != Items.GOLDEN_AXE ? false : a(Enchantments.SHARPNESS, paramItemStack) > 100;
      }
   }

   public static boolean l(ItemStack paramItemStack) {
      return paramItemStack.isEmpty() ? false : paramItemStack.getItem() == Items.ENCHANTED_GOLDEN_APPLE;
   }

   public static boolean m(ItemStack paramItemStack) {
      return paramItemStack.isEmpty() ? false : paramItemStack.getItem() == Items.END_CRYSTAL;
   }

   public static boolean n(ItemStack paramItemStack) {
      if (paramItemStack.isEmpty()) {
         return false;
      } else {
         return paramItemStack.getItem() != Items.SLIME_BALL ? false : a(Enchantments.KNOCKBACK, paramItemStack) > 1;
      }
   }

   public static boolean o(ItemStack paramItemStack) {
      if (paramItemStack.isEmpty()) {
         return false;
      } else {
         return paramItemStack.getItem() != Items.STICK ? false : a(Enchantments.KNOCKBACK, paramItemStack) > 1;
      }
   }

   public static int b() {
      for (int index = 9; index < 36; index++) {
         if (client.player.getInventory().getItem(index).isEmpty()) {
            return index;
         }
      }

      return -1;
   }

   public static int c() {
      for (int index = 0; index < 9; index++) {
         if (client.player.getInventory().getItem(index).isEmpty()) {
            return index;
         }
      }

      return -1;
   }

   public static int p(ItemStack paramItemStack) {
      return a(Enchantments.PUNCH, paramItemStack);
   }

   public static int q(ItemStack paramItemStack) {
      return a(Enchantments.POWER, paramItemStack);
   }

   public static List<ItemStack> d() {
      ArrayList localArrayList = new ArrayList(40);
      if (client.player == null) {
         return localArrayList;
      } else {
         Inventory localInventory = client.player.getInventory();

         for (int index = 0; index < 36; index++) {
            localArrayList.add(localInventory.getItem(index));
         }

         localArrayList.add(client.player.getItemBySlot(EquipmentSlot.FEET));
         localArrayList.add(client.player.getItemBySlot(EquipmentSlot.LEGS));
         localArrayList.add(client.player.getItemBySlot(EquipmentSlot.CHEST));
         localArrayList.add(client.player.getItemBySlot(EquipmentSlot.HEAD));
         return localArrayList;
      }
   }

   public static float a(EquipmentSlot paramEquipmentSlot) {
      return d().stream().filter(InventoryItemUtils::a).map(InventoryItemUtils::A).max(Float::compareTo).orElse(0.0F);
   }

   public static float b(EquipmentSlot paramEquipmentSlot) {
      return paramEquipmentSlot != null && paramEquipmentSlot.isArmor() && client.player != null ? A(client.player.getItemBySlot(paramEquipmentSlot)) : 0.0F;
   }

   public static float e() {
      return d().stream().filter(InventoryItemUtils::ah).map(InventoryItemUtils::z).max(Float::compareTo).orElse(0.0F);
   }

   public static ItemStack f() {
      return d().stream().filter(InventoryItemUtils::ag).max(Comparator.comparingInt(InventoryItemUtils::af)).orElse(null);
   }

   public static int r(ItemStack paramItemStack) {
      if (paramItemStack == null) {
         return -1;
      } else {
         for (int index = 0; index < 36; index++) {
            if (client.player.getInventory().getItem(index) == paramItemStack) {
               return index;
            }
         }

         return -1;
      }
   }

   public static boolean s(ItemStack paramItemStack) {
      if (!paramItemStack.isEmpty()) {
         if (paramItemStack.getItem() instanceof PlayerHeadItem) {
            return false;
         }

         String localString = paramItemStack.getDisplayName().getString();
         if (localString.contains("Click")) {
            return false;
         }

         if (localString.contains("Right")) {
            return false;
         }

         if (localString.contains("点击")) {
            return false;
         }

         if (localString.contains("Teleport")) {
            return false;
         }

         if (localString.contains("使用")) {
            return false;
         }

         if (localString.contains("传送")) {
            return false;
         }

         if (localString.contains("再来")) {
            return false;
         }
      }

      return true;
   }

   public static int a(Item paramItem) {
      for (int index = 0; index < 36; index++) {
         ItemStack localItemStack = client.player.getInventory().getItem(index);
         if (localItemStack.getItem() == paramItem) {
            return index;
         }
      }

      return -1;
   }

   public static ItemStack g() {
      return d().stream().filter(InventoryItemUtils::ae).max(Comparator.comparingInt(ItemStack::getCount)).orElse(null);
   }

   public static ItemStack h() {
      return d().stream().filter(InventoryItemUtils::ad).findAny().orElse(null);
   }

   public static int i() {
      return d().stream().filter(InventoryItemUtils::ac).mapToInt(ItemStack::getCount).sum();
   }

   public static ItemStack j() {
      return d().stream().filter(InventoryItemUtils::ab).min(Comparator.comparingInt(ItemStack::getCount)).orElse(null);
   }

   public static ItemStack k() {
      return d().stream().filter(InventoryItemUtils::aa).min(Comparator.comparingInt(ItemStack::getCount)).orElse(null);
   }

   public static ItemStack l() {
      return d().stream().filter(InventoryItemUtils::Z).min(Comparator.comparingInt(ItemStack::getCount)).orElse(null);
   }

   public static ItemStack m() {
      return d().stream().filter(InventoryItemUtils::Y).max(Comparator.comparingInt(ItemStack::getCount)).orElse(null);
   }

   public static float n() {
      return d().stream().filter(InventoryItemUtils::X).map(InventoryItemUtils::x).max(Float::compareTo).orElse(0.0F);
   }

   public static ItemStack o() {
      return d().stream().filter(InventoryItemUtils::W).max(Comparator.comparingInt(InventoryItemUtils::V)).orElse(null);
   }

   public static float p() {
      return d().stream().filter(InventoryItemUtils::U).map(InventoryItemUtils::x).max(Float::compareTo).orElse(0.0F);
   }

   public static ItemStack q() {
      return d().stream().filter(InventoryItemUtils::T).max(Comparator.comparingInt(InventoryItemUtils::S)).orElse(null);
   }

   public static ItemStack r() {
      return d().stream().filter(InventoryItemUtils::R).max(Comparator.comparingInt(InventoryItemUtils::Q)).orElse(null);
   }

   public static float s() {
      return d().stream().filter(InventoryItemUtils::P).map(InventoryItemUtils::x).max(Float::compareTo).orElse(0.0F);
   }

   public static ItemStack t() {
      return d().stream().filter(InventoryItemUtils::O).max(Comparator.comparingInt(InventoryItemUtils::N)).orElse(null);
   }

   public static float u() {
      return d().stream().filter(InventoryItemUtils::M).map(InventoryItemUtils::B).max(Float::compareTo).orElse(0.0F);
   }

   public static ItemStack v() {
      return d().stream().filter(InventoryItemUtils::L).max(Comparator.comparingInt(InventoryItemUtils::K)).orElse(null);
   }

   public static float w() {
      return d().stream().filter(InventoryItemUtils::J).map(InventoryItemUtils::v).max(Float::compareTo).orElse(0.0F);
   }

   public static ItemStack x() {
      return d().stream().filter(InventoryItemUtils::I).max(Comparator.comparingInt(InventoryItemUtils::H)).orElse(null);
   }

   public static float y() {
      return d().stream().filter(InventoryItemUtils::G).map(InventoryItemUtils::w).max(Float::compareTo).orElse(0.0F);
   }

   public static ItemStack z() {
      return d().stream().filter(InventoryItemUtils::F).max(Comparator.comparingInt(InventoryItemUtils::E)).orElse(null);
   }

   public static boolean t(ItemStack paramItemStack) {
      return v(paramItemStack) > 10.0F && s(paramItemStack);
   }

   public static boolean u(ItemStack paramItemStack) {
      return w(paramItemStack) > 10.0F && s(paramItemStack);
   }

   public static boolean b(Item paramItem) {
      return d().stream().anyMatch(InventoryItemUtils::b);
   }

   public static int c(Item paramItem) {
      return d().stream().filter(InventoryItemUtils::a).mapToInt(ItemStack::getCount).sum();
   }

   public static float v(ItemStack paramItemStack) {
      if (paramItemStack == null) {
         return 0.0F;
      } else if (paramItemStack.isEmpty()) {
         return 0.0F;
      } else if (paramItemStack.getItem() instanceof BowItem) {
         float localFloat = 10.0F;
         localFloat += (float)a(Enchantments.PUNCH, paramItemStack);
         localFloat += (float)a(Enchantments.INFINITY, paramItemStack);
         localFloat += (float)a(Enchantments.FLAME, paramItemStack);
         localFloat += (float)a(Enchantments.POWER, paramItemStack) / 10.0F;
         return localFloat + (float)paramItemStack.getDamageValue() / (float)paramItemStack.getMaxDamage();
      } else {
         return 0.0F;
      }
   }

   public static float w(ItemStack paramItemStack) {
      if (paramItemStack == null) {
         return 0.0F;
      } else if (paramItemStack.isEmpty()) {
         return 0.0F;
      } else if (paramItemStack.getItem() instanceof BowItem) {
         float localFloat = 10.0F;
         localFloat += (float)a(Enchantments.PUNCH, paramItemStack) / 10.0F;
         localFloat += (float)a(Enchantments.INFINITY, paramItemStack);
         localFloat += (float)a(Enchantments.FLAME, paramItemStack);
         localFloat += (float)a(Enchantments.POWER, paramItemStack);
         return localFloat + (float)paramItemStack.getDamageValue() / (float)paramItemStack.getMaxDamage();
      } else {
         return 0.0F;
      }
   }

   public static float x(ItemStack paramItemStack) {
      float localFloat = 0.0F;
      if (paramItemStack == null) {
         return 0.0F;
      } else if (paramItemStack.isEmpty()) {
         return 0.0F;
      } else if (C(paramItemStack)) {
         return 0.0F;
      } else if (j(paramItemStack)) {
         return 0.0F;
      } else {
         if (b(paramItemStack)) {
            localFloat += paramItemStack.getDestroySpeed(Blocks.STONE.defaultBlockState());
         } else if (c(paramItemStack)) {
            localFloat += paramItemStack.getDestroySpeed(Blocks.OAK_LOG.defaultBlockState());
         } else {
            if (!d(paramItemStack)) {
               return 0.0F;
            }

            localFloat += paramItemStack.getDestroySpeed(Blocks.DIRT.defaultBlockState());
         }

         int localInt = a(Enchantments.EFFICIENCY, paramItemStack);
         if (localInt > 0) {
            localFloat += (float)localInt * 0.0075F;
         }

         return localFloat;
      }
   }

   public static float y(ItemStack paramItemStack) {
      float localFloat = 0.0F;
      if (paramItemStack == null) {
         return 0.0F;
      } else if (paramItemStack.isEmpty()) {
         return 0.0F;
      } else {
         if (c(paramItemStack) && j(paramItemStack)) {
            Item localItem = paramItemStack.getItem();
            if (localItem == Items.WOODEN_AXE) {
               localFloat += 4.0F;
            } else if (localItem == Items.STONE_AXE) {
               localFloat += 5.0F;
            } else if (localItem == Items.IRON_AXE) {
               localFloat += 6.0F;
            } else if (localItem == Items.GOLDEN_AXE) {
               localFloat += 4.0F;
            } else if (localItem == Items.DIAMOND_AXE) {
               localFloat += 7.0F;
            }
         }

         int localInt = a(Enchantments.SHARPNESS, paramItemStack);
         if (localInt > 0) {
            localFloat += a(localInt);
         }

         return localFloat;
      }
   }

   public static float z(ItemStack paramItemStack) {
      float localFloat = 0.0F;
      if (paramItemStack == null) {
         return 0.0F;
      } else if (paramItemStack.isEmpty()) {
         return 0.0F;
      } else {
         if (a(paramItemStack)) {
            localFloat += (float)a(paramItemStack, Attributes.ATTACK_DAMAGE, EquipmentSlot.MAINHAND) + 1.0F;
         }

         int localInt = a(Enchantments.SHARPNESS, paramItemStack);
         if (localInt > 0) {
            localFloat += a(localInt);
         }

         return localFloat;
      }
   }

   public static float A(ItemStack paramItemStack) {
      int localInt = 0;
      if (paramItemStack == null) {
         return 0.0F;
      } else if (paramItemStack.isEmpty()) {
         return 0.0F;
      } else {
         if (f(paramItemStack)) {
            localInt += (int)(g(paramItemStack) * 100.0);
            localInt += (int)(a(paramItemStack, Attributes.ARMOR_TOUGHNESS, e(paramItemStack)) * 10.0);
         }

         localInt += a(Enchantments.PROTECTION, paramItemStack);
         return (float)localInt;
      }
   }

   public static float B(ItemStack paramItemStack) {
      int localInt = 0;
      if (paramItemStack == null) {
         return 0.0F;
      } else if (paramItemStack.isEmpty()) {
         return 0.0F;
      } else {
         if (paramItemStack.getItem() instanceof CrossbowItem) {
            localInt += a(Enchantments.QUICK_CHARGE, paramItemStack);
            localInt += a(Enchantments.MULTISHOT, paramItemStack);
            localInt += a(Enchantments.PIERCING, paramItemStack);
         }

         return (float)localInt;
      }
   }

   public static boolean C(ItemStack paramItemStack) {
      if (paramItemStack.isEmpty()) {
         return false;
      } else if (c(paramItemStack) && paramItemStack.getItem() == Items.GOLDEN_AXE && a(Enchantments.SHARPNESS, paramItemStack) > 100) {
         return true;
      } else if (paramItemStack.getItem() == Items.SLIME_BALL && a(Enchantments.KNOCKBACK, paramItemStack) > 1) {
         return true;
      } else {
         return paramItemStack.getItem() == Items.TOTEM_OF_UNDYING ? true : paramItemStack.getItem() == Items.END_CRYSTAL;
      }
   }

   public static boolean D(ItemStack paramItemStack) {
      if (paramItemStack.isEmpty()) {
         return true;
      } else {
         Item localItem = paramItemStack.getItem();
         if (localItem instanceof BlockItem localBlockItem) {
            if (localBlockItem.getBlock() == Blocks.ENCHANTING_TABLE) {
               return false;
            }

            if (localBlockItem.getBlock() == Blocks.COBWEB) {
               return false;
            }
         } else {
            if (localItem == Items.BOOK) {
               return false;
            }

            if (localItem instanceof ExperienceBottleItem) {
               return false;
            }

            if (localItem instanceof FireworkRocketItem) {
               return false;
            }

            if (localItem == Items.WHEAT_SEEDS || localItem == Items.BEETROOT_SEEDS || localItem == Items.MELON_SEEDS || localItem == Items.PUMPKIN_SEEDS) {
               return false;
            }

            if (localItem == Items.FLINT_AND_STEEL) {
               return false;
            }
         }

         return true;
      }
   }

   private static boolean a(Item paramItem, ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && paramItemStack.getItem() == paramItem;
   }

   private static boolean b(Item paramItem, ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && paramItemStack.getItem() == paramItem;
   }

   private static int E(ItemStack paramItemStack) {
      return (int)(w(paramItemStack) * 100.0F);
   }

   private static boolean F(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && paramItemStack.getItem() instanceof BowItem && s(paramItemStack);
   }

   private static boolean G(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && paramItemStack.getItem() instanceof BowItem && s(paramItemStack);
   }

   private static int H(ItemStack paramItemStack) {
      return (int)(v(paramItemStack) * 100.0F);
   }

   private static boolean I(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && paramItemStack.getItem() instanceof BowItem && s(paramItemStack);
   }

   private static boolean J(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && paramItemStack.getItem() instanceof BowItem && s(paramItemStack);
   }

   private static int K(ItemStack paramItemStack) {
      return (int)(B(paramItemStack) * 100.0F);
   }

   private static boolean L(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && paramItemStack.getItem() instanceof CrossbowItem && s(paramItemStack);
   }

   private static boolean M(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && paramItemStack.getItem() instanceof CrossbowItem && s(paramItemStack);
   }

   private static int N(ItemStack paramItemStack) {
      return (int)(x(paramItemStack) * 100.0F);
   }

   private static boolean O(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && d(paramItemStack) && s(paramItemStack);
   }

   private static boolean P(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && d(paramItemStack) && s(paramItemStack);
   }

   private static int Q(ItemStack paramItemStack) {
      return (int)(y(paramItemStack) * 100.0F);
   }

   private static boolean R(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && c(paramItemStack) && j(paramItemStack) && s(paramItemStack) && !k(paramItemStack);
   }

   private static int S(ItemStack paramItemStack) {
      return (int)(x(paramItemStack) * 100.0F);
   }

   private static boolean T(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && c(paramItemStack) && !j(paramItemStack) && s(paramItemStack);
   }

   private static boolean U(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && c(paramItemStack) && !j(paramItemStack) && s(paramItemStack);
   }

   private static int V(ItemStack paramItemStack) {
      return (int)(x(paramItemStack) * 100.0F);
   }

   private static boolean W(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && b(paramItemStack) && s(paramItemStack);
   }

   private static boolean X(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && b(paramItemStack) && s(paramItemStack);
   }

   private static boolean Y(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && paramItemStack.getItem() instanceof BlockItem && ScaffoldModule.a(paramItemStack) && s(paramItemStack);
   }

   private static boolean Z(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && paramItemStack.getItem() instanceof BlockItem && ScaffoldModule.a(paramItemStack) && s(paramItemStack);
   }

   private static boolean aa(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && paramItemStack.getItem() instanceof ArrowItem && s(paramItemStack);
   }

   private static boolean ab(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && (paramItemStack.getItem() == Items.EGG || paramItemStack.getItem() == Items.SNOWBALL);
   }

   private static boolean ac(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && paramItemStack.getItem() instanceof BlockItem && ScaffoldModule.a(paramItemStack) && s(paramItemStack);
   }

   private static boolean ad(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && paramItemStack.getItem() instanceof FishingRodItem && s(paramItemStack);
   }

   private static boolean ae(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && (paramItemStack.getItem() == Items.EGG || paramItemStack.getItem() == Items.SNOWBALL) && s(paramItemStack);
   }

   private static int af(ItemStack paramItemStack) {
      return (int)(z(paramItemStack) * 100.0F);
   }

   private static boolean ag(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && a(paramItemStack);
   }

   private static boolean ah(ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && a(paramItemStack);
   }

   private static boolean a(EquipmentSlot paramEquipmentSlot, ItemStack paramItemStack) {
      return !paramItemStack.isEmpty() && f(paramItemStack) && e(paramItemStack) == paramEquipmentSlot;
   }

   private static boolean ai(ItemStack paramItemStack) {
      if (paramItemStack.isEmpty()) {
         return false;
      } else {
         String localString = paramItemStack.getDisplayName().getString();
         return localString.contains("长按点击") || localString.contains("点击使用") || localString.contains("离开游戏") || localString.contains("选择一个队伍") || localString.contains("再来一局");
      }
   }
}
