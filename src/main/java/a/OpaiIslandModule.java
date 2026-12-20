package a;

import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "OpaiIsland",
   c = "Glass Dynamic Island (Raven B4 visual)",
   d = ModuleCategory.RENDER
)
public class OpaiIslandModule extends Module {
   private static final int m = -1641205705;
   private static final int o = -1;
   private static final int p = -1;
   private static final int q = -1777178;
   private static final int r = -4471809;
   private static final int s = -5635841;
   private static final int t = -11141291;
   private static final int u = -43691;
   private static final int v = -8337392;
   private static final int w = -3637976;
   private static final int x = -3523026;
   private static final int y = -938207722;
   private static final int z = -9935494;
   private static final int A = -13224901;
   private static final int B = -8027000;
   private static final int C = -9459457;
   private static final int D = -13355466;
   private static final int E = 1882469437;
   private static final int F = -933261488;
   private static final int G = -930131888;
   private static final int H = -936348269;
   private static final int I = -43691;
   private static final String[] J = new String[]{"Raven", "Rainbow", "Red", "Green", "Blue", "Yellow", "Pink", "Cyan", "White", "Custom"};
   private static final String[] K = new String[]{"Default", "Raven", "Rainbow", "Red", "Green", "Blue", "Yellow", "Pink", "Cyan", "White", "Custom"};
   private static final float L = 0.3F;
   private static final ResourceLocation M = ResourceLocation.fromNamespaceAndPath("naven", "textures/deepseek_logo.png");
   public cm__636d N = cI__6349.a(this, "Gui size").a(1.0F).d(0.1F).b(0.6F).c(2.0F).a().d();
   public cm__636d O = cI__6349.a(this, "X Offset").a(0.0F).d(1.0F).b(-400.0F).c(400.0F).a().d();
   public cm__636d P = cI__6349.a(this, "Y Offset").a(0.0F).d(1.0F).b(-100.0F).c(200.0F).a().d();
   public cm__636d Q = cI__6349.a(this, "Bg Opacity").a(72.0F).d(1.0F).b(0.0F).c(100.0F).a().d();
   public cm__636d R = cI__6349.a(this, "Glow").a(55.0F).d(1.0F).b(0.0F).c(100.0F).a().d();
   public cm__636d S = cI__6349.a(this, "Display Time").a(1600.0F).d(100.0F).b(500.0F).c(5000.0F).a().d();
   public cl__636c T = cI__6349.a(this, "Text Shadow").a(true).a().c();
   public cl__636c U = cI__6349.a(this, "FPS Dynamic Color").a(true).a().c();
   public cl__636c V = cI__6349.a(this, "Scaffold Counter").a(true).a().c();
   public cl__636c W = cI__6349.a(this, "Bed Progress").a(true).a().c();
   public cl__636c X = cI__6349.a(this, "Bed Alert").a(true).a().c();
   public ck__636b Y = cI__6349.a(this, "Bar Theme").a(J).a().f();
   public cm__636d Z = cI__6349.a(this, "Custom Red").a(255.0F).d(1.0F).b(0.0F).c(255.0F).a().d();
   public cm__636d aa = cI__6349.a(this, "Custom Green").a(85.0F).d(1.0F).b(0.0F).c(255.0F).a().d();
   public cm__636d ab = cI__6349.a(this, "Custom Blue").a(85.0F).d(1.0F).b(0.0F).c(255.0F).a().d();
   public ck__636b ac = cI__6349.a(this, "Card Bar Theme").a(J).a(8).a().f();
   public cm__636d ad = cI__6349.a(this, "Card Bar R").a(255.0F).d(1.0F).b(0.0F).c(255.0F).a().d();
   public cm__636d ae = cI__6349.a(this, "Card Bar G").a(255.0F).d(1.0F).b(0.0F).c(255.0F).a().d();
   public cm__636d af = cI__6349.a(this, "Card Bar B").a(255.0F).d(1.0F).b(0.0F).c(255.0F).a().d();
   public cm__636d ag = cI__6349.a(this, "Card Bar Opacity").a(100.0F).d(1.0F).b(0.0F).c(100.0F).a().d();
   public cm__636d ah = cI__6349.a(this, "Card Bar BG Opacity").a(15.0F).d(1.0F).b(0.0F).c(100.0F).a().d();
   public cm__636d ai = cI__6349.a(this, "Bed Bar Opacity").a(100.0F).d(1.0F).b(0.0F).c(100.0F).a().d();
   public cm__636d aj = cI__6349.a(this, "Bed Bar BG Opacity").a(15.0F).d(1.0F).b(0.0F).c(100.0F).a().d();
   public ck__636b ak = cI__6349.a(this, "Raven Logo Theme").a(K).a().f();
   public cm__636d al = cI__6349.a(this, "Raven Logo R").a(187.0F).d(1.0F).b(0.0F).c(255.0F).a().d();
   public cm__636d am = cI__6349.a(this, "Raven Logo G").a(195.0F).d(1.0F).b(0.0F).c(255.0F).a().d();
   public cm__636d an = cI__6349.a(this, "Raven Logo B").a(255.0F).d(1.0F).b(0.0F).c(255.0F).a().d();
   private long ao = -1L;
   private String ap = "";
   private boolean aq = true;
   private final Map<String, Boolean> ar = new HashMap<>();
   private boolean as = false;
   private int at;
   private int au;
   private double av;
   private double aw;
   private long ax;
   private boolean ay;
   private float az;
   private float aA;
   private boolean aB;
   private long aC = -1L;
   private String aD = "";
   private int aE;
   private long aF;
   private static final long aG = 3000L;
   private static final long aH = 2000L;
   private final dn__646e aI = new dn__646e();
   private final dn__646e aJ = new dn__646e();
   private final dn__646e aK = new dn__646e();
   private static final float aL = 23.0F;
   private static final float aM = 36.0F;
   private static final float aN = 50.0F;
   private static final float aO = 48.0F;
   private static final float aP = 21.0F;
   private static final float aQ = 15.0F;
   private static final float aR = 8.5F;

