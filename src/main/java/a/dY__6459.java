package a;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.PlayerInfo;

public class dY__6459 implements dV__6456 {
   private static final Minecraft b = Minecraft.getInstance();
   private boolean c;
   private final bJ__624a d = new bJ__624a(0.0F, 0.0F, 0.3F);

   @Override
   public int b() {
      return 180;
   }

   @Override
   public boolean c() {
      IslandModule var1 = IslandModule.c();
      if (var1 != null && var1.m()) {
         boolean var2 = b.options != null && b.options.keyPlayerList.isDown();
         this.d.a = var2 ? 1.0F : 0.0F;
         this.d.a(true);
         if (this.d.c < 0.01F) {
            this.c = false;
            return false;
         } else {
            this.c = true;
            return true;
         }
      } else {
         this.c = false;
         return false;
      }
   }

   private List<PlayerInfo> a() {
      ArrayList<PlayerInfo> var1 = new ArrayList<>();
      if (b.player != null && b.player.connection != null) {
         var1.addAll(b.player.connection.getOnlinePlayers());
         var1.sort(Comparator.comparing(var0 -> var0.getProfile().name(), String::compareToIgnoreCase));
         return var1;
      } else {
         return var1;
      }
   }

   private int b(int var1) {
      if (var1 <= 20) {
         return 1;
      } else if (var1 <= 40) {
         return 2;
      } else {
         return var1 <= 60 ? 3 : 4;
      }
   }

   private float b(List<PlayerInfo> var1) {
      float var2 = 0.0F;

      for (PlayerInfo var4 : var1) {
         float var5 = bl__626c.a.a(var4.getProfile().name(), 0.4) + 34.0F;
         var2 = Math.max(var2, var5);
      }

      return Math.max(70.0F, var2);
   }

   @Override
   public void b(GuiGraphics var1, float var2, float var3) {
      if (this.c && b.player != null && b.player.connection != null) {
         List var4 = this.a();
         if (!var4.isEmpty()) {
            float var5 = this.d.c;
            int var6 = this.b(var4.size());
            int var7 = (var4.size() + var6 - 1) / var6;
            float var8 = 10.0F;
            float var9 = this.b(var4);
            float var10 = (float)bl__626c.a.a(true, 0.4);
            float var11 = var2 + var8;
            float var12 = var3 + var8;
            int var13 = (int)(255.0F * var5) << 24 | 16777215;

            for (int var14 = 0; var14 < var4.size(); var14++) {
               PlayerInfo var15 = (PlayerInfo)var4.get(var14);
               int var16 = var14 / var7;
               int var17 = var14 % var7;
               float var18 = var11 + (float)var16 * (var9 + 8.0F);
               float var19 = var12 + (float)var17 * (var10 + 2.0F);
               String var20 = var15.getProfile().name();
               if (var20.length() > 16) {
                  var20 = var20.substring(0, 16);
               }

               bl__626c.a.a(var1, var20, (double)var18, (double)var19, new Color(var13, true), true, 0.4);
               int var21 = var15.getLatency();
               String var22 = var21 + "ms";
               Color var23 = var21 < 0
                  ? new Color(120, 120, 120, (int)(255.0F * var5))
                  : (
                     var21 <= 80
                        ? new Color(80, 220, 80, (int)(255.0F * var5))
                        : (var21 <= 150 ? new Color(240, 210, 70, (int)(255.0F * var5)) : new Color(240, 80, 80, (int)(255.0F * var5)))
                  );
               float var24 = bl__626c.a.a(var22, 0.35);
               bl__626c.a.a(var1, var22, (double)(var18 + var9 - var24 - 2.0F), (double)(var19 + 1.0F), var23, true, 0.35);
            }
         }
      }
   }

   @Override
   public float d() {
      List var1 = this.a();
      int var2 = this.b(var1.size());
      return this.b(var1) * (float)var2 + 8.0F * (float)(var2 - 1) + 20.0F;
   }

   @Override
   public float e() {
      List var1 = this.a();
      int var2 = this.b(var1.size());
      int var3 = Math.max(1, (var1.size() + var2 - 1) / var2);
      return (float)var3 * ((float)bl__626c.a.a(true, 0.4) + 2.0F) + 20.0F;
   }
}

