package a;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;

public class ScaffoldWidget implements HudWidget {
   private static final Minecraft client = Minecraft.getInstance();
   private double c = 0.0;
   private final AnimatedFloat animation = new AnimatedFloat(0.0F, 0.0F, 0.3F);
   private String e = "Scaffold Toggled";
   private boolean f;
   private double g;
   private double h;
   private long i;

   @Override
   public int b() {
      return 100;
   }

   @Override
   public boolean c() {
      return this.a();
   }

   private boolean a() {
      try {
         Module localModule = NavenClient.getInstance().getModuleManager().getModule(ScaffoldModule.class);
         return localModule != null && localModule.isEnabled();
      } catch (Throwable caughtThrowable) {
         return false;
      }
   }

   private int g() {
      if (client.player == null) {
         return 0;
      } else {
         int localInt = 0;

         for (int index = 0; index < 36; index++) {
            ItemStack localItemStack = client.player.getInventory().getItem(index);
            if (b(localItemStack)) {
               localInt += localItemStack.getCount();
            }
         }

         return localInt;
      }
   }

   private static boolean b(ItemStack paramItemStack) {
      if (paramItemStack != null && !paramItemStack.isEmpty() && paramItemStack.getItem() instanceof BlockItem) {
         String localString = BuiltInRegistries.BLOCK.getKey(((BlockItem)paramItemStack.getItem()).getBlock()).getPath().toLowerCase();
         return !localString.contains("snow_layer")
            && !localString.contains("torch")
            && !localString.contains("sign")
            && !localString.contains("door")
            && !localString.contains("ladder")
            && !localString.contains("button")
            && !localString.contains("lever")
            && !localString.contains("pressure_plate")
            && !localString.contains("rail")
            && !localString.contains("web")
            && !localString.contains("sapling")
            && !localString.contains("flower")
            && !localString.contains("mushroom")
            && !localString.contains("cactus")
            && !localString.contains("vine")
            && !localString.contains("tallgrass")
            && !localString.contains("deadbush")
            && !localString.contains("waterlily")
            && !localString.contains("carpet")
            && !localString.contains("banner")
            && !localString.contains("skull")
            && !localString.contains("pot")
            && !localString.contains("bed")
            && !localString.contains("chest")
            && !localString.contains("furnace")
            && !localString.contains("crafting_table")
            && !localString.contains("anvil")
            && !localString.contains("brewing_stand")
            && !localString.contains("enchanting_table")
            && !localString.contains("jukebox")
            && !localString.contains("noteblock")
            && !localString.contains("dispenser")
            && !localString.contains("dropper")
            && !localString.contains("hopper")
            && !localString.contains("piston")
            && !localString.contains("tnt")
            && !localString.contains("slab")
            && !localString.contains("stairs")
            && !localString.contains("fence")
            && !localString.contains("pane")
            && !localString.contains("iron_bars")
            && !localString.contains("glass_pane")
            && !localString.contains("cobblestone_wall")
            && !localString.contains("fence_gate")
            && !localString.contains("trapdoor");
      } else {
         return false;
      }
   }

   private void h() {
      if (client.player == null) {
         this.c = 0.0;
      } else {
         double localDouble = client.player.getX();
         double localDouble2 = client.player.getZ();
         long localLong = System.currentTimeMillis();
         if (!this.f) {
            this.g = localDouble;
            this.h = localDouble2;
            this.i = localLong;
            this.f = true;
         } else {
            long localLong2 = localLong - this.i;
            if (localLong2 >= 100L) {
               double localDouble3 = Math.hypot(localDouble - this.g, localDouble2 - this.h) / ((double)localLong2 / 1000.0);
               if (localDouble3 < 30.0) {
                  this.c = this.c * 0.6 + localDouble3 * 0.4;
               }

               this.g = localDouble;
               this.h = localDouble2;
               this.i = localLong;
            }

            this.e = "Scaffold Toggled";
         }
      }
   }

   private ItemStack i() {
      if (client.player != null) {
         ItemStack localItemStack = client.player.getMainHandItem();
         if (localItemStack.getItem() instanceof BlockItem) {
            return localItemStack;
         }
      }

      return ItemStack.EMPTY;
   }