   @Override
   public void e() {
      this.ar.clear();
      this.as = false;
      this.ao = -1L;
      this.au = 0;
      this.ay = false;
      this.az = 0.0F;
      this.aA = 0.0F;
      this.aB = false;
      this.aC = -1L;
      this.aF = 0L;
      this.aI.a();
      this.aJ.a();
      this.aK.a();
   }

   @Override
   public void f() {
      this.ar.clear();
      this.au = 0;
      this.ay = false;
      this.aI.a();
      this.aJ.a();
      this.aK.a();
   }

   @b
   public void a(dQ__6451 var1) {
      if (var1.a() == n__6e.PRE && b.player != null && b.level != null) {
         long var2 = System.currentTimeMillis();
         List var4 = NavenClient.b().h().c();
         if (!this.as) {
            for (Module var6 : (Iterable<Module>)var4) {
               if (!var6.b().equals("OpaiIsland")) {
                  this.ar.put(var6.b(), var6.m());
               }
            }

            this.as = true;
         } else {
            for (Module var10 : (Iterable<Module>)var4) {
               if (!var10.b().equals("OpaiIsland")) {
                  boolean var7 = var10.m();
                  Boolean var8 = this.ar.get(var10.b());
                  if (var8 == null) {
                     this.ar.put(var10.b(), var7);
                  } else if (var8 != var7) {
                     this.ar.put(var10.b(), var7);
                     this.ao = var2;
                     this.aq = var7;
                     this.ap = var10.b();
                  }
               }
            }
         }
      }
   }

   @b
   public void a(Q__51 var1) {
      String var2 = var1.c();
      if (var2 != null) {
         String var3 = var2.replaceAll("§.", "");
         if (var3.contains("[BED_ALERT]")) {
            int var4 = var3.indexOf("[BED_ALERT]");
            String var5 = var3.substring(var4 + "[BED_ALERT]".length()).trim();
            String[] var6 = var5.split("\\|");
            if (var6.length >= 2) {
               this.aD = var6[0].trim();

               try {
                  this.aE = Integer.parseInt(var6[1].trim());
               } catch (NumberFormatException var9) {
                  this.aE = 0;
               }

               this.aC = System.currentTimeMillis();
               long var7 = System.currentTimeMillis();
               if (var7 - this.aF > 2000L) {
                  this.aF = var7;
                  if (b.player != null) {
                     b.player.playSound(SoundEvents.ANVIL_LAND, 1.0F, 1.0F);
                  }
               }
            }
         }
      }
   }

