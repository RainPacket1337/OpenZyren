package a;

import com.mojang.logging.LogUtils;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.EggItem;
import net.minecraft.world.item.EndCrystalItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SnowballItem;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector4f;
import org.slf4j.Logger;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "ItemTags",
   description = "Show item tags.",
   category = ModuleCategory.RENDER
)
public class ItemTagsModule extends Module {
   private static final boolean m = false;
   private static final Logger logger = LogUtils.getLogger();
   private static long p;
   private final ConcurrentHashMap<ItemEntity, ClientVector2> q = new ConcurrentHashMap<>();
   private final List<ItemStackSummary> r = new ArrayList<>();
   private final List<Vector4f> s = new ArrayList<>();
   private static final int t = new Color(0, 0, 0, 40).getRGB();
   public FloatValue settingScale = ValueBuilder.create(this, "Scale").defaultValue(0.35F).increment(0.01F).minimum(0.1F).maximum(0.5F).build().asFloat();
   BooleanValue settingAllItems = ValueBuilder.create(this, "All Items").defaultValue(false).build().asBoolean();
   BooleanValue settingGodItems = ValueBuilder.create(this, "God Items").defaultValue(true).visibleWhen(this::v).build().asBoolean();
   BooleanValue settingDiamond = ValueBuilder.create(this, "Diamond").defaultValue(true).visibleWhen(this::u).build().asBoolean();
   BooleanValue settingGold = ValueBuilder.create(this, "Gold").defaultValue(true).visibleWhen(this::t).build().asBoolean();
   BooleanValue settingIron = ValueBuilder.create(this, "Iron").defaultValue(true).visibleWhen(this::s).build().asBoolean();
   BooleanValue settingEnderPearl = ValueBuilder.create(this, "Ender Pearl").defaultValue(true).visibleWhen(this::r).build().asBoolean();
   BooleanValue settingGoldenApple = ValueBuilder.create(this, "Golden Apple").defaultValue(true).visibleWhen(this::q).build().asBoolean();
   BooleanValue settingUsefulItem = ValueBuilder.create(this, "Useful Item").defaultValue(true).visibleWhen((java.util.function.Supplier<Boolean>)this::c).build().asBoolean();

   static String d(String paramString) {
      if (paramString == null) {
         return "";
      } else {
         String localString = paramString.trim();
         if (localString.length() >= 2) {
            char localChar = localString.charAt(0);
            char localChar2 = localString.charAt(localString.length() - 1);
            if (localChar == '[' && localChar2 == ']' || localChar == 12304 && localChar2 == 12305 || localChar == '（' && localChar2 == '）' || localChar == '(' && localChar2 == ')') {
               localString = localString.substring(1, localString.length() - 1).trim();
            }
         }

         return localString.replace("[", "").replace("]", "").replace("【", "").replace("】", "");
      }
   }

   private static boolean a(ItemStack paramItemStack) {
      return paramItemStack.is(Items.ENCHANTED_GOLDEN_APPLE);
   }

   private static boolean a(ClientVector2 paramClientVector2) {
      if (paramClientVector2 == null) {
         return false;
      } else {
         float localFloat = paramClientVector2.getX();
         float localFloat2 = paramClientVector2.getY();
         return !Float.isNaN(localFloat)
            && !Float.isInfinite(localFloat)
            && !Float.isNaN(localFloat2)
            && !Float.isInfinite(localFloat2)
            && Math.abs(localFloat) < 1000000.0F
            && Math.abs(localFloat2) < 1000000.0F;
      }
   }

