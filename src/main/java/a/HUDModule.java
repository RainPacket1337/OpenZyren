package a;

import com.mojang.blaze3d.platform.InputConstants.Type;
import java.awt.Color;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.PlayerFaceRenderer;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.network.protocol.game.ClientboundSetScorePacket;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector4f;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "HUD",
   c = "Displays information on your screen",
   d = ModuleCategory.RENDER
)
public class HUDModule extends Module {
   public static final int m = -15634482;
   public static final int o = -1876679644;
   public static final int p = new Color(0, 0, 0, 40).getRGB();
   private static final SimpleDateFormat q = new SimpleDateFormat("HH:mm:ss");
   public cl__636c r = cI__6349.a(this, "Water Mark").a(true).a().c();
   public cm__636d s = cI__6349.a(this, "Watermark Size").a(this.r::l).a(0.4F).d(0.01F).b(0.1F).c(1.0F).a().d();
   public cl__636c t = cI__6349.a(this, "Module Toggle Sound").a(true).a().c();
   public cl__636c u = cI__6349.a(this, "Notification").a(true).a().c();
   public cl__636c v = cI__6349.a(this, "Array List").a(true).a().c();
   public cl__636c w = cI__6349.a(this, "Pretty Module Name").a(HUDModule::b).a(this.v::l).a(false).a().c();
   public cl__636c x = cI__6349.a(this, "Hide Render Modules").a(HUDModule::a).a(this.v::l).a(false).a().c();
   public cl__636c y = cI__6349.a(this, "Rainbow").a(true).a(this.v::l).a().c();
   public cm__636d z = cI__6349.a(this, "Rainbow Speed").a(this.v::l).b(1.0F).c(20.0F).a(10.0F).d(0.1F).a().d();
   public cm__636d A = cI__6349.a(this, "Rainbow Offset").a(this.v::l).b(1.0F).c(20.0F).a(10.0F).d(0.1F).a().d();
   public ck__636b B = cI__6349.a(this, "ArrayList Direction").a(this.v::l).a(0).a("Right", "Left").a().f();
   public cm__636d C = cI__6349.a(this, "X Offset").a(this.v::l).b(-100.0F).c(100.0F).a(1.0F).d(1.0F).a().d();
   public cm__636d D = cI__6349.a(this, "Y Offset").a(this.v::l).b(1.0F).c(100.0F).a(1.0F).d(1.0F).a().d();
   public cm__636d E = cI__6349.a(this, "ArrayList Size").a(this.v::l).a(0.4F).d(0.01F).b(0.1F).c(1.0F).a().d();
   public cl__636c F = cI__6349.a(this, "Target HUD").a(true).a().c();
   public cl__636c G = cI__6349.a(this, "Target HUD Scoreboard Health").a(this.F::l).a(true).a().c();
   public cm__636d H = cI__6349.a(this, "Target HUD X").a(this.F::l).b(0.0F).c(600.0F).a(6.0F).d(1.0F).a().d();
   public cm__636d I = cI__6349.a(this, "Target HUD Y").a(this.F::l).b(0.0F).c(600.0F).a(40.0F).d(1.0F).a().d();
   public cl__636c J = cI__6349.a(this, "Key Binds").a(true).a().c();
   public cm__636d K = cI__6349.a(this, "Key Binds Opacity").a(this.J::l).b(0.0F).c(255.0F).a(90.0F).d(1.0F).a().d();
   public cm__636d L = cI__6349.a(this, "Key Binds X").a(this.J::l).b(0.0F).c(600.0F).a(6.0F).d(1.0F).a().d();
   public cm__636d M = cI__6349.a(this, "Key Binds Y").a(this.J::l).b(0.0F).c(600.0F).a(96.0F).d(1.0F).a().d();
   List<Module> N;
   float O;
   float P;
   List<Vector4f> Q = new ArrayList<>();
   private final Map<String, Integer> R = new HashMap<>();
   private LivingEntity S;
   private long T;
   private final bJ__624a U = new bJ__624a(0.0F, 0.0F, 0.45F);
   private final bJ__624a V = new bJ__624a(0.0F, 0.0F, 0.5F);
   private final bJ__624a W = new bJ__624a(0.0F, 0.0F, 0.2F);
   private LivingEntity X;
   private int Y;
   private long Z;
   private final List<b7> aa = new ArrayList<>();

