package a;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class ChestStealerWidget implements HudWidget {
   private static final Minecraft client = Minecraft.getInstance();

   @Override
   public int b() {
      return 120;
   }

   @Override
   public boolean c() {
      return this.a() && client.player != null && client.player.containerMenu instanceof ChestMenu;
   }

   private boolean a() {
      try {
         Module localModule = NavenClient.getInstance().getModuleManager().getModule(ChestStealerModule.class);
         return localModule != null && localModule.isEnabled();
      } catch (Throwable caughtThrowable) {
         return false;
      }
   }

   @Override
   public void b(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2) {
      if (client.player != null && client.player.containerMenu instanceof ChestMenu localChestMenu) {
         boolean localBoolean = true;
         int localInt = localChestMenu.getRowCount() * 9;

         for (int index = 0; index < localInt; index++) {
            Slot localSlot = localChestMenu.getSlot(index);
            if (localSlot != null) {
               int localInt2 = index % 9;
               int localInt3 = index / 9;
               float localFloat = paramFloat + 8.0F + (float)localInt2 * 18.0F + 3.0F;
               float localFloat2 = paramFloat2 + 4.0F + (float)localInt3 * 18.0F + 3.0F;
               ItemStack localItemStack = localSlot.getItem();
               if (!localItemStack.isEmpty()) {
                  localBoolean = false;
                  paramGuiGraphics.renderItem(localItemStack, (int)(localFloat - 2.0F), (int)(localFloat2 - 3.0F));
                  paramGuiGraphics.renderItemDecorations(client.font, localItemStack, (int)(localFloat - 2.0F), (int)(localFloat2 - 3.0F));
               }
            }
         }

         if (localBoolean) {
            String localString = "Empty...";
            float localFloat3 = FontRegistry.c.a(localString, 0.5);
            FontRegistry.c
               .a(
                  paramGuiGraphics,
                  localString,
                  (double)(paramFloat + this.d() / 2.0F - localFloat3 / 2.0F),
                  (double)(paramFloat2 + this.e() / 2.0F - (float)FontRegistry.c.a(false, 0.5) / 2.0F),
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
      return client.player != null && client.player.containerMenu instanceof ChestMenu ? (float)((ChestMenu)client.player.containerMenu).getRowCount() * 18.0F + 6.0F : 50.0F;
   }
}