   private boolean b(ItemStack paramItemStack) {
      if (paramItemStack == null) {
         return false;
      } else if (paramItemStack.isEmpty()) {
         return false;
      } else if (this.settingAllItems.getValue()) {
         return true;
      } else {
         if (this.settingGodItems.getValue()) {
            if (InventoryItemUtils.n(paramItemStack)) {
               return true;
            }

            if (a(paramItemStack)) {
               return true;
            }

            if (InventoryItemUtils.k(paramItemStack)) {
               return true;
            }
         }

         if (this.settingDiamond.getValue() && paramItemStack.getItem() == Items.DIAMOND) {
            return true;
         } else if (this.settingGold.getValue() && paramItemStack.getItem() == Items.GOLD_INGOT) {
            return true;
         } else if (this.settingIron.getValue() && paramItemStack.getItem() == Items.IRON_INGOT) {
            return true;
         } else if (this.settingEnderPearl.getValue() && paramItemStack.getItem() == Items.ENDER_PEARL) {
            return true;
         } else if (this.settingGoldenApple.getValue() && paramItemStack.getItem() == Items.GOLDEN_APPLE) {
            return true;
         } else {
            if (this.settingUsefulItem.getValue()) {
               if (paramItemStack.getItem() instanceof BlockItem && paramItemStack.getCount() < 8) {
                  return false;
               }

               if ((paramItemStack.getItem() instanceof SnowballItem || paramItemStack.getItem() instanceof EggItem) && paramItemStack.getCount() < 3) {
                  return false;
               }

               if (ChestStealerModule.a(paramItemStack)) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   boolean c(ItemStack paramItemStack) {
      if (InventoryItemUtils.n(paramItemStack)) {
         return true;
      } else if (a(paramItemStack)) {
         return true;
      } else {
         return paramItemStack.getItem() instanceof EndCrystalItem ? true : InventoryItemUtils.k(paramItemStack);
      }
   }

   private void a(float paramFloat) {
      this.q.clear();
      this.r.clear();

      for (Entity localEntity : minecraft.level.entitiesForRendering()) {
         if (localEntity instanceof ItemEntity) {
            ItemEntity localItemEntity = (ItemEntity)localEntity;
            if (this.b(localItemEntity.getItem())) {
               double localDouble = MathUtils.a(paramFloat, localEntity.xo, localEntity.getX());
               double localDouble2 = MathUtils.a(paramFloat, localEntity.yo, localEntity.getY()) + (double)localEntity.getBbHeight() + 0.5;
               double localDouble3 = MathUtils.a(paramFloat, localEntity.zo, localEntity.getZ());
               Vec3 localVec3 = new Vec3(localDouble, localDouble2, localDouble3);
               ItemStackSummary localItemStackSummary = null;

               for (ItemStackSummary localItemStackSummary2 : this.r) {
                  if (localItemStackSummary2.b.distanceToSqr(localVec3) <= 1.0) {
                     localItemStackSummary = localItemStackSummary2;
                     break;
                  }
               }

               if (localItemStackSummary == null) {
                  localItemStackSummary = new ItemStackSummary(this, localVec3);
                  this.r.add(localItemStackSummary);
               } else {
                  localItemStackSummary.a(localVec3);
               }

               localItemStackSummary.a(localItemEntity.getItem());
            }
         }
      }

      for (ItemStackSummary localItemStackSummary3 : this.r) {
         ClientVector2 localClientVector2 = WorldProjectionUtils.a(localItemStackSummary3.b.x, localItemStackSummary3.b.y, localItemStackSummary3.b.z, paramFloat);
         if (a(localClientVector2)) {
            localClientVector2.setY(localClientVector2.getY() - 2.0F);
            localItemStackSummary3.screenPosition = localClientVector2;
         }
      }
   }

   private static String a(double paramDouble) {
      return String.format("%.2f", paramDouble);
   }

   @Subscribe
   public void onRenderWorld(RenderWorldEvent paramRenderWorldEvent) {
      try {
         this.a(paramRenderWorldEvent.getPartialTick());
      } catch (Exception caughtException) {
      }
   }

   @Subscribe
   public void onPostProcessMask(PostProcessMaskEvent paramPostProcessMaskEvent) {
      if (paramPostProcessMaskEvent.getPhase() == EventPhase.BLUR || paramPostProcessMaskEvent.getPhase() == EventPhase.SHADOW || paramPostProcessMaskEvent.getPhase() == EventPhase.GLOW) {
         for (Vector4f localVector4f : this.s) {
            RenderUtils.a(paramPostProcessMaskEvent.getPoseStack(), localVector4f.x(), localVector4f.y(), localVector4f.z(), localVector4f.w(), 1073741824);
         }
      }
   }

   @Subscribe
   public void onRenderHud(RenderHudEvent paramRenderHudEvent) {
      try {
         GuiGraphics localGuiGraphics = paramRenderHudEvent.getGuiGraphics();
         this.s.clear();
         FontRenderer localFontRenderer = FontRegistry.c;
         double localDouble = (double)this.settingScale.getValue();
         float localFloat = (float)localFontRenderer.a(true, localDouble);

         for (ItemStackSummary localItemStackSummary : this.r) {
            if (localItemStackSummary != null && localItemStackSummary.screenPosition != null) {
               ClientVector2 localClientVector2 = localItemStackSummary.screenPosition;
               List localList = localItemStackSummary.a();
               if (!localList.isEmpty()) {
                  float localFloat2 = 0.0F;

                  for (ColoredText localColoredText : (Iterable<ColoredText>)localList) {
                     localFloat2 = Math.max(localFloat2, localFontRenderer.a(localColoredText.a, localDouble));
                  }

                  float localFloat3 = localFloat2 + 8.0F;
                  float localFloat4 = (float)localList.size() * localFloat * 0.9F + 4.0F;
                  float localFloat5 = localClientVector2.y - localFloat4;
                  float localFloat6 = localClientVector2.x - localFloat3 / 2.0F;
                  float localFloat7 = localClientVector2.x + localFloat3 / 2.0F;
                  this.s.add(new Vector4f(localClientVector2.x - localFloat3 / 2.0F, localFloat5, localClientVector2.x + localFloat3 / 2.0F, localClientVector2.y));
                  localGuiGraphics.pose().pushMatrix();
                  RenderUtils.c(localGuiGraphics, localFloat6, localFloat5, localFloat7, localClientVector2.y, t);
                  float localFloat8 = localFloat5 + 2.0F;

                  for (ColoredText localColoredText2 : (Iterable<ColoredText>)localList) {
                     float localFloat9 = localFontRenderer.a(localColoredText2.a, localDouble);
                     localFontRenderer.a(localGuiGraphics, localColoredText2.a, (double)(localClientVector2.x - localFloat9 / 2.0F), (double)localFloat8, localColoredText2.color, true, localDouble);
                     localFloat8 += localFloat * 0.9F;
                  }

                  localGuiGraphics.pose().popMatrix();
               }
            }
         }
      } catch (Exception caughtException) {
      }
   }

   private Boolean c() {
      return !this.settingAllItems.getValue();
   }

   private Boolean q() {
      return !this.settingAllItems.getValue();
   }

   private Boolean r() {
      return !this.settingAllItems.getValue();
   }

   private Boolean s() {
      return !this.settingAllItems.getValue();
   }

   private Boolean t() {
      return !this.settingAllItems.getValue();
   }

   private Boolean u() {
      return !this.settingAllItems.getValue();
   }

   private Boolean v() {
      return !this.settingAllItems.getValue();
   }
}