   public String a(Module var1) {
      String var2 = this.w.l() ? var1.i() : var1.b();
      return var2 + (var1.k() == null ? "" : " §7" + var1.k());
   }

   @b
   public void a(dz__647a var1) {
      if (this.u.l()) {
         NavenClient.b().k().a(var1);
      }
   }

   @b
   public void a(V__56 var1) {
      if (this.F.l() && this.G.l()) {
         if (var1.c() == n__6e.RECEIVE && b.player != null) {
            if (var1.e() instanceof ClientboundSetScorePacket var3) {
               String var4 = var3.objectiveName();
               if ("belowHealth".equals(var4) || "health".equals(var4)) {
                  if (!var3.owner().equals(b.player.getScoreboardName())) {
                     this.R.put(var3.owner(), var3.score());
                  }
               }
            }
         }
      }
   }

   @b
   public void a(dD__6444 var1) {
      boolean var2 = var1.b() == n__6e.BLUR || var1.b() == n__6e.SHADOW || var1.b() == n__6e.GLOW;
      if (this.u.l() && var2) {
         NavenClient.b().k().a(var1);
      }

      if (var2) {
         for (Vector4f var5 : this.Q) {
            if (var5.z() > 0.0F && var5.w() > 0.0F) {
               dK__644b.a(var1.a(), var5.x(), var5.y(), var5.x() + var5.z(), var5.y() + var5.w(), 1073741824);
            }
         }

         if (this.r.l() && this.O > 0.0F && this.P > 0.0F) {
            dK__644b.b(var1.a(), 5.0F, 5.0F, this.O, this.P + 8.0F, 5.0F, Integer.MIN_VALUE);
         }

         if (this.F.l() && this.U.c > 1.0F) {
            dK__644b.b(var1.a(), this.H.p(), this.I.p(), 120.0F, 46.0F, 5.0F, Integer.MIN_VALUE);
         }
      }
   }

   @b
   public void b(dz__647a var1) {
      GuiGraphics var2 = var1.b();
      bK__624b var3 = bl__626c.a;
      if (this.r.l()) {
         String var4 = "Zyren | " + M__4d.a() + " | Huty | " + b.getFps() + " FPS | " + q.format(new Date());
         this.O = var3.a(var4, (double)this.s.p()) + 14.0F;
         this.P = (float)var3.a(true, (double)this.s.p());
         cu__6375.a(false);
         dK__644b.b(var2, 5.0F, 5.0F, this.O, this.P + 8.0F, 5.0F, Integer.MIN_VALUE);
         cu__6375.b(true);
         dK__644b.c(var2, 5.0F, 5.0F, 9.0F + this.O, 8.0F, -15634482);
         dK__644b.c(var2, 5.0F, 8.0F, 9.0F + this.O, 16.0F + this.P, -1876679644);
         cu__6375.a();
         var3.a(var2, var4, 12.0, 10.0, Color.WHITE, true, (double)this.s.p());
      }

      this.Q.clear();
      if (this.v.l()) {
         ModuleManager var22 = NavenClient.b().h();
         if (c || this.N == null) {
            this.N = new ArrayList<>(var22.c());
            if (this.x.l()) {
               this.N.removeIf(HUDModule::b);
            }

            this.N.sort((left, right) -> this.a(var3, left, right));
         }

         float var5 = this.N.isEmpty() ? 0.0F : var3.a(this.a(this.N.get(0)), (double)this.E.p());
         float var6 = this.B.b("Right") ? (float)b.getWindow().getGuiScaledWidth() - var5 - 6.0F + this.C.p() : 3.0F + this.C.p();
         float var7 = this.D.p();
         float var8 = 0.0F;
         double var9 = var3.a(true, (double)this.E.p());

         for (Module var12 : this.N) {
            bJ__624a var13 = var12.h();
            var13.a = var12.m() ? 100.0F : 0.0F;
            var13.a(true);
            if (var13.c > 0.0F) {
               String var14 = this.a(var12);
               float var15 = var3.a(var14, (double)this.E.p());
               float var16 = -var15 * (1.0F - var13.c / 100.0F);
               float var17 = var5 - var15 * (var13.c / 100.0F);
               float var18 = this.B.b("Left") ? var16 : var17;
               dK__644b.e(var2, var6 + var18, var7 + var8 + 2.0F, var15 + 3.0F, (float)((double)(var13.c / 100.0F) * var9), p);
               this.Q.add(new Vector4f(var6 + var18, var7 + var8 + 2.0F, var15 + 3.0F, (float)((double)(var13.c / 100.0F) * var9)));
               int var19 = -7700993;
               if (this.y.l()) {
                  float var20 = (21.0F - this.z.p()) * 1000.0F;
                  float var21 = (float)((System.currentTimeMillis() + (long)(-var8 * this.A.p())) % (long)var20) / var20;
                  var19 = Color.HSBtoRGB(0.66F + 0.12F * var21, 0.55F, 1.0F);
               }

               float var23 = var13.c / 100.0F;
               var3.a(var23);
               var3.a(var2, var14, (double)(var6 + var18 + 1.5F), (double)(var7 + var8 + 1.0F), new Color(var19), true, (double)this.E.p());
               var8 += (float)((double)(var13.c / 100.0F) * var9);
            }
         }

         var3.a(1.0F);
      }

      if (this.F.l()) {
         this.a(var2, var3);
      }

      if (this.J.l()) {
         this.b(var2, var3);
      }

      var3.a(1.0F);
   }

