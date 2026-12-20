package a;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Vector4f;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "NameTags",
   d = ModuleCategory.RENDER,
   c = "Renders name tags"
)
public class NameTagsModule extends Module {
   public cl__636c m = cI__6349.a(this, "Middle Click Friend").a(true).a().c();
   public cl__636c o = cI__6349.a(this, "Compass Position").a(true).a().c();
   public cl__636c p = cI__6349.a(this, "Compass Only").a(true).a(this::t).a().c();
   public cl__636c q = cI__6349.a(this, "No Player Only").a(true).a(this::s).a().c();
   public cl__636c r = cI__6349.a(this, "Shared ESP").a(true).a().c();
   public cl__636c s = cI__6349.a(this, "Show Player Equipment").a(false).a().c();
   public cm__636d t = cI__6349.a(this, "Scale").a(0.3F).d(0.01F).b(0.1F).c(0.5F).a().d();
   private static final int u = new Color(0, 0, 0, 25).getRGB();
   private static final int v = new Color(0, 0, 0, 55).getRGB();
   private static final int w = new Color(0, 0, 0, 40).getRGB();
   private static final int x = new Color(0, 0, 0, 80).getRGB();
   private final Map<Entity, bh__6268> y = new ConcurrentHashMap<>();
   private final List<db__6462> z = new CopyOnWriteArrayList<>();
   List<Vector4f> A = new ArrayList<>();
   private BlockPos B;
   private bh__6268 C;
   private final Map<Player, Integer> D = new ConcurrentHashMap<>();
   private Player E;

   private boolean c() {
      for (Entity var2 : b.level.entitiesForRendering()) {
         if (var2 != b.player && !(var2 instanceof en) && var2 instanceof Player) {
            return true;
         }
      }

      return false;
   }

   private BlockPos a(ClientLevel var1) {
      return var1.dimensionType().natural() ? var1.getRespawnData().pos() : null;
   }

   @b
   public void a(Z__5a var1) {
      if (var1.c() == n__6e.PRE) {
         if (!this.m.l()) {
            this.E = null;
         } else {
            for (Player var3 : b.level.players()) {
               if (!(var3 instanceof en) && var3 != b.player) {
                  if (a(var3, b.player.getYRot(), b.player.getXRot())) {
                     if (this.D.containsKey(var3)) {
                        this.D.put(var3, this.D.get(var3) + 1);
                     } else {
                        this.D.put(var3, 1);
                     }

                     if (this.D.get(var3) >= 10) {
                        this.E = var3;
                        break;
                     }
                  } else if (this.D.containsKey(var3) && this.D.get(var3) > 0) {
                     this.D.put(var3, this.D.get(var3) - 1);
                  } else {
                     this.D.put(var3, 0);
                  }
               }
            }

            if (this.E != null && this.D.containsKey(this.E) && this.D.get(this.E) <= 0) {
               this.E = null;
            }
         }

         this.B = null;
         if (!b4.b(Items.COMPASS) && this.p.l()) {
            return;
         }

         if (this.c() && this.q.l()) {
            return;
         }

         this.B = this.a(b.level);
      }
   }

   public static boolean a(Entity var0, float var1, float var2) {
      Vec3 var3 = new Vec3(b.player.getX(), b.player.getY() + (double)b.player.getEyeHeight(), b.player.getZ());
      HitResult var4 = dG__6447.a(var0.getBoundingBox(), new bh__6268(var1, var2), var3, 150.0);
      if (var4 == null) {
         return false;
      } else {
         return var4.getType() != Type.ENTITY ? false : var4.getLocation().distanceTo(var3) < 150.0;
      }
   }

