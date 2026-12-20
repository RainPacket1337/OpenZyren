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
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "ItemTags",
   c = "Show item tags.",
   d = ModuleCategory.RENDER
)
public class ItemTagsModule extends Module {
   private static final boolean m = false;
   private static final Logger o = LogUtils.getLogger();
   private static long p;
   private final ConcurrentHashMap<ItemEntity, bh__6268> q = new ConcurrentHashMap<>();
   private final List<bg__6267> r = new ArrayList<>();
   private final List<Vector4f> s = new ArrayList<>();
   private static final int t = new Color(0, 0, 0, 40).getRGB();
   public cm__636d u = cI__6349.a(this, "Scale").a(0.35F).d(0.01F).b(0.1F).c(0.5F).a().d();
   cl__636c v = cI__6349.a(this, "All Items").a(false).a().c();
   cl__636c w = cI__6349.a(this, "God Items").a(true).a(this::v).a().c();
   cl__636c x = cI__6349.a(this, "Diamond").a(true).a(this::u).a().c();
   cl__636c y = cI__6349.a(this, "Gold").a(true).a(this::t).a().c();
   cl__636c z = cI__6349.a(this, "Iron").a(true).a(this::s).a().c();
   cl__636c A = cI__6349.a(this, "Ender Pearl").a(true).a(this::r).a().c();
   cl__636c B = cI__6349.a(this, "Golden Apple").a(true).a(this::q).a().c();
   cl__636c C = cI__6349.a(this, "Useful Item").a(true).a((java.util.function.Supplier<Boolean>)this::c).a().c();

   static String d(String var0) {
      if (var0 == null) {
         return "";
      } else {
         String var1 = var0.trim();
         if (var1.length() >= 2) {
            char var2 = var1.charAt(0);
            char var3 = var1.charAt(var1.length() - 1);
            if (var2 == '[' && var3 == ']' || var2 == 12304 && var3 == 12305 || var2 == '（' && var3 == '）' || var2 == '(' && var3 == ')') {
               var1 = var1.substring(1, var1.length() - 1).trim();
            }
         }

         return var1.replace("[", "").replace("]", "").replace("【", "").replace("】", "");
      }
   }

   private static boolean a(ItemStack var0) {
      return var0.is(Items.ENCHANTED_GOLDEN_APPLE);
   }

   private static boolean a(bh__6268 var0) {
      if (var0 == null) {
         return false;
      } else {
         float var1 = var0.c();
         float var2 = var0.d();
         return !Float.isNaN(var1)
            && !Float.isInfinite(var1)
            && !Float.isNaN(var2)
            && !Float.isInfinite(var2)
            && Math.abs(var1) < 1000000.0F
            && Math.abs(var2) < 1000000.0F;
      }
   }

