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

public class b4 {
   private static final Minecraft a = Minecraft.getInstance();

   public static boolean a(ItemStack var0) {
      return var0 != null && !var0.isEmpty() && var0.is(ItemTags.SWORDS);
   }

   public static boolean b(ItemStack var0) {
      return var0 != null && !var0.isEmpty() && var0.is(ItemTags.PICKAXES);
   }

   public static boolean c(ItemStack var0) {
      return var0 != null && !var0.isEmpty() && var0.is(ItemTags.AXES);
   }

   public static boolean d(ItemStack var0) {
      return var0 != null && !var0.isEmpty() && var0.is(ItemTags.SHOVELS);
   }

   public static EquipmentSlot e(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         Equippable var1 = (Equippable)var0.get(DataComponents.EQUIPPABLE);
         return var1 == null ? null : var1.slot();
      } else {
         return null;
      }
   }

   public static boolean f(ItemStack var0) {
      EquipmentSlot var1 = e(var0);
      return var1 != null && var1.isArmor() && g(var0) > 0.0;
   }

   public static double g(ItemStack var0) {
      EquipmentSlot var1 = e(var0);
      return var1 != null && var1.isArmor() ? a(var0, Attributes.ARMOR, var1) : 0.0;
   }

   public static double a(ItemStack var0, Holder<Attribute> var1, EquipmentSlot var2) {
      if (var0 != null && !var0.isEmpty() && var2 != null) {
         ItemAttributeModifiers var3 = (ItemAttributeModifiers)var0.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
         double var4 = 0.0;

         for (Entry var7 : var3.modifiers()) {
            if (var7.slot().test(var2) && var7.attribute().is(var1) && var7.modifier().operation() == Operation.ADD_VALUE) {
               var4 += var7.modifier().amount();
            }
         }

         return var4;
      } else {
         return 0.0;
      }
   }

   public static boolean h(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         if (!(var0.getItem() instanceof BlockItem var1)) {
            return false;
         } else {
            Block var3 = var1.getBlock();
            return var3 instanceof CropBlock || var3 instanceof StemBlock || var3 instanceof NetherWartBlock;
         }
      } else {
         return false;
      }
   }

   public static Holder<Enchantment> a(ResourceKey<Enchantment> var0) {
      return a.level == null ? null : (Holder)a.level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).get(var0).orElse(null);
   }

   public static int a(ResourceKey<Enchantment> var0, ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         Holder var2 = a(var0);
         return var2 == null ? 0 : EnchantmentHelper.getItemEnchantmentLevel(var2, var1);
      } else {
         return 0;
      }
   }

   public static float a(int var0) {
      if (var0 <= 0) {
         return 0.0F;
      } else {
         Holder var1 = a(Enchantments.SHARPNESS);
         if (var1 == null) {
            return 0.5F * (float)var0 + 0.5F;
         } else {
            float var2 = 0.0F;

            for (ConditionalEffect var4 : ((Enchantment)var1.value()).getEffects(EnchantmentEffectComponents.DAMAGE)) {
               var2 = ((EnchantmentValueEffect)var4.effect()).process(var0, RandomSource.create(0L), var2);
            }

            return var2;
         }
      }
   }

   public static boolean a() {
      return d().stream().anyMatch(b4::ai);
   }

   public static boolean i(ItemStack var0) {
      if (var0.isEmpty()) {
         return false;
      } else {
         if (var0.getItem() instanceof BlockItem) {
            BlockItem var1 = (BlockItem)var0.getItem();
            if (var1.getBlock() instanceof SkullBlock) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean j(ItemStack var0) {
      if (var0.isEmpty()) {
         return false;
      } else if (!c(var0)) {
         return false;
      } else {
         int var1 = a(Enchantments.SHARPNESS, var0);
         return var1 >= 8 && var1 < 50;
      }
   }

   public static boolean k(ItemStack var0) {
      if (var0.isEmpty()) {
         return false;
      } else {
         return var0.getItem() != Items.GOLDEN_AXE ? false : a(Enchantments.SHARPNESS, var0) > 100;
      }
   }

   public static boolean l(ItemStack var0) {
      return var0.isEmpty() ? false : var0.getItem() == Items.ENCHANTED_GOLDEN_APPLE;
   }

   public static boolean m(ItemStack var0) {
      return var0.isEmpty() ? false : var0.getItem() == Items.END_CRYSTAL;
   }

   public static boolean n(ItemStack var0) {
      if (var0.isEmpty()) {
         return false;
      } else {
         return var0.getItem() != Items.SLIME_BALL ? false : a(Enchantments.KNOCKBACK, var0) > 1;
      }
   }

   public static boolean o(ItemStack var0) {
      if (var0.isEmpty()) {
         return false;
      } else {
         return var0.getItem() != Items.STICK ? false : a(Enchantments.KNOCKBACK, var0) > 1;
      }
   }

   public static int b() {
      for (int var0 = 9; var0 < 36; var0++) {
         if (a.player.getInventory().getItem(var0).isEmpty()) {
            return var0;
         }
      }

      return -1;
   }

   public static int c() {
      for (int var0 = 0; var0 < 9; var0++) {
         if (a.player.getInventory().getItem(var0).isEmpty()) {
            return var0;
         }
      }

      return -1;
   }

   public static int p(ItemStack var0) {
      return a(Enchantments.PUNCH, var0);
   }

   public static int q(ItemStack var0) {
      return a(Enchantments.POWER, var0);
   }

   public static List<ItemStack> d() {
      ArrayList var0 = new ArrayList(40);
      if (a.player == null) {
         return var0;
      } else {
         Inventory var1 = a.player.getInventory();

         for (int var2 = 0; var2 < 36; var2++) {
            var0.add(var1.getItem(var2));
         }

         var0.add(a.player.getItemBySlot(EquipmentSlot.FEET));
         var0.add(a.player.getItemBySlot(EquipmentSlot.LEGS));
         var0.add(a.player.getItemBySlot(EquipmentSlot.CHEST));
         var0.add(a.player.getItemBySlot(EquipmentSlot.HEAD));
         return var0;
      }
   }

   public static float a(EquipmentSlot var0) {
      return d().stream().filter(b4::a).map(b4::A).max(Float::compareTo).orElse(0.0F);
   }

   public static float b(EquipmentSlot var0) {
      return var0 != null && var0.isArmor() && a.player != null ? A(a.player.getItemBySlot(var0)) : 0.0F;
   }

   public static float e() {
      return d().stream().filter(b4::ah).map(b4::z).max(Float::compareTo).orElse(0.0F);
   }

   public static ItemStack f() {
      return d().stream().filter(b4::ag).max(Comparator.comparingInt(b4::af)).orElse(null);
   }

   public static int r(ItemStack var0) {
      if (var0 == null) {
         return -1;
      } else {
         for (int var1 = 0; var1 < 36; var1++) {
            if (a.player.getInventory().getItem(var1) == var0) {
               return var1;
            }
         }

         return -1;
      }
   }

   public static boolean s(ItemStack var0) {
      if (!var0.isEmpty()) {
         if (var0.getItem() instanceof PlayerHeadItem) {
            return false;
         }

         String var1 = var0.getDisplayName().getString();
         if (var1.contains("Click")) {
            return false;
         }

         if (var1.contains("Right")) {
            return false;
         }

         if (var1.contains("点击")) {
            return false;
         }

         if (var1.contains("Teleport")) {
            return false;
         }

         if (var1.contains("使用")) {
            return false;
         }

         if (var1.contains("传送")) {
            return false;
         }

         if (var1.contains("再来")) {
            return false;
         }
      }

      return true;
   }

   public static int a(Item var0) {
      for (int var1 = 0; var1 < 36; var1++) {
         ItemStack var2 = a.player.getInventory().getItem(var1);
         if (var2.getItem() == var0) {
            return var1;
         }
      }

      return -1;
   }

   public static ItemStack g() {
      return d().stream().filter(b4::ae).max(Comparator.comparingInt(ItemStack::getCount)).orElse(null);
   }

   public static ItemStack h() {
      return d().stream().filter(b4::ad).findAny().orElse(null);
   }

   public static int i() {
      return d().stream().filter(b4::ac).mapToInt(ItemStack::getCount).sum();
   }

   public static ItemStack j() {
      return d().stream().filter(b4::ab).min(Comparator.comparingInt(ItemStack::getCount)).orElse(null);
   }

   public static ItemStack k() {
      return d().stream().filter(b4::aa).min(Comparator.comparingInt(ItemStack::getCount)).orElse(null);
   }

   public static ItemStack l() {
      return d().stream().filter(b4::Z).min(Comparator.comparingInt(ItemStack::getCount)).orElse(null);
   }

   public static ItemStack m() {
      return d().stream().filter(b4::Y).max(Comparator.comparingInt(ItemStack::getCount)).orElse(null);
   }

   public static float n() {
      return d().stream().filter(b4::X).map(b4::x).max(Float::compareTo).orElse(0.0F);
   }

   public static ItemStack o() {
      return d().stream().filter(b4::W).max(Comparator.comparingInt(b4::V)).orElse(null);
   }

   public static float p() {
      return d().stream().filter(b4::U).map(b4::x).max(Float::compareTo).orElse(0.0F);
   }

   public static ItemStack q() {
      return d().stream().filter(b4::T).max(Comparator.comparingInt(b4::S)).orElse(null);
   }

   public static ItemStack r() {
      return d().stream().filter(b4::R).max(Comparator.comparingInt(b4::Q)).orElse(null);
   }

   public static float s() {
      return d().stream().filter(b4::P).map(b4::x).max(Float::compareTo).orElse(0.0F);
   }

   public static ItemStack t() {
      return d().stream().filter(b4::O).max(Comparator.comparingInt(b4::N)).orElse(null);
   }

   public static float u() {
      return d().stream().filter(b4::M).map(b4::B).max(Float::compareTo).orElse(0.0F);
   }

   public static ItemStack v() {
      return d().stream().filter(b4::L).max(Comparator.comparingInt(b4::K)).orElse(null);
   }

   public static float w() {
      return d().stream().filter(b4::J).map(b4::v).max(Float::compareTo).orElse(0.0F);
   }

   public static ItemStack x() {
      return d().stream().filter(b4::I).max(Comparator.comparingInt(b4::H)).orElse(null);
   }

   public static float y() {
      return d().stream().filter(b4::G).map(b4::w).max(Float::compareTo).orElse(0.0F);
   }

   public static ItemStack z() {
      return d().stream().filter(b4::F).max(Comparator.comparingInt(b4::E)).orElse(null);
   }

   public static boolean t(ItemStack var0) {
      return v(var0) > 10.0F && s(var0);
   }

   public static boolean u(ItemStack var0) {
      return w(var0) > 10.0F && s(var0);
   }

   public static boolean b(Item var0) {
      return d().stream().anyMatch(b4::b);
   }

   public static int c(Item var0) {
      return d().stream().filter(b4::a).mapToInt(ItemStack::getCount).sum();
   }

   public static float v(ItemStack var0) {
      if (var0 == null) {
         return 0.0F;
      } else if (var0.isEmpty()) {
         return 0.0F;
      } else if (var0.getItem() instanceof BowItem) {
         float var1 = 10.0F;
         var1 += (float)a(Enchantments.PUNCH, var0);
         var1 += (float)a(Enchantments.INFINITY, var0);
         var1 += (float)a(Enchantments.FLAME, var0);
         var1 += (float)a(Enchantments.POWER, var0) / 10.0F;
         return var1 + (float)var0.getDamageValue() / (float)var0.getMaxDamage();
      } else {
         return 0.0F;
      }
   }

   public static float w(ItemStack var0) {
      if (var0 == null) {
         return 0.0F;
      } else if (var0.isEmpty()) {
         return 0.0F;
      } else if (var0.getItem() instanceof BowItem) {
         float var1 = 10.0F;
         var1 += (float)a(Enchantments.PUNCH, var0) / 10.0F;
         var1 += (float)a(Enchantments.INFINITY, var0);
         var1 += (float)a(Enchantments.FLAME, var0);
         var1 += (float)a(Enchantments.POWER, var0);
         return var1 + (float)var0.getDamageValue() / (float)var0.getMaxDamage();
      } else {
         return 0.0F;
      }
   }

   public static float x(ItemStack var0) {
      float var1 = 0.0F;
      if (var0 == null) {
         return 0.0F;
      } else if (var0.isEmpty()) {
         return 0.0F;
      } else if (C(var0)) {
         return 0.0F;
      } else if (j(var0)) {
         return 0.0F;
      } else {
         if (b(var0)) {
            var1 += var0.getDestroySpeed(Blocks.STONE.defaultBlockState());
         } else if (c(var0)) {
            var1 += var0.getDestroySpeed(Blocks.OAK_LOG.defaultBlockState());
         } else {
            if (!d(var0)) {
               return 0.0F;
            }

            var1 += var0.getDestroySpeed(Blocks.DIRT.defaultBlockState());
         }

         int var2 = a(Enchantments.EFFICIENCY, var0);
         if (var2 > 0) {
            var1 += (float)var2 * 0.0075F;
         }

         return var1;
      }
   }

   public static float y(ItemStack var0) {
      float var1 = 0.0F;
      if (var0 == null) {
         return 0.0F;
      } else if (var0.isEmpty()) {
         return 0.0F;
      } else {
         if (c(var0) && j(var0)) {
            Item var2 = var0.getItem();
            if (var2 == Items.WOODEN_AXE) {
               var1 += 4.0F;
            } else if (var2 == Items.STONE_AXE) {
               var1 += 5.0F;
            } else if (var2 == Items.IRON_AXE) {
               var1 += 6.0F;
            } else if (var2 == Items.GOLDEN_AXE) {
               var1 += 4.0F;
            } else if (var2 == Items.DIAMOND_AXE) {
               var1 += 7.0F;
            }
         }

         int var3 = a(Enchantments.SHARPNESS, var0);
         if (var3 > 0) {
            var1 += a(var3);
         }

         return var1;
      }
   }

   public static float z(ItemStack var0) {
      float var1 = 0.0F;
      if (var0 == null) {
         return 0.0F;
      } else if (var0.isEmpty()) {
         return 0.0F;
      } else {
         if (a(var0)) {
            var1 += (float)a(var0, Attributes.ATTACK_DAMAGE, EquipmentSlot.MAINHAND) + 1.0F;
         }

         int var2 = a(Enchantments.SHARPNESS, var0);
         if (var2 > 0) {
            var1 += a(var2);
         }

         return var1;
      }
   }

   public static float A(ItemStack var0) {
      int var1 = 0;
      if (var0 == null) {
         return 0.0F;
      } else if (var0.isEmpty()) {
         return 0.0F;
      } else {
         if (f(var0)) {
            var1 += (int)(g(var0) * 100.0);
            var1 += (int)(a(var0, Attributes.ARMOR_TOUGHNESS, e(var0)) * 10.0);
         }

         var1 += a(Enchantments.PROTECTION, var0);
         return (float)var1;
      }
   }

   public static float B(ItemStack var0) {
      int var1 = 0;
      if (var0 == null) {
         return 0.0F;
      } else if (var0.isEmpty()) {
         return 0.0F;
      } else {
         if (var0.getItem() instanceof CrossbowItem) {
            var1 += a(Enchantments.QUICK_CHARGE, var0);
            var1 += a(Enchantments.MULTISHOT, var0);
            var1 += a(Enchantments.PIERCING, var0);
         }

         return (float)var1;
      }
   }

   public static boolean C(ItemStack var0) {
      if (var0.isEmpty()) {
         return false;
      } else if (c(var0) && var0.getItem() == Items.GOLDEN_AXE && a(Enchantments.SHARPNESS, var0) > 100) {
         return true;
      } else if (var0.getItem() == Items.SLIME_BALL && a(Enchantments.KNOCKBACK, var0) > 1) {
         return true;
      } else {
         return var0.getItem() == Items.TOTEM_OF_UNDYING ? true : var0.getItem() == Items.END_CRYSTAL;
      }
   }

   public static boolean D(ItemStack var0) {
      if (var0.isEmpty()) {
         return true;
      } else {
         Item var1 = var0.getItem();
         if (var1 instanceof BlockItem var2) {
            if (var2.getBlock() == Blocks.ENCHANTING_TABLE) {
               return false;
            }

            if (var2.getBlock() == Blocks.COBWEB) {
               return false;
            }
         } else {
            if (var1 == Items.BOOK) {
               return false;
            }

            if (var1 instanceof ExperienceBottleItem) {
               return false;
            }

            if (var1 instanceof FireworkRocketItem) {
               return false;
            }

            if (var1 == Items.WHEAT_SEEDS || var1 == Items.BEETROOT_SEEDS || var1 == Items.MELON_SEEDS || var1 == Items.PUMPKIN_SEEDS) {
               return false;
            }

            if (var1 == Items.FLINT_AND_STEEL) {
               return false;
            }
         }

         return true;
      }
   }

   private static boolean a(Item var0, ItemStack var1) {
      return !var1.isEmpty() && var1.getItem() == var0;
   }

   private static boolean b(Item var0, ItemStack var1) {
      return !var1.isEmpty() && var1.getItem() == var0;
   }

   private static int E(ItemStack var0) {
      return (int)(w(var0) * 100.0F);
   }

   private static boolean F(ItemStack var0) {
      return !var0.isEmpty() && var0.getItem() instanceof BowItem && s(var0);
   }

   private static boolean G(ItemStack var0) {
      return !var0.isEmpty() && var0.getItem() instanceof BowItem && s(var0);
   }

   private static int H(ItemStack var0) {
      return (int)(v(var0) * 100.0F);
   }

   private static boolean I(ItemStack var0) {
      return !var0.isEmpty() && var0.getItem() instanceof BowItem && s(var0);
   }

   private static boolean J(ItemStack var0) {
      return !var0.isEmpty() && var0.getItem() instanceof BowItem && s(var0);
   }

   private static int K(ItemStack var0) {
      return (int)(B(var0) * 100.0F);
   }

   private static boolean L(ItemStack var0) {
      return !var0.isEmpty() && var0.getItem() instanceof CrossbowItem && s(var0);
   }

   private static boolean M(ItemStack var0) {
      return !var0.isEmpty() && var0.getItem() instanceof CrossbowItem && s(var0);
   }

   private static int N(ItemStack var0) {
      return (int)(x(var0) * 100.0F);
   }

   private static boolean O(ItemStack var0) {
      return !var0.isEmpty() && d(var0) && s(var0);
   }

   private static boolean P(ItemStack var0) {
      return !var0.isEmpty() && d(var0) && s(var0);
   }

   private static int Q(ItemStack var0) {
      return (int)(y(var0) * 100.0F);
   }

   private static boolean R(ItemStack var0) {
      return !var0.isEmpty() && c(var0) && j(var0) && s(var0) && !k(var0);
   }

   private static int S(ItemStack var0) {
      return (int)(x(var0) * 100.0F);
   }

   private static boolean T(ItemStack var0) {
      return !var0.isEmpty() && c(var0) && !j(var0) && s(var0);
   }

   private static boolean U(ItemStack var0) {
      return !var0.isEmpty() && c(var0) && !j(var0) && s(var0);
   }

   private static int V(ItemStack var0) {
      return (int)(x(var0) * 100.0F);
   }

   private static boolean W(ItemStack var0) {
      return !var0.isEmpty() && b(var0) && s(var0);
   }

   private static boolean X(ItemStack var0) {
      return !var0.isEmpty() && b(var0) && s(var0);
   }

   private static boolean Y(ItemStack var0) {
      return !var0.isEmpty() && var0.getItem() instanceof BlockItem && ScaffoldModule.a(var0) && s(var0);
   }

   private static boolean Z(ItemStack var0) {
      return !var0.isEmpty() && var0.getItem() instanceof BlockItem && ScaffoldModule.a(var0) && s(var0);
   }

   private static boolean aa(ItemStack var0) {
      return !var0.isEmpty() && var0.getItem() instanceof ArrowItem && s(var0);
   }

   private static boolean ab(ItemStack var0) {
      return !var0.isEmpty() && (var0.getItem() == Items.EGG || var0.getItem() == Items.SNOWBALL);
   }

   private static boolean ac(ItemStack var0) {
      return !var0.isEmpty() && var0.getItem() instanceof BlockItem && ScaffoldModule.a(var0) && s(var0);
   }

   private static boolean ad(ItemStack var0) {
      return !var0.isEmpty() && var0.getItem() instanceof FishingRodItem && s(var0);
   }

   private static boolean ae(ItemStack var0) {
      return !var0.isEmpty() && (var0.getItem() == Items.EGG || var0.getItem() == Items.SNOWBALL) && s(var0);
   }

   private static int af(ItemStack var0) {
      return (int)(z(var0) * 100.0F);
   }

   private static boolean ag(ItemStack var0) {
      return !var0.isEmpty() && a(var0);
   }

   private static boolean ah(ItemStack var0) {
      return !var0.isEmpty() && a(var0);
   }

   private static boolean a(EquipmentSlot var0, ItemStack var1) {
      return !var1.isEmpty() && f(var1) && e(var1) == var0;
   }

   private static boolean ai(ItemStack var0) {
      if (var0.isEmpty()) {
         return false;
      } else {
         String var1 = var0.getDisplayName().getString();
         return var1.contains("长按点击") || var1.contains("点击使用") || var1.contains("离开游戏") || var1.contains("选择一个队伍") || var1.contains("再来一局");
      }
   }
}