   private static void a(List<ItemStack> var0, ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         var0.add(var1);
      }
   }

   private static boolean a(float var0) {
      return !Float.isNaN(var0) && !Float.isInfinite(var0);
   }

   private static boolean a(bh__6268 var0) {
      if (var0 == null) {
         return false;
      } else {
         float var1 = var0.c();
         float var2 = var0.d();
         return a(var1) && a(var2) ? Math.abs(var1) < 1000000.0F && Math.abs(var2) < 1000000.0F : false;
      }
   }

   private static ItemStack a(ItemStack var0) {
      return var0 != null && !var0.isEmpty() ? var0.copy() : ItemStack.EMPTY;
   }

   private static void q() {
   }

   private void a(GuiGraphics var1, Player var2, float var3, float var4) {
      ArrayList var5 = new ArrayList();
      a(var5, a(var2.getMainHandItem()));
      a(var5, a(var2.getItemBySlot(EquipmentSlot.HEAD)));
      a(var5, a(var2.getItemBySlot(EquipmentSlot.CHEST)));
      a(var5, a(var2.getItemBySlot(EquipmentSlot.LEGS)));
      a(var5, a(var2.getItemBySlot(EquipmentSlot.FEET)));
      a(var5, a(var2.getOffhandItem()));
      if (!var5.isEmpty()) {
         float var6 = 1.0F;
         float var7 = 16.0F;
         float var8 = 2.0F;
         float var9 = (float)var5.size() * var7 + (float)(var5.size() - 1) * var8;
         float var10 = var3 - var9 / 2.0F;
         float var11 = var4 - var7 - 3.0F * var6;
         if (a(var10) && a(var11) && !(Math.abs(var10) > 1000000.0F) && !(Math.abs(var11) > 1000000.0F)) {
            float var12 = var10;

            for (ItemStack var14 : (Iterable<ItemStack>)var5) {
               if (var14.isEmpty()) {
                  var12 += var7 + var8;
               } else if (a(var12) && a(var11)) {
                  int var17 = Mth.floor(var12);
                  int var18 = Mth.floor(var11);

                  try {
                     var1.renderItem(var14, var17, var18);
                     var1.renderItemDecorations(b.font, var14, var17, var18);
                  } catch (Throwable var23) {
                     q();
                  } finally {
                     q();
                  }

                  var12 += var7 + var8;
               } else {
                  var12 += var7 + var8;
               }
            }

            q();
         }
      }
   }

   @b
   public void a(dD__6444 var1) {
      if (var1.b() == n__6e.BLUR || var1.b() == n__6e.SHADOW || var1.b() == n__6e.GLOW) {
         float var2 = (float)b.getWindow().getGuiScaledWidth();
         float var3 = (float)b.getWindow().getGuiScaledHeight();

         for (Vector4f var5 : this.A) {
            float var6 = var5.x();
            float var7 = var5.y();
            float var8 = var5.z();
            float var9 = var5.w();
            if (a(var6) && a(var7) && a(var8) && a(var9)) {
               var6 = Mth.clamp(var6, 0.0F, var2);
               var7 = Mth.clamp(var7, 0.0F, var3);
               var8 = Mth.clamp(var8, 0.0F, var2);
               var9 = Mth.clamp(var9, 0.0F, var3);
               if (!(Math.abs(var8 - var6) < 0.5F) && !(Math.abs(var9 - var7) < 0.5F)) {
                  dK__644b.a(var1.a(), var6, var7, var8, var9, 1073741824);
               }
            }
         }
      }
   }

   @b
   public void a(bv__6276 var1) {
      try {
         this.b(var1.a());
         this.C = null;
         if (this.B != null) {
            bh__6268 var2 = dw__6477.a((double)this.B.getX() + 0.5, (double)this.B.getY() + 1.75, (double)this.B.getZ() + 0.5, var1.a());
            if (a(var2)) {
               this.C = var2;
            }
         }
      } catch (Exception var3) {
      }
   }

   @b
   public void a(D__44 var1) {
      if (var1.a() == 2 && !var1.b() && this.m.l() && this.E != null) {
         if (cG__6347.a((Entity)this.E)) {
            bU__6255.a("Removed " + this.E.getName().getString() + " from friends!");
            cG__6347.b(this.E);
         } else {
            bU__6255.a("Added " + this.E.getName().getString() + " as friends!");
            cG__6347.a(this.E);
         }
      }
   }

   @b
   public void a(dz__647a var1) {
      if (this.r()) {
         this.b(var1);
      } else {
         this.c(var1);
      }
   }

   private boolean r() {
      return true;
   }

   private void b(dz__647a var1) {
      GuiGraphics var2 = var1.b();
      this.A.clear();
      if (this.C != null) {
         bh__6268 var3 = this.C;
         float var4 = Math.max(
               80.0F - Mth.sqrt((float)b.player.distanceToSqr((double)this.B.getX() + 0.5, (double)this.B.getY() + 1.75, (double)this.B.getZ() + 0.5)), 0.0F
            )
            * this.t.p()
            / 80.0F;
         String var5 = "Compass";
         float var6 = bl__626c.c.a(var5, (double)var4);
         double var7 = bl__626c.c.a(true, (double)var4);
         float var9 = var3.b - 3.0F;
         float var10 = (float)((double)var3.b + var7) + 1.0F;
         this.A.add(new Vector4f(var3.a - var6 / 2.0F - 2.0F, var9, var3.a + var6 / 2.0F + 2.0F, var10));
         cu__6375.a(false);

         try {
            dK__644b.c(var2, var3.a - var6 / 2.0F - 2.0F, var9, var3.a + var6 / 2.0F + 2.0F, var10, -1);
            cu__6375.b(true);
            dK__644b.c(var2, var3.a - var6 / 2.0F - 2.0F, var9, var3.a + var6 / 2.0F + 2.0F, var10, u);
         } finally {
            q();
            cu__6375.a();
         }

         bl__626c.c.a(0.8F);
         bl__626c.c.a(var2, var5, (double)(var3.a - var6 / 2.0F), (double)(var3.b - 1.0F), Color.WHITE, true, (double)var4);
      }

      for (Entry var50 : this.y.entrySet()) {
         if (var50.getKey() != b.player && var50.getKey() instanceof Player) {
            Player var52 = (Player)var50.getKey();
            var2.pose().pushMatrix();
            float var54 = var52.getHealth();
            if (var54 > 20.0F) {
               var52.setHealth(20.0F);
            }

            bh__6268 var56 = (bh__6268)var50.getValue();
            String var8 = var52.getName().getString();
            String var59 = var8.replace(b.player.getName().getString(), "§dHidden§7");
            ClientFriendModule var60 = (ClientFriendModule)NavenClient.b().h().a(ClientFriendModule.class);
            if (var60 != null && var60.m()) {
               boolean var78 = true;
            } else {
               boolean var10000 = false;
            }

            float var12 = this.t.p();
            bK__624b var13 = bl__626c.c;
            double var14 = (double)var12;
            double var16 = (double)b.player.distanceTo(var52);
            String var18 = "[" + String.format(Locale.ROOT, "%.1f", var16) + "m] ";
            Color var19 = new Color(160, 160, 160);
            boolean var20 = TeamsModule.a(var52);
            boolean var21 = cG__6347.a((Entity)var52);
            boolean var22 = this.E == var52;
            boolean var24 = var22 && var21;
            boolean var25 = var22 && !var21;
            String var26 = (var20 ? "§aTeam§f " : "") + var59;
            String var27 = Math.round(var54) + (var52.getAbsorptionAmount() > 0.0F ? "+" + Math.round(var52.getAbsorptionAmount()) : "") + "HP";
            String var28 = (var26.isEmpty() ? "" : " ") + var27;
            float var29 = var13.a(var18, var14);
            float var30 = var13.a(var26, var14);
            float var31 = var13.a(var28, var14);
            float var32 = var29 + var30 + var31;
            float var33 = 0.0F;
            if (var22) {
               var33 = var13.a(var24 ? "Friend" : "Aiming", var14);
            }

            float var34 = Math.max(var32, var33);
            float var35 = 1.0F - var52.getHealth() / var52.getMaxHealth();
            float var36 = (float)var13.a(true, var14);
            float var37 = var56.a - var34 / 2.0F - 2.0F;
            float var38 = var56.a + var34 / 2.0F + 2.0F;
            float var39 = var56.b - 3.0F;
            float var40 = var56.b + var36 + 1.0F;
            float var41 = var56.b - 1.0F;
            float var42 = var41;
            if (var22) {
               var39 -= var36 + 2.0F;
               var42 = var41 - var36 - 2.0F;
            }

            this.A.add(new Vector4f(var37, var39, var38, var40));
            dK__644b.c(var2, var37, var39, var38, var40, u);
            dK__644b.c(var2, var37, var39, var38 - (var34 + 4.0F) * var35, var40, v);
            float var43 = var56.a - var32 / 2.0F;
            var13.a(0.8F);
            if (var22 && var33 > 0.0F) {
               float var44 = var56.a - var33 / 2.0F;
               if (var24) {
                  var13.a(var2, "Friend", (double)var44, (double)var42, new Color(85, 255, 85), true, var14);
               } else if (var25) {
                  var13.a(var2, "Aiming", (double)var44, (double)var42, new Color(255, 85, 85), true, var14);
               }
            }

            var13.a(var2, var18, (double)var43, (double)var41, var19, true, var14);
            var13.a(var2, var26, (double)(var43 + var29), (double)var41, Color.WHITE, true, var14);
            Color var77 = a(var54, var52.getMaxHealth());
            var13.a(var2, var28, (double)(var43 + var29 + var30), (double)var41, var77, true, var14);
            var13.a(1.0F);
            if (this.s.l()) {
               float var45 = var56.b - 2.0F;
               if (var22) {
                  var45 -= var36 + 2.0F;
               }

               this.a(var2, var52, var56.a, var45);
            }

            var2.pose().popMatrix();
         }
      }

      if (this.r.l()) {
         for (db__6462 var51 : this.z) {
            var2.pose().pushMatrix();
            bh__6268 var53 = var51.f();
            float var55 = this.t.p();
            bK__624b var57 = bl__626c.c;
            double var58 = (double)var55;
            double var61 = b.player.position().distanceTo(var51.e());
            String var62 = "[" + String.format(Locale.ROOT, "%.1f", var61) + "m] ";
            Color var63 = new Color(160, 160, 160);
            String var64 = var51.a() + " §aShared§f";
            String var15 = Math.round(var51.b()) + (var51.d() > 0.0 ? "+" + Math.round(var51.d()) : "") + "HP";
            String var65 = " " + var15;
            float var17 = var57.a(var62, var58);
            float var66 = var57.a(var64, var58);
            float var67 = var57.a(var65, var58);
            float var68 = var17 + var66 + var67;
            double var69 = 1.0 - var51.b() / var51.c();
            float var23 = (float)var57.a(true, var58);
            float var70 = var53.a - var68 / 2.0F - 2.0F;
            float var71 = var53.a + var68 / 2.0F + 2.0F;
            float var72 = var53.b - 3.0F;
            float var73 = var53.b + var23 + 1.0F;
            this.A.add(new Vector4f(var70, var72, var71, var73));
            dK__644b.c(var2, var70, var72, var71, var73, u);
            dK__644b.c(var2, var70, var72, (float)((double)var71 - (double)(var68 + 4.0F) * var69), var73, v);
            float var74 = var53.a - var68 / 2.0F;
            float var75 = var53.b - 1.0F;
            var57.a(0.8F);
            var57.a(var2, var62, (double)var74, (double)var75, var63, true, var58);
            var57.a(var2, var64, (double)(var74 + var17), (double)var75, Color.WHITE, true, var58);
            Color var76 = a((float)var51.b(), (float)var51.c());
            var57.a(var2, var65, (double)(var74 + var17 + var66), (double)var75, var76, true, var58);
            var57.a(1.0F);
            var2.pose().popMatrix();
         }
      }
   }

   private void c(dz__647a var1) {
      GuiGraphics var2 = var1.b();
      this.A.clear();
      if (this.C != null) {
         bh__6268 var3 = this.C;
         float var4 = Math.max(
               80.0F - Mth.sqrt((float)b.player.distanceToSqr((double)this.B.getX() + 0.5, (double)this.B.getY() + 1.75, (double)this.B.getZ() + 0.5)), 0.0F
            )
            * this.t.p()
            / 80.0F;
         String var5 = "Compass";
         float var6 = bl__626c.c.a(var5, (double)var4);
         double var7 = bl__626c.c.a(true, (double)var4);
         float var9 = var3.b - 2.0F;
         float var10 = (float)((double)var3.b + var7);
         this.A.add(new Vector4f(var3.a - var6 / 2.0F - 2.0F, var9, var3.a + var6 / 2.0F + 2.0F, var10));
         cu__6375.a(false);

         try {
            dK__644b.c(var2, var3.a - var6 / 2.0F - 2.0F, var9, var3.a + var6 / 2.0F + 2.0F, var10, -1);
            cu__6375.b(true);
            dK__644b.c(var2, var3.a - var6 / 2.0F - 2.0F, var9, var3.a + var6 / 2.0F + 2.0F, var10, w);
         } finally {
            q();
            cu__6375.a();
         }

         bl__626c.c.a(0.8F);
         bl__626c.c.a(var2, var5, (double)(var3.a - var6 / 2.0F), (double)(var3.b - 1.0F), Color.WHITE, true, (double)var4);
      }

      for (Entry var22 : this.y.entrySet()) {
         if (var22.getKey() != b.player && var22.getKey() instanceof Player) {
            Player var24 = (Player)var22.getKey();
            var2.pose().pushMatrix();
            float var26 = var24.getHealth();
            if (var26 > 20.0F) {
               var24.setHealth(20.0F);
            }

            bh__6268 var29 = (bh__6268)var22.getValue();
            String var8 = var24.getName().getString();
            String var32 = var8.replace(b.player.getName().getString(), "§dHidden§7");
            ClientFriendModule var34 = (ClientFriendModule)NavenClient.b().h().a(ClientFriendModule.class);
            if (var34 != null && var34.m()) {
               boolean var38 = true;
            } else {
               boolean var10000 = false;
            }

            String var12 = "";
            if (TeamsModule.a(var24)) {
               var12 = var12 + "§aTeam§f | ";
            }

            if (cG__6347.a((Entity)var24)) {
               var12 = var12 + "§aFriend§f | ";
            }

            if (this.E == var24) {
               var12 = var12 + "§cAiming§f | ";
            }

            var12 = var12 + var32;
            var12 = var12 + "§f | §c" + Math.round(var26) + (var24.getAbsorptionAmount() > 0.0F ? "+" + Math.round(var24.getAbsorptionAmount()) : "") + "HP";
            float var13 = this.t.p();
            float var14 = bl__626c.c.a(var12, (double)var13);
            float var15 = 1.0F - var24.getHealth() / var24.getMaxHealth();
            double var16 = bl__626c.c.a(true, (double)var13);
            this.A.add(new Vector4f(var29.a - var14 / 2.0F - 2.0F, var29.b - 2.0F, var29.a + var14 / 2.0F + 2.0F, (float)((double)var29.b + var16)));
            dK__644b.c(var2, var29.a - var14 / 2.0F - 2.0F, var29.b - 2.0F, var29.a + var14 / 2.0F + 2.0F, (float)((double)var29.b + var16), w);
            dK__644b.c(
               var2, var29.a - var14 / 2.0F - 2.0F, var29.b - 2.0F, var29.a + var14 / 2.0F + 2.0F - (var14 + 4.0F) * var15, (float)((double)var29.b + var16), x
            );
            bl__626c.c.a(0.8F);
            bl__626c.c.a(var2, var12, (double)(var29.a - var14 / 2.0F), (double)(var29.b - 1.0F), Color.WHITE, true, (double)var13);
            bl__626c.c.a(1.0F);
            if (this.s.l()) {
               this.a(var2, var24, var29.a, var29.b - 2.0F);
            }

            var2.pose().popMatrix();
         }
      }

      if (this.r.l()) {
         for (db__6462 var23 : this.z) {
            var2.pose().pushMatrix();
            bh__6268 var25 = var23.f();
            String var27 = "§aShared§f | " + var23.a();
            var27 = var27 + "§f | §c" + Math.round(var23.b()) + (var23.d() > 0.0 ? "+" + Math.round(var23.d()) : "") + "HP";
            float var30 = this.t.p();
            float var31 = bl__626c.c.a(var27, (double)var30);
            double var33 = var23.c() <= 0.0 ? 20.0 : var23.c();
            double var11 = 1.0 - var23.b() / var33;
            double var37 = bl__626c.c.a(true, (double)var30);
            this.A.add(new Vector4f(var25.a - var31 / 2.0F - 2.0F, var25.b - 2.0F, var25.a + var31 / 2.0F + 2.0F, (float)((double)var25.b + var37)));
            dK__644b.c(var2, var25.a - var31 / 2.0F - 2.0F, var25.b - 2.0F, var25.a + var31 / 2.0F + 2.0F, (float)((double)var25.b + var37), w);
            dK__644b.c(
               var2,
               var25.a - var31 / 2.0F - 2.0F,
               var25.b - 2.0F,
               (float)((double)(var25.a + var31 / 2.0F + 2.0F) - (double)(var31 + 4.0F) * var11),
               (float)((double)var25.b + var37),
               x
            );
            bl__626c.c.a(0.8F);
            bl__626c.c.a(var2, var27, (double)(var25.a - var31 / 2.0F), (double)(var25.b - 1.0F), Color.WHITE, true, (double)var30);
            bl__626c.c.a(1.0F);
            var2.pose().popMatrix();
         }
      }
   }

   private static Color a(float var0, float var1) {
      float var2 = var1 <= 0.0F ? 20.0F : var1;
      float var3 = var0 / var2;
      var3 = Mth.clamp(var3, 0.0F, 1.0F);
      int var4;
      int var5;
      if (var3 >= 0.5F) {
         float var6 = (var3 - 0.5F) / 0.5F;
         var4 = (int)(255.0F * (1.0F - var6));
         var5 = 255;
      } else {
         float var8 = var3 / 0.5F;
         var4 = 255;
         var5 = (int)(255.0F * var8);
      }

      return new Color(Mth.clamp(var4, 0, 255), Mth.clamp(var5, 0, 255), 0);
   }

   private void b(float var1) {
      this.y.clear();
      this.z.clear();

      for (Entity var3 : b.level.entitiesForRendering()) {
         if (var3 instanceof Player && !var3.getName().getString().startsWith("CIT-")) {
            double var4 = cc__6363.a(var1, var3.xo, var3.getX());
            double var6 = cc__6363.a(var1, var3.yo, var3.getY()) + (double)var3.getBbHeight() + 0.5;
            double var8 = cc__6363.a(var1, var3.zo, var3.getZ());
            bh__6268 var10 = dw__6477.a(var4, var6, var8, var1);
            if (a(var10)) {
               var10.b(var10.d() - 2.0F);
               this.y.put(var3, var10);
            }
         }
      }

      if (this.r.l()) {
         Map var13 = de__6465.a();

         for (cR__6352 var15 : (Iterable<cR__6352>)var13.values()) {
            double var5 = var15.b();
            double var7 = var15.c() + (double)b.player.getBbHeight() + 0.5;
            double var9 = var15.d();
            bh__6268 var11 = dw__6477.a(var5, var7, var9, var1);
            if (a(var11)) {
               var11.b(var11.d() - 2.0F);
               String var12 = var15.a();
               this.z.add(new db__6462(var12, var15.e(), var15.f(), var15.g(), new Vec3(var5, var7, var9), var11));
            }
         }
      }
   }

   private Boolean s() {
      return this.o.l();
   }

   private Boolean t() {
      return this.o.l();
   }
}