   private boolean b(ItemStack var1) {
      if (var1 == null) {
         return false;
      } else if (var1.isEmpty()) {
         return false;
      } else if (this.v.l()) {
         return true;
      } else {
         if (this.w.l()) {
            if (b4.n(var1)) {
               return true;
            }

            if (a(var1)) {
               return true;
            }

            if (b4.k(var1)) {
               return true;
            }
         }

         if (this.x.l() && var1.getItem() == Items.DIAMOND) {
            return true;
         } else if (this.y.l() && var1.getItem() == Items.GOLD_INGOT) {
            return true;
         } else if (this.z.l() && var1.getItem() == Items.IRON_INGOT) {
            return true;
         } else if (this.A.l() && var1.getItem() == Items.ENDER_PEARL) {
            return true;
         } else if (this.B.l() && var1.getItem() == Items.GOLDEN_APPLE) {
            return true;
         } else {
            if (this.C.l()) {
               if (var1.getItem() instanceof BlockItem && var1.getCount() < 8) {
                  return false;
               }

               if ((var1.getItem() instanceof SnowballItem || var1.getItem() instanceof EggItem) && var1.getCount() < 3) {
                  return false;
               }

               if (ChestStealerModule.a(var1)) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   boolean c(ItemStack var1) {
      if (b4.n(var1)) {
         return true;
      } else if (a(var1)) {
         return true;
      } else {
         return var1.getItem() instanceof EndCrystalItem ? true : b4.k(var1);
      }
   }

   private void a(float var1) {
      this.q.clear();
      this.r.clear();

      for (Entity var3 : b.level.entitiesForRendering()) {
         if (var3 instanceof ItemEntity) {
            ItemEntity var4 = (ItemEntity)var3;
            if (this.b(var4.getItem())) {
               double var5 = cc__6363.a(var1, var3.xo, var3.getX());
               double var7 = cc__6363.a(var1, var3.yo, var3.getY()) + (double)var3.getBbHeight() + 0.5;
               double var9 = cc__6363.a(var1, var3.zo, var3.getZ());
               Vec3 var11 = new Vec3(var5, var7, var9);
               bg__6267 var12 = null;

               for (bg__6267 var14 : this.r) {
                  if (var14.b.distanceToSqr(var11) <= 1.0) {
                     var12 = var14;
                     break;
                  }
               }

               if (var12 == null) {
                  var12 = new bg__6267(this, var11);
                  this.r.add(var12);
               } else {
                  var12.a(var11);
               }

               var12.a(var4.getItem());
            }
         }
      }

      for (bg__6267 var16 : this.r) {
         bh__6268 var17 = dw__6477.a(var16.b.x, var16.b.y, var16.b.z, var1);
         if (a(var17)) {
            var17.b(var17.d() - 2.0F);
            var16.d = var17;
         }
      }
   }

   private static String a(double var0) {
      return String.format("%.2f", var0);
   }

   @b
   public void a(bv__6276 var1) {
      try {
         this.a(var1.a());
      } catch (Exception var3) {
      }
   }

   @b
   public void a(dD__6444 var1) {
      if (var1.b() == n__6e.BLUR || var1.b() == n__6e.SHADOW || var1.b() == n__6e.GLOW) {
         for (Vector4f var3 : this.s) {
            dK__644b.a(var1.a(), var3.x(), var3.y(), var3.z(), var3.w(), 1073741824);
         }
      }
   }

   @b
   public void a(dz__647a var1) {
      try {
         GuiGraphics var2 = var1.b();
         this.s.clear();
         bK__624b var3 = bl__626c.c;
         double var4 = (double)this.u.p();
         float var6 = (float)var3.a(true, var4);

         for (bg__6267 var8 : this.r) {
            if (var8 != null && var8.d != null) {
               bh__6268 var9 = var8.d;
               List var10 = var8.a();
               if (!var10.isEmpty()) {
                  float var11 = 0.0F;

                  for (bV__6256 var13 : (Iterable<bV__6256>)var10) {
                     var11 = Math.max(var11, var3.a(var13.a, var4));
                  }

                  float var22 = var11 + 8.0F;
                  float var23 = (float)var10.size() * var6 * 0.9F + 4.0F;
                  float var14 = var9.b - var23;
                  float var15 = var9.a - var22 / 2.0F;
                  float var16 = var9.a + var22 / 2.0F;
                  this.s.add(new Vector4f(var9.a - var22 / 2.0F, var14, var9.a + var22 / 2.0F, var9.b));
                  var2.pose().pushMatrix();
                  dK__644b.c(var2, var15, var14, var16, var9.b, t);
                  float var17 = var14 + 2.0F;

                  for (bV__6256 var19 : (Iterable<bV__6256>)var10) {
                     float var20 = var3.a(var19.a, var4);
                     var3.a(var2, var19.a, (double)(var9.a - var20 / 2.0F), (double)var17, var19.b, true, var4);
                     var17 += var6 * 0.9F;
                  }

                  var2.pose().popMatrix();
               }
            }
         }
      } catch (Exception var21) {
      }
   }

   private Boolean c() {
      return !this.v.l();
   }

   private Boolean q() {
      return !this.v.l();
   }

   private Boolean r() {
      return !this.v.l();
   }

   private Boolean s() {
      return !this.v.l();
   }

   private Boolean t() {
      return !this.v.l();
   }

   private Boolean u() {
      return !this.v.l();
   }

   private Boolean v() {
      return !this.v.l();
   }
}