   @Override
   public void b(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2) {
      if (this.c()) {
         this.h();
         int localInt = ColorThemeRegistry.d();
         float localFloat = 6.0F;
         float localFloat2 = 0.4F;
         float localFloat3 = 0.35F;
         float localFloat4 = 35.0F;
         float localFloat5 = 5.0F;
         float localFloat6 = paramFloat + localFloat;
         float localFloat7 = paramFloat2 + localFloat;
         RenderUtils.b(paramGuiGraphics, localFloat6, localFloat7, localFloat4, localFloat4, 5.0F, new Color(40, 40, 40, 200).getRGB());
         ItemStack localItemStack = this.i();
         if (!localItemStack.isEmpty()) {
            paramGuiGraphics.renderItem(localItemStack, (int)(localFloat6 + (localFloat4 - 16.0F) / 2.0F), (int)(localFloat7 + (localFloat4 - 16.0F) / 2.0F));
            paramGuiGraphics.renderItemDecorations(client.font, localItemStack, (int)(localFloat6 + (localFloat4 - 16.0F) / 2.0F), (int)(localFloat7 + (localFloat4 - 16.0F) / 2.0F));
         } else {
            Color localColor = new Color(localInt, false);
            RenderUtils.b(paramGuiGraphics, localFloat6 + 7.5F, localFloat7 + 7.5F, 20.0F, 20.0F, 3.0F, new Color(localColor.getRed(), localColor.getGreen(), localColor.getBlue(), 100).getRGB());
            FontRegistry.a.a(paramGuiGraphics, "?", (double)(localFloat6 + 13.0F), (double)(localFloat7 + 11.0F), Color.WHITE, true, 0.8);
         }

         float localFloat8 = localFloat6 + localFloat4 + localFloat5;
         float localFloat9 = paramFloat2 + localFloat;
         FontRegistry.a.a(paramGuiGraphics, this.e, (double)localFloat8, (double)localFloat9, Color.WHITE, true, (double)localFloat2);
         int localInt2 = this.g();
         String localString = localInt2 + " blocks left - " + String.format("%.2f", this.c) + " blocks/s";
         float localFloat10 = (float)FontRegistry.a.a(true, (double)localFloat2);
         FontRegistry.a.a(paramGuiGraphics, localString, (double)localFloat8, (double)(localFloat9 + localFloat10 + 4.0F), new Color(200, 200, 200, 255), true, (double)localFloat3);
         float localFloat11 = localFloat10 + 4.0F + (float)FontRegistry.a.a(true, (double)localFloat3);
         float localFloat12 = paramFloat2 + localFloat + localFloat11 + 8.0F;
         float localFloat13 = this.d() - localFloat * 2.0F;
         RenderUtils.b(paramGuiGraphics, paramFloat + localFloat, localFloat12, localFloat13, 6.0F, 3.0F, new Color(30, 30, 30, 200).getRGB());
         this.animation.a = Math.min((float)localInt2 / 100.0F, 1.0F);
         this.animation.b = 0.05F;
         this.animation.a(true);
         float localFloat14 = localFloat13 * this.animation.c;
         if (localFloat14 > 0.0F) {
            RenderUtils.b(paramGuiGraphics, paramFloat + localFloat, localFloat12, localFloat14, 6.0F, 3.0F, new Color(localInt, false).getRGB());
         }
      }
   }

   @Override
   public float d() {
      if (!this.c()) {
         return 200.0F;
      } else {
         int localInt = this.g();
         String localString = localInt + " blocks left - " + String.format("%.2f", this.c) + " blocks/s";
         float localFloat = FontRegistry.a.a(this.e, 0.4);
         float localFloat2 = FontRegistry.a.a(localString, 0.35);
         return 46.0F + Math.max(localFloat, localFloat2) + 6.0F;
      }
   }

   @Override
   public float e() {
      return !this.c() ? 40.0F : 6.0F + (float)FontRegistry.a.a(true, 0.4) + 12.0F + (float)FontRegistry.a.a(true, 0.35) + 6.0F + 6.0F;
   }
}
