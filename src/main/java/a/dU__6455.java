package a;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class dU__6455 implements dV__6456 {
   private static final Minecraft b = Minecraft.getInstance();

   @Override
   public int b() {
      return 120;
   }

   @Override
   public boolean c() {
      return this.a() && b.player != null && b.player.containerMenu instanceof ChestMenu;
   }

   private boolean a() {
      try {
         Module var1 = NavenClient.b().h().a(ChestStealerModule.class);
         return var1 != null && var1.m();
      } catch (Throwable var2) {
         return false;
      }
   }

   @Override
   public void b(GuiGraphics var1, float var2, float var3) {
      if (b.player != null && b.player.containerMenu instanceof ChestMenu var4) {
         boolean var5 = true;
         int var6 = var4.getRowCount() * 9;

         for (int var7 = 0; var7 < var6; var7++) {
            Slot var8 = var4.getSlot(var7);
            if (var8 != null) {
               int var9 = var7 % 9;
               int var10 = var7 / 9;
               float var11 = var2 + 8.0F + (float)var9 * 18.0F + 3.0F;
               float var12 = var3 + 4.0F + (float)var10 * 18.0F + 3.0F;
               ItemStack var13 = var8.getItem();
               if (!var13.isEmpty()) {
                  var5 = false;
                  var1.renderItem(var13, (int)(var11 - 2.0F), (int)(var12 - 3.0F));
                  var1.renderItemDecorations(b.font, var13, (int)(var11 - 2.0F), (int)(var12 - 3.0F));
               }
            }
         }

         if (var5) {
            String var14 = "Empty...";
            float var15 = bl__626c.c.a(var14, 0.5);
            bl__626c.c
               .a(
                  var1,
                  var14,
                  (double)(var2 + this.d() / 2.0F - var15 / 2.0F),
                  (double)(var3 + this.e() / 2.0F - (float)bl__626c.c.a(false, 0.5) / 2.0F),
                  new Color(-1),
                  true,
                  0.5
               );
         }
      }
   }

   @Override
   public float d() {
      return 180.0F;
   }

   @Override
   public float e() {
      return b.player != null && b.player.containerMenu instanceof ChestMenu ? (float)((ChestMenu)b.player.containerMenu).getRowCount() * 18.0F + 6.0F : 50.0F;
   }
}
