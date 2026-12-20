package a;

import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.PlayerInfo;

public class dX__6458 {
   private static final Minecraft b = Minecraft.getInstance();
   private static final int c = new Color(150, 45, 45, 255).getRGB();
   private static final int d = new Color(50, 200, 50, 255).getRGB();
   private static final int e = -1;
   private final bJ__624a f;
   private final bJ__624a g;
   private final bJ__624a h;
   private final bJ__624a i;
   private final List<dV__6456> j = new ArrayList<>();
   private final Map<Module, Boolean> k = new HashMap<>();
   private boolean l;

   public dX__6458() {
      float[] var1 = this.f();
      this.f = new bJ__624a(var1[0], var1[0], 0.2F);
      this.g = new bJ__624a(var1[1], var1[1], 0.2F);
      this.h = new bJ__624a(0.0F, 0.0F, 0.9F);
      this.i = new bJ__624a(0.0F, 0.0F, 0.9F);
   }

   public void b(dV__6456 var1) {
      this.j.add(var1);
   }

   public void b() {
      this.k.clear();
      this.l = false;
   }

   private dV__6456 c() {
      dV__6456 var1 = null;
      int var2 = Integer.MIN_VALUE;

      for (dV__6456 var4 : this.j) {
         if (var4.c() && var4.b() > var2) {
            var2 = var4.b();
            var1 = var4;
         }
      }

      return var1;
   }

   private float[] d() {
      dV__6456 var1 = this.c();
      return var1 != null ? new float[]{var1.d(), var1.e()} : this.f();
   }

   public void b(GuiGraphics var1) {
      if (var1 != null && b.player != null && b.level != null) {
         float var2 = (float)b.getWindow().getGuiScaledWidth();
         float var3 = (float)b.getWindow().getGuiScaledHeight();
         float[] var4 = this.d();
         this.f.a = var4[0];
         this.g.a = var4[1];
         this.f.a(true);
         this.g.a(true);
         IslandModule var5 = IslandModule.c();
         float var6 = var5 != null ? var5.m.p() : 0.0F;
         float var7 = var5 != null ? var5.o.p() : 0.0F;
         float var8 = (var2 - this.f.c) / 2.0F + var6;
         float var9 = var3 * 0.05F + var7;
         this.h.a = var8;
         this.i.a = var9;
         this.h.b = 0.9F;
         this.i.b = 0.9F;
         this.h.a(true);
         this.i.a(true);
         dK__644b.b(var1, this.h.c, this.i.c, this.f.c, this.g.c, 10.0F, new Color(20, 20, 20, 160).getRGB());
         dV__6456 var10 = this.c();
         if (var10 != null) {
            var10.b(var1, this.h.c, this.i.c);
         } else {
            this.b(var1, this.h.c, this.i.c);
         }

         this.e();
      }
   }

   public void b(PoseStack var1) {
      if (var1 != null && b.player != null) {
         if (!(this.f.c <= 0.0F) && !(this.g.c <= 0.0F)) {
            dK__644b.b(var1, this.h.c, this.i.c, this.f.c, this.g.c, 10.0F, 1073741824);
         }
      }
   }

   private void e() {
      ModuleManager var1 = NavenClient.b().h();
      if (var1 != null) {
         List var2 = var1.c();
         if (!this.l) {
            for (Module var10 : (Iterable<Module>)var2) {
               this.k.put(var10, var10.m());
            }

            this.l = true;
         } else {
            for (Module var4 : (Iterable<Module>)var2) {
               if (!"Island".equalsIgnoreCase(var4.b())) {
                  Boolean var5 = this.k.get(var4);
                  boolean var6 = var4.m();
                  if (var5 == null) {
                     this.k.put(var4, var6);
                  } else if (var5 != var6) {
                     this.k.put(var4, var6);

                     for (dV__6456 var8 : this.j) {
                        if (var8 instanceof d0) {
                           ((d0)var8).b(var4);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private float[] f() {
      float var1 = 0.4F;
      String var2 = "Zyren";
      float var3 = bl__626c.a.a(var2, (double)var1);
      var3 += bl__626c.a.a(" · ", (double)var1);
      var3 += bl__626c.a.a(this.h(), (double)var1);
      var3 += bl__626c.a.a(" · ", (double)var1);
      var3 += bl__626c.a.a(this.j(), (double)var1);
      var3 += bl__626c.a.a(" to ", (double)var1);
      var3 += bl__626c.a.a(this.i(), (double)var1);
      var3 += bl__626c.a.a(" · ", (double)var1);
      var3 += bl__626c.a.a(this.g(), (double)var1);
      return new float[]{var3 + 40.0F, (float)bl__626c.a.a(false, (double)var1) + 10.0F};
   }

   private void b(GuiGraphics var1, float var2, float var3) {
      float var4 = 0.4F;
      float var5 = var3 + (this.g.c - (float)bl__626c.a.a(false, (double)var4)) / 2.0F;
      ArrayList var6 = new ArrayList();
      ArrayList var7 = new ArrayList();
      var6.add("Zyren");
      var7.add(c);
      var6.add(" · ");
      var7.add(-1);
      var6.add(this.h());
      var7.add(-1);
      var6.add(" · ");
      var7.add(-1);
      var6.add(this.j());
      var7.add(d);
      var6.add(" to ");
      var7.add(-1);
      var6.add(this.i());
      var7.add(-1);
      var6.add(" · ");
      var7.add(-1);
      var6.add(this.g());
      var7.add(-1);
      float var8 = 0.0F;

      for (String var10 : (Iterable<String>)var6) {
         var8 += bl__626c.a.a(var10, (double)var4);
      }

      float var12 = var2 + (this.f.c - var8) / 2.0F;

      for (int var13 = 0; var13 < var6.size(); var13++) {
         String var11 = (String)var6.get(var13);
         bl__626c.a.a(var1, var11, (double)var12, (double)var5, new Color((Integer)var7.get(var13), true), true, (double)var4);
         var12 += bl__626c.a.a(var11, (double)var4);
      }
   }

   private String g() {
      return b.getFps() + " FPS";
   }

   private String h() {
      return b.player == null ? "Player" : b.player.getGameProfile().name();
   }

   private String i() {
      try {
         if (b.getCurrentServer() != null) {
            String var1 = b.getCurrentServer().ip;
            if (var1 != null && !var1.isEmpty()) {
               return var1;
            }
         }
      } catch (Throwable var2) {
      }

      return "SinglePlayer";
   }

   private String j() {
      if (b.player != null && b.player.connection != null) {
         try {
            for (PlayerInfo var2 : b.player.connection.getOnlinePlayers()) {
               if (var2.getProfile().id().equals(b.player.getUUID())) {
                  int var3 = var2.getLatency();
                  return (var3 < 0 ? 0 : var3) + "ms";
               }
            }
         } catch (Throwable var4) {
         }

         return "0ms";
      } else {
         return "0ms";
      }
   }
}