   private void a(GuiGraphics var1, bK__624b var2) {
      if (b.level != null && b.player != null) {
         this.c();
         LivingEntity var3 = null;
         if (b.screen instanceof ChatScreen) {
            var3 = b.player;
         } else if (KillAuraModule.r instanceof LivingEntity) {
            var3 = (LivingEntity)KillAuraModule.r;
         }

         long var4 = System.currentTimeMillis();
         if (var3 != null) {
            this.S = (LivingEntity)var3;
            this.T = var4;
         }

         boolean var6 = var3 != null || this.S != null && var4 - this.T < 300L;
         LivingEntity var7 = var3 != null ? var3 : this.S;
         this.U.a = var6 ? 100.0F : 0.0F;
         this.U.a(true);
         float var8 = this.U.c / 100.0F;
         if (var7 != null && !(var8 <= 0.01F)) {
            if (this.T == 0L) {
               this.T = var4;
            }

            float var9 = this.H.p();
            float var10 = this.I.p();
            float var11 = 120.0F;
            float var12 = 46.0F;
            dK__644b.b(var1, var9, var10, var11, var12, 5.0F, new Color(0, 0, 0, (int)(80.0F * var8)).getRGB());
            if (var7 != this.X) {
               this.X = (LivingEntity)var7;
               this.Y = ((LivingEntity)var7).hurtTime;
               this.Z = 0L;
            }

            if (((LivingEntity)var7).hurtTime > this.Y) {
               this.Z = var4;
            }

            this.Y = ((LivingEntity)var7).hurtTime;
            float var13 = 1.0F;
            float var14 = 0.0F;
            if (this.Z != 0L) {
               float var15 = (float)(var4 - this.Z) / 1500.0F;
               if (var15 >= 1.0F) {
                  this.Z = 0L;
               } else {
                  var13 = 0.7F + 0.3F * a(var15);
               }

               float var16 = (float)(var4 - this.Z) / 260.0F;
               if (this.Z != 0L && var16 < 1.0F) {
                  var14 = 1.0F - var16;
               }
            }

            float var35 = var13 * Math.max(0.7F, var8);
            float var36 = 30.0F * var35;
            float var17 = var9 + 4.0F + (30.0F - var36) / 2.0F;
            float var18 = var10 + 5.0F + (30.0F - var36) / 2.0F;
            PlayerSkin var19 = this.a((LivingEntity)var7);
            if (var19 != null) {
               PlayerFaceRenderer.draw(var1, var19, Math.round(var17), Math.round(var18), Math.max(1, Math.round(var36)));
            }

            String var20 = var7 == b.player ? NameProtectModule.d(var7.getName().getString()) : var7.getName().getString();
            var2.a(var8);
            dO.a(var2, var1, var20, (double)var9 + 38.0, (double)var10 + 5.0, Color.WHITE, true, 0.38F);
            float var21 = Math.min(var7.getMaxHealth(), 20.0F);
            float var22 = Math.min(var7.getHealth(), 20.0F);
            float var23 = var21 > 0.0F ? Math.max(0.0F, Math.min(1.0F, var22 / var21)) : 0.0F;
            this.V.a = var23 * 100.0F;
            this.W.a = var23 * 100.0F;
            this.V.a(true);
            this.W.a(true);
            float var24 = var9 + 38.0F;
            float var25 = var10 + 22.0F;
            float var26 = var11 - 44.0F;
            float var27 = 5.0F;
            dK__644b.b(var1, var24, var25, var26, var27, 2.5F, new Color(0, 0, 0, (int)(110.0F * var8)).getRGB());
            dK__644b.b(var1, var24, var25, var26 * (this.W.c / 100.0F), var27, 2.5F, new Color(99, 99, 99, (int)(120.0F * var8)).getRGB());
            dK__644b.b(var1, var24, var25, var26 * (this.V.c / 100.0F), var27, 2.5F, new Color(0, 140, 255, (int)(255.0F * var8)).getRGB());
            var2.a(1.0F);
            int var28 = (int)(var9 + 38.0F);
            int var29 = (int)(var10 + 29.0F);

            for (EquipmentSlot var33 : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
               ItemStack var34 = var7.getItemBySlot(var33);
               if (var34 != null && !var34.isEmpty()) {
                  dO.a(var1, var34, var28, var29);
                  var28 += 16;
               }
            }

            if (var14 > 0.0F) {
               dK__644b.b(var1, var9, var10, var11, var12, 5.0F, new Color(255, 45, 45, (int)(110.0F * var14 * var8)).getRGB());
            }
         }
      } else {
         this.U.a = 0.0F;
         this.U.a(true);
      }
   }