   private int a(float var1, float var2, float var3) {
      var1 = (var1 % 360.0F + 360.0F) % 360.0F;
      float var4 = var3 * var2;
      float var5 = var4 * (1.0F - Math.abs(var1 / 60.0F % 2.0F - 1.0F));
      float var6 = var3 - var4;
      float var7;
      float var8;
      float var9;
      if (var1 < 60.0F) {
         var7 = var4;
         var8 = var5;
         var9 = 0.0F;
      } else if (var1 < 120.0F) {
         var7 = var5;
         var8 = var4;
         var9 = 0.0F;
      } else if (var1 < 180.0F) {
         var7 = 0.0F;
         var8 = var4;
         var9 = var5;
      } else if (var1 < 240.0F) {
         var7 = 0.0F;
         var8 = var5;
         var9 = var4;
      } else if (var1 < 300.0F) {
         var7 = var5;
         var8 = 0.0F;
         var9 = var4;
      } else {
         var7 = var4;
         var8 = 0.0F;
         var9 = var5;
      }

      int var10 = Math.max(0, Math.min(255, (int)((var7 + var6) * 255.0F)));
      int var11 = Math.max(0, Math.min(255, (int)((var8 + var6) * 255.0F)));
      int var12 = Math.max(0, Math.min(255, (int)((var9 + var6) * 255.0F)));
      return 0xFF000000 | var10 << 16 | var11 << 8 | var12;
   }

   private int a(int var1, int var2, int var3, int var4, long var5) {
      if (var1 == 0) {
         return -5635841;
      } else if (var1 == 1) {
         return this.a((float)(var5 % 3000L) / 3000.0F * 360.0F, 1.0F, 1.0F);
      } else if (var1 == 2) {
         return -48060;
      } else if (var1 == 3) {
         return -11751600;
      } else if (var1 == 4) {
         return -12285697;
      } else if (var1 == 5) {
         return -8892;
      } else if (var1 == 6) {
         return -39220;
      } else if (var1 == 7) {
         return -12263971;
      } else if (var1 == 8) {
         return -1;
      } else {
         int var7 = Math.max(0, Math.min(255, var2));
         int var8 = Math.max(0, Math.min(255, var3));
         int var9 = Math.max(0, Math.min(255, var4));
         return 0xFF000000 | var7 << 16 | var8 << 8 | var9;
      }
   }

   private int a(long var1) {
      int var3 = this.ak.n();
      if (var3 == 0) {
         return 0;
      } else if (var3 == 1) {
         return -5635841;
      } else if (var3 == 2) {
         return this.a((float)(var1 % 3000L) / 3000.0F * 360.0F, 1.0F, 1.0F);
      } else if (var3 == 3) {
         return -48060;
      } else if (var3 == 4) {
         return -11751600;
      } else if (var3 == 5) {
         return -12285697;
      } else if (var3 == 6) {
         return -8892;
      } else if (var3 == 7) {
         return -39220;
      } else if (var3 == 8) {
         return -12263971;
      } else if (var3 == 9) {
         return -1;
      } else {
         int var4 = Math.max(0, Math.min(255, (int)this.al.p()));
         int var5 = Math.max(0, Math.min(255, (int)this.am.p()));
         int var6 = Math.max(0, Math.min(255, (int)this.an.p()));
         return 0xFF000000 | var4 << 16 | var5 << 8 | var6;
      }
   }

   private int b(long var1) {
      return this.a(this.Y.n(), (int)this.Z.p(), (int)this.aa.p(), (int)this.ab.p(), var1);
   }

   private int c(long var1) {
      return this.a(this.ac.n(), (int)this.ad.p(), (int)this.ae.p(), (int)this.af.p(), var1);
   }

   private int a(int var1, float var2) {
      if (var2 < 0.0F) {
         var2 = 0.0F;
      }

      if (var2 > 1.0F) {
         var2 = 1.0F;
      }

      int var3 = (int)((float)(var1 >> 24 & 0xFF) * var2);
      return var3 << 24 | var1 & 16777215;
   }

   private boolean a(ItemStack var1) {
      if (var1 != null && var1.getItem() instanceof BlockItem && var1.getCount() > 0) {
         String var2 = BuiltInRegistries.BLOCK.getKey(((BlockItem)var1.getItem()).getBlock()).getPath().toLowerCase();
         return !var2.contains("snow_layer")
            && !var2.contains("torch")
            && !var2.contains("sign")
            && !var2.contains("door")
            && !var2.contains("ladder")
            && !var2.contains("button")
            && !var2.contains("lever")
            && !var2.contains("pressure_plate")
            && !var2.contains("rail")
            && !var2.contains("web")
            && !var2.contains("sapling")
            && !var2.contains("flower")
            && !var2.contains("mushroom")
            && !var2.contains("cactus")
            && !var2.contains("vine")
            && !var2.contains("tallgrass")
            && !var2.contains("deadbush")
            && !var2.contains("waterlily")
            && !var2.contains("carpet")
            && !var2.contains("banner")
            && !var2.contains("skull")
            && !var2.contains("pot")
            && !var2.contains("bed")
            && !var2.contains("chest")
            && !var2.contains("furnace")
            && !var2.contains("crafting_table")
            && !var2.contains("anvil")
            && !var2.contains("brewing_stand")
            && !var2.contains("enchanting_table")
            && !var2.contains("jukebox")
            && !var2.contains("noteblock")
            && !var2.contains("dispenser")
            && !var2.contains("dropper")
            && !var2.contains("hopper")
            && !var2.contains("piston")
            && !var2.contains("tnt")
            && !var2.contains("slab")
            && !var2.contains("stairs")
            && !var2.contains("fence")
            && !var2.contains("pane")
            && !var2.contains("iron_bars")
            && !var2.contains("glass_pane")
            && !var2.contains("cobblestone_wall")
            && !var2.contains("fence_gate")
            && !var2.contains("trapdoor");
      } else {
         return false;
      }
   }

   private int c() {
      int var1 = 0;

      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = b.player.getInventory().getItem(var2);
         if (this.a(var3)) {
            var1 += var3.getCount();
         }
      }