   private static float a(float var0) {
      if (var0 <= 0.0F) {
         return 0.0F;
      } else if (var0 >= 1.0F) {
         return 1.0F;
      } else {
         double var1 = Math.PI * 2.0 / 3.0;
         return (float)(Math.pow(2.0, -10.0 * (double)var0) * Math.sin(((double)var0 * 10.0 - 0.75) * var1) + 1.0);
      }
   }

   private PlayerSkin a(LivingEntity var1) {
      try {
         if (b.getConnection() == null) {
            return null;
         } else {
            PlayerInfo var2 = b.getConnection().getPlayerInfo(var1.getUUID());
            return var2 != null ? var2.getSkin() : null;
         }
      } catch (Exception var3) {
         return null;
      }
   }

   private void c() {
      if (!this.R.isEmpty() && b.level != null) {
         for (AbstractClientPlayer var2 : b.level.players()) {
            Integer var3 = this.R.get(var2.getScoreboardName());
            if (var3 != null) {
               float var4 = Math.max(1.0F, (float)var3.intValue());
               if (Math.abs(var2.getHealth() - var4) > 0.01F) {
                  var2.setHealth(var4);
               }
            }
         }
      }
   }

   private void b(GuiGraphics var1, bK__624b var2) {
      if (b.player == null) {
         this.aa.clear();
      } else {
         ArrayList var3 = new ArrayList();

         for (Module var5 : NavenClient.b().h().c()) {
            if (var5.m() && var5.o() != 0 && !(var5 instanceof ClickGUIModule)) {
               var3.add(var5);
            }
         }

         for (Module var24 : (Iterable<Module>)var3) {
            boolean var6 = false;

            for (b7 var8 : this.aa) {
               if (var8.a == var24) {
                  var6 = true;
                  break;
               }
            }

            if (!var6) {
               b7 var27 = new b7(var24);
               var27.d.a = 100.0F;
               var27.d.c = 0.0F;
               this.aa.add(var27);
            }
         }

         this.aa.removeIf(candidate -> HUDModule.a(var3, candidate));
         if (!this.aa.isEmpty()) {
            float var23 = 0.4F;
            float var25 = (float)var2.a(true, (double)var23);
            float var26 = var25 + 8.0F;
            float var28 = var25 + 6.0F;
            float var29 = 2.0F;
            float var9 = 0.0F;

            for (b7 var11 : this.aa) {
               var11.d.a(true);
               var11.c = var11.a.i();
               var11.b = c(var11.a.o());
               float var12 = var2.a(var11.b, (double)var23) + 8.0F;
               if (var12 < var28) {
                  var12 = var28;
               }

               float var13 = var12 + 3.0F + var2.a(var11.c, (double)var23) + 10.0F;
               if (var13 > var9) {
                  var9 = var13;
               }
            }

            float var30 = var2.a("Hotkeys", (double)var23) + 10.0F;
            float var31 = Math.max(var30, var9);
            float var32 = this.L.p();
            float var33 = this.M.p();
            float var14 = this.K.p();
            dK__644b.b(var1, var32, var33, var31, var26, 4.5F, new Color(0, 0, 0, (int)var14).getRGB());
            var2.a(1.0F);
            var2.a(var1, "Hotkeys", (double)var32 + 5.0, (double)var33 + (double)(var26 - var25) / 2.0, Color.WHITE, true, (double)var23);
            float var15 = var33 + var26 + 3.0F;

            for (b7 var17 : this.aa) {
               float var18 = var17.d.c / 100.0F;
               if (!(var18 <= 0.01F)) {
                  int var19 = new Color(0, 0, 0, (int)(var14 * var18)).getRGB();
                  float var20 = var2.a(var17.b, (double)var23) + 8.0F;
                  if (var20 < var28) {
                     var20 = var28;
                  }

                  float var21 = var2.a(var17.c, (double)var23) + 10.0F;
                  dK__644b.b(var1, var32, var15, var20, var28, 4.5F, var19);
                  dK__644b.b(var1, var32 + var20 + 3.0F, var15, var21, var28, 4.5F, var19);
                  var2.a(var18);
                  var2.a(
                     var1,
                     var17.b,
                     (double)var32 + (double)(var20 - var2.a(var17.b, (double)var23)) / 2.0,
                     (double)var15 + (double)(var28 - var25) / 2.0,
                     Color.WHITE,
                     true,
                     (double)var23
                  );
                  var2.a(var1, var17.c, (double)(var32 + var20 + 8.0F), (double)var15 + (double)(var28 - var25) / 2.0, Color.WHITE, true, (double)var23);
                  var15 += (var28 + var29) * var18;
               }
            }

            var2.a(1.0F);
         }
      }
   }

   private static String c(int var0) {
      try {
         return var0 < 0 ? "M" + -var0 : Type.KEYSYM.getOrCreate(var0).getDisplayName().getString().toUpperCase(Locale.ROOT);
      } catch (Exception var2) {
         return "?";
      }
   }

   private static boolean a(List var0, b7 var1) {
      if (var0.contains(var1.a)) {
         return false;
      } else {
         var1.d.a = 0.0F;
         var1.d.a(true);
         return var1.d.c <= 0.5F;
      }
   }

   private int a(bK__624b var1, Module var2, Module var3) {
      float var4 = var1.a(this.a(var2), (double)this.E.p());
      float var5 = var1.a(this.a(var3), (double)this.E.p());
      return Float.compare(var5, var4);
   }

   private static boolean b(Module var0) {
      return var0.l() == ModuleCategory.RENDER;
   }

   private static void a(ci__6369 var0) {
      Module.c = true;
   }

   private static void b(ci__6369 var0) {
      Module.c = true;
   }
}