      return var1;
   }

   private boolean q() {
      ScaffoldModule var1 = (ScaffoldModule)NavenClient.b().h().a(ScaffoldModule.class);
      return var1 != null && var1.m();
   }

   private void r() {
      if (b.player == null) {
         this.ay = false;
      } else {
         double var1 = b.player.getX();
         double var3 = b.player.getZ();
         long var5 = System.currentTimeMillis();
         if (!this.ay) {
            this.av = var1;
            this.aw = var3;
            this.ax = var5;
            this.ay = true;
         } else {
            long var7 = var5 - this.ax;
            if (var7 >= 100L) {
               double var9 = var1 - this.av;
               double var11 = var3 - this.aw;
               double var13 = Math.sqrt(var9 * var9 + var11 * var11);
               double var15 = var13 / ((double)var7 / 1000.0);
               if (var15 < 30.0) {
                  this.az = this.az * 0.6F + (float)var15 * 0.4F;
               }

               this.av = var1;
               this.aw = var3;
               this.ax = var5;
            }
         }
      }
   }

   private void a(GuiGraphics var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      dK__644b.b(var1, var2, var3, var4, var5, var6, var7);
   }

   private void a(GuiGraphics var1, float var2, float var3, float var4, float var5, int var6) {
      dK__644b.c(var1, var2, var3, var4, var5, var6);
   }

   private void b(GuiGraphics var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      float var8 = var4 - var2;
      float var9 = var5 - var3;
      float var10 = (float)Math.sqrt((double)(var8 * var8 + var9 * var9));
      if (!(var10 < 0.001F)) {
         int var11 = Math.max(1, (int)(var10 / Math.max(0.5F, var6 * 0.5F)));

         for (int var12 = 0; var12 <= var11; var12++) {
            float var13 = (float)var12 / (float)var11;
            float var14 = var2 + var8 * var13;
            float var15 = var3 + var9 * var13;
            this.a(var1, var14 - var6 / 2.0F, var15 - var6 / 2.0F, var14 + var6 / 2.0F, var15 + var6 / 2.0F, var7);
         }
      }
   }

   private void a(GuiGraphics var1, float var2, float var3, float var4, int var5) {
      this.a(var1, var2 - var4, var3 - var4, var4 * 2.0F, var4 * 2.0F, var4, var5);
   }

   private float a(String var1, float var2) {
      return (float)bl__626c.b.a(var1, this.T.l(), (double)(0.3F * var2));
   }

   private float a(GuiGraphics var1, String var2, float var3, float var4, float var5, int var6) {
      return (float)bl__626c.b.a(var1, var2, (double)var3, (double)var4, new Color(var6, true), this.T.l(), (double)(0.3F * var5));
   }

   private void b(GuiGraphics var1, float var2, float var3, float var4, float var5, int var6) {
      float var7 = var4 * 0.5F;
      float var8 = var3 - var7;
      float var9 = var3 + var7;
      float var10 = var2 - var7 * 0.9F;
      float var11 = var2 + var7 * 0.9F;
      float var12 = var3 - var7 * 0.5F;
      float var13 = var3 + var7 * 0.5F;
      this.b(var1, var2, var8, var11, var12, var5, var6);
      this.b(var1, var11, var12, var2, var3, var5, var6);
      this.b(var1, var2, var3, var10, var12, var5, var6);
      this.b(var1, var10, var12, var2, var8, var5, var6);
      this.b(var1, var10, var12, var10, var13, var5, var6);
      this.b(var1, var10, var13, var2, var9, var5, var6);
      this.b(var1, var2, var9, var11, var13, var5, var6);
      this.b(var1, var11, var13, var11, var12, var5, var6);
      this.b(var1, var2, var3, var2, var9, var5, var6);
   }

   private void b(GuiGraphics var1, float var2, float var3, float var4, int var5) {
      float var6 = var4 / 24.0F;
      this.a(var1, var2 + 0.0F * var6, var3 + 4.0F * var6, 3.0F * var6, 14.0F * var6, 1.2F * var6, var5);
      this.a(var1, var2 + 3.0F * var6, var3 + 11.0F * var6, 21.0F * var6, 4.0F * var6, 1.2F * var6, var5);
      this.a(var1, var2 + 6.0F * var6, var3 + 6.0F * var6, 10.0F * var6, 5.0F * var6, 1.2F * var6, var5);
   }

   private void a(GuiGraphics var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float[] var8 = new float[]{8.0F, 6.0F, 4.0F, 2.0F};
      float[] var9 = new float[]{0.04F, 0.07F, 0.1F, 0.15F};

      for (int var10 = 0; var10 < var8.length; var10++) {
         float var11 = var8[var10];
         int var12 = (int)(var9[var10] * var7 * 255.0F);
         if (var12 > 0) {
            this.a(var1, var2 - var11, var3 - var11, var4 + 2.0F * var11, var5 + 2.0F * var11, var6 + var11, var12 << 24 | 0);
         }
      }
   }

   private void a(GuiGraphics var1, float var2, float var3, float var4, int var5, int var6, int var7) {
      this.a(var1, var2 + 5.0F, var3 + 10.0F, 26.0F, 16.0F, 8.0F, var5);
      this.a(var1, var2 + 6.0F, var3 + 11.0F, 24.0F, 14.0F, 7.0F, var6);
      float var8 = 8.0F + 3.5F * var4;
      float var9 = var2 + 8.5F + 8.5F * var4;
      float var10 = var3 + 13.5F - 1.25F * var4;
      this.a(var1, var9, var10, var8, var8, var8 / 2.0F, var7);
   }

   private void a(GuiGraphics var1, float var2, float var3, int var4, int var5, int var6) {
      this.a(var1, var2 + 7.0F, var3 + 8.0F, 24.0F, 24.0F, 7.0F, var4);
      if (var6 == 0) {
         this.b(var1, var2 + 13.0F, var3 + 20.0F, var2 + 18.0F, var3 + 25.0F, 2.0F, var5);
         this.b(var1, var2 + 18.0F, var3 + 25.0F, var2 + 26.0F, var3 + 14.0F, 2.0F, var5);
      } else if (var6 == 1) {
         this.b(var1, var2 + 19.0F, var3 + 13.0F, var2 + 19.0F, var3 + 22.0F, 2.0F, var5);
         this.a(var1, var2 + 19.0F, var3 + 26.0F, 1.2F, var5);
      } else {
         this.b(var1, var2 + 19.0F, var3 + 16.0F, var2 + 19.0F, var3 + 26.0F, 2.0F, var5);
         this.a(var1, var2 + 19.0F, var3 + 13.0F, 1.2F, var5);
      }
   }

   private void c(GuiGraphics var1, float var2, float var3, float var4, int var5) {
      float var6 = var4 * 0.32F;
      this.a(var1, var2 + var4 / 2.0F, var3 + var4 * 0.35F, var6, var5);
      this.a(var1, var2 + var4 * 0.15F, var3 + var4 * 0.68F, var4 * 0.7F, var4 * 0.27F, var4 * 0.15F, var5);
   }

   @b
   public void a(dz__647a var1) {
      try {
         GuiGraphics var2 = var1.b();
         float var3 = this.N.p();
         boolean var4 = this.T.l();
         float var5 = this.S.p();
         long var6 = System.currentTimeMillis();
         boolean var8 = this.V.l() && this.q();
         if (var8) {
            this.r();
            this.at = this.c();
            if (this.au == 0) {
               this.au = this.at;
            } else if (this.at > this.au) {
               this.au = this.at;
            }
         } else {
            this.az = 0.0F;
            this.ay = false;
            this.at = 0;
            this.au = 0;
         }

         this.aB = false;
         this.aA = 0.0F;
         float var9 = 0.0F;
         if (this.X.l() && this.aC != -1L) {
            long var10 = var6 - this.aC;
            if (var10 < 3000L) {
               var9 = 1.0F;
            } else {
               this.aC = -1L;
            }
         }

         float var91 = 0.0F;
         if (this.ao != -1L) {
            if ((float)(var6 - this.ao) < var5) {
               var91 = 1.0F;
            } else {
               this.ao = -1L;
            }
         }

         byte var11 = 0;
         if (var9 > 0.0F) {
            var11 = 1;
         } else if (var8) {
            var11 = 2;
         } else if (this.aB) {
            var11 = 3;
         } else if (var91 > 0.0F) {
            var11 = 4;
         }

         float var12 = 8.0F * var3;
         float var13 = 24.0F * var3;
         float var14 = 18.0F * var3;
         float var15 = 12.0F * var3;
         float var16 = 4.0F * var3;
         float var17 = 8.0F * var3;
         float var18 = 1.0F;
         float var19 = 1.05F;
         float var20 = 0.95F;
         float var21 = 1.0F;
         float var22 = 0.95F;
         float var23 = 0.9F;
         int var24 = this.a(var6);
         String var25 = "60";
         int var26 = -8337392;

         try {
            int var27 = b.getFps();
            var25 = String.valueOf(var27);
            if (this.U.l()) {
               if (var27 < 30) {
                  var26 = -3523026;
               } else if (var27 < 60) {
                  var26 = -3637976;
               } else {
                  var26 = -8337392;
               }
            } else {
               var26 = -1777178;
            }
         } catch (Throwable var89) {
         }

         float var92 = this.a(var25, var18);
         float var28 = this.a("FPS:", var18);
         String var29 = b.player == null ? "Player" : b.player.getGameProfile().name();
         float var30 = 0.0F;
         var30 += var14 + var16;
         var30 += this.a("ccbulexNaven NextGen", var18);
         var30 += 5.0F * var3;
         var30 += this.a(var29, var18);
         var30 += 5.0F * var3;
         var30 += var28 + var16;
         var30 += var92;
         float var31 = var17 + var30 + var17;
         String var32 = "Scaffold Toggled";
         String var33 = String.format("%.2f", this.az);
         String var34 = this.at + " blocks left - " + var33 + " block/s";
         float var35 = this.a(var32, var19);
         float var36 = this.a(var34, var20);
         float var37 = Math.max(var35, var36);
         float var38 = 36.0F * var3 + var37 + 8.0F * var3;
         String var39 = "Breaking Bed";
         String var40 = "Break Progress: ";
         String var41 = (int)(this.aA * 100.0F) + "%";
         String var42 = var40 + var41;
         float var43 = Math.max(this.a(var39, var22), this.a(var42, var23));
         float var44 = 28.0F * var3 + var43;
         String var45 = "Module Toggled";
         String var46 = this.ap + " has been ";
         String var47 = this.aq ? "Enabled" : "Disabled";
         String var48 = var46 + var47;
         float var49 = this.a(var45, var19);
         float var50 = this.a(var48, var20);
         float var51 = Math.max(var49, var50);
         float var52 = 80.0F * var3 + var51;
         String var53 = "Bed Alert!";
         String var54 = this.aD + " is " + this.aE + " blocks away";
         float var55 = Math.max(this.a(var53, var19), this.a(var54, var20));
         float var56 = 28.0F * var3 + var55;
         float var57;
         float var58;
         float var59;
         switch (var11) {
            case 1:
               var57 = var56;
               var58 = 36.0F * var3;
               var59 = 15.0F * var3;
               break;
            case 2:
               var57 = var38;
               var58 = 50.0F * var3;
               var59 = 15.0F * var3;
               break;
            case 3:
               var57 = var44;
               var58 = 48.0F * var3;
               var59 = 15.0F * var3;
               break;
            case 4:
               var57 = var52;
               var58 = 36.0F * var3;
               var59 = 15.0F * var3;
               break;
            default:
               var57 = var31;
               var58 = 23.0F * var3;
               var59 = 21.0F * var3;
         }

         float var60 = 175.0F * var3;
         if (var57 < var60) {
            var57 = var60;
         }

         boolean var61 = var11 == 0;
         double var62 = var61 != (this.aJ.b == (double)(23.0F * var3)) ? (var61 ? 5.5 : 7.25) : 0.0;
         float var64 = this.aI.a(var57, var6, var62);
         float var65 = this.aJ.a(var58, var6, var62);
         float var66 = this.aK.a(var59, var6, var62);
         float var67 = var64;
         float var68 = var65;
         float var69 = var61 ? var65 / 2.0F : 8.5F * var3;
         float var70 = (float)b.getWindow().getGuiScaledWidth();
         float var71 = (var70 - var64) / 2.0F + this.O.p();
         float var72 = var66 + this.P.p();
         float var73 = this.R.p() / 100.0F;
         if (var73 > 0.01F) {
            float[][] var74 = new float[][]{{10.0F, 0.05F}, {7.0F, 0.09F}, {4.5F, 0.14F}, {2.5F, 0.2F}, {1.0F, 0.28F}};

            for (float[] var78 : var74) {
               float var79 = var78[0] * var3;
               int var80 = (int)(var78[1] * var73 * 255.0F);
               var80 = Math.max(0, Math.min(255, var80));
               this.a(var2, var71 - var79, var72 - var79, var67 + 2.0F * var79, var68 + 2.0F * var79, var69 + var79, var80 << 24 | 1315860);
            }
         }

         if (!var61) {
            this.a(var2, var71, var72, var67, var68, var69, 0.9F);
         }

         int var100 = Math.max(0, Math.min(255, (int)((double)this.Q.p() / 100.0 * 255.0)));
         int var101 = var100 << 24 | 2961463;
         this.a(var2, var71, var72, var67, var68, var69, var101);
         if (var11 == 1) {
            float var102 = var71 + 14.0F * var3;
            this.a(var2, var53, var102, var72 + 13.5F * var3, var19, -43691);
            this.a(var2, var54, var102, var72 + 24.75F * var3, var20, -1);
         } else if (var11 == 2) {
            float var103 = 28.0F * var3;
            float var107 = var71 + 4.0F * var3;
            float var117 = var72 + 5.0F * var3;
            this.a(var2, var107, var117, var103, var103, 7.0F * var3, -938207722);
            this.b(var2, var107 + var103 / 2.0F, var117 + var103 / 2.0F, var103 * 0.5F, 1.4F * var3, -4471809);
            float var120 = var71 + 36.0F * var3;
            this.a(var2, var32, var120, var72 + 13.0F * var3, var21, -4471809);
            String var125 = this.at + " blocks left - ";
            this.a(var2, var125, var120, var72 + 25.0F * var3, var20, -1);
            float var81 = this.a(var125, var20);
            this.a(var2, var33 + " block/s", var120 + var81, var72 + 25.0F * var3, var20, -11141291);
            float var82 = var71 + 4.0F * var3;
            float var83 = var67 - 8.0F * var3;
            float var84 = 8.0F * var3;
            float var85 = var72 + var68 - var84 - 5.0F * var3;
            this.a(var2, var82, var85, var83, var84, var84 / 2.0F, -13355466);
            float var86 = 0.0F;
            if (this.au > 0) {
               var86 = Math.min((float)this.at / (float)this.au, 1.0F);
            }

            if (var86 > 0.005F) {
               float var87 = var83 * var86;
               if (var87 < var84) {
                  var87 = var84;
               }

               int var88 = this.a(this.c(var6), this.ag.p() / 100.0F);
               this.a(var2, var82, var85, var87, var84, Math.min(var84 / 2.0F, var87 / 2.0F), var88);
            }
         } else if (var11 == 3) {
            float var104 = var71 + 14.0F * var3;
            this.a(var2, var39, var104, var72 + 12.0F * var3, var22, -4471809);
            this.a(var2, var40, var104, var72 + 24.0F * var3, var23, -1);
            float var108 = this.a(var40, var23);
            this.a(var2, var41, var104 + var108, var72 + 24.0F * var3, var23, -1);
            float var118 = var71 + 4.0F * var3;
            float var121 = var67 - 8.0F * var3;
            float var126 = 7.5F * var3;
            float var128 = var72 + var68 - var126 - 5.5F * var3;
            this.a(var2, var118, var128, var121, var126, var126 / 2.0F, 1882469437);
            if (this.aA > 0.005F) {
               float var130 = var121 * this.aA;
               if (var130 < var126) {
                  var130 = var126;
               }

               int var133 = this.a(this.b(var6), this.ai.p() / 100.0F);
               this.a(var2, var118, var128, var130, var126, Math.min(var126 / 2.0F, var130 / 2.0F), var133);
            }
         } else if (var11 == 4) {
            float var105 = this.aq ? 1.0F : 0.0F;
            int var109 = this.aq ? -4471809 : -9935494;
            int var119 = this.aq ? -4471809 : -13224901;
            this.a(var2, var71, var72, var105, var109, var119, -8027000);
            float var122 = var71 + (var67 - var51) / 2.0F;
            this.a(var2, var45, var122, var72 + 11.0F * var3, var19, -1);
            int var127 = this.aq ? -11141291 : -43691;
            this.a(var2, var46, var122, var72 + 22.0F * var3, var20, -1777178);
            float var129 = this.a(var46, var20);
            this.a(var2, var47, var122 + var129, var72 + 22.0F * var3, var20, var127);
         } else {
            float var106 = var72 + var68 / 2.0F;
            float var110 = var71 + var17;
            float var123 = var106 - var14 / 2.0F;
            var2.blit(M, (int)var110, (int)var123, 0, 0, (float)((int)var14), (float)((int)var14), 225.0F, 225.0F);
            if (var24 != 0) {
               int var131 = var24 & 16777215 | 1610612736;
               this.a(var2, var110, var123, var14, var14, var14 / 2.0F, var131);
            }

            var110 += var14 + var16;
            int var132 = var24 == 0 ? -4471809 : var24;
            this.a(var2, "ccbulexNaven NextGen", var110, var106 - 3.0F * var3, var18, var132);
            var110 += this.a("ccbulexNaven NextGen", var18);
            var110 += 5.0F * var3;
            this.a(var2, var29, var110, var106 - 3.0F * var3, var18, -1777178);
            var110 += this.a(var29, var18);
            var110 += 5.0F * var3;
            this.a(var2, "FPS:", var110, var106 - 3.0F * var3, var18, var26);
            var110 += var28 + var16;
            this.a(var2, var25, var110, var106 - 3.0F * var3, var18, var26);
         }
      } catch (Throwable var90) {
      }
   }
}

