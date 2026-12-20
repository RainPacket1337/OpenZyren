package a;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;

public class dZ__645a implements dV__6456 {
   private static final Minecraft b = Minecraft.getInstance();
   private double c = 0.0;
   private final bJ__624a d = new bJ__624a(0.0F, 0.0F, 0.3F);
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
         Module var1 = NavenClient.b().h().a(ScaffoldModule.class);
         return var1 != null && var1.m();
      } catch (Throwable var2) {
         return false;
      }
   }

   private int g() {
      if (b.player == null) {
         return 0;
      } else {
         int var1 = 0;

         for (int var2 = 0; var2 < 36; var2++) {
            ItemStack var3 = b.player.getInventory().getItem(var2);
            if (b(var3)) {
               var1 += var3.getCount();
            }
         }

         return var1;
      }
   }

   private static boolean b(ItemStack var0) {
      if (var0 != null && !var0.isEmpty() && var0.getItem() instanceof BlockItem) {
         String var1 = BuiltInRegistries.BLOCK.getKey(((BlockItem)var0.getItem()).getBlock()).getPath().toLowerCase();
         return !var1.contains("snow_layer")
            && !var1.contains("torch")
            && !var1.contains("sign")
            && !var1.contains("door")
            && !var1.contains("ladder")
            && !var1.contains("button")
            && !var1.contains("lever")
            && !var1.contains("pressure_plate")
            && !var1.contains("rail")
            && !var1.contains("web")
            && !var1.contains("sapling")
            && !var1.contains("flower")
            && !var1.contains("mushroom")
            && !var1.contains("cactus")
            && !var1.contains("vine")
            && !var1.contains("tallgrass")
            && !var1.contains("deadbush")
            && !var1.contains("waterlily")
            && !var1.contains("carpet")
            && !var1.contains("banner")
            && !var1.contains("skull")
            && !var1.contains("pot")
            && !var1.contains("bed")
            && !var1.contains("chest")
            && !var1.contains("furnace")
            && !var1.contains("crafting_table")
            && !var1.contains("anvil")
            && !var1.contains("brewing_stand")
            && !var1.contains("enchanting_table")
            && !var1.contains("jukebox")
            && !var1.contains("noteblock")
            && !var1.contains("dispenser")
            && !var1.contains("dropper")
            && !var1.contains("hopper")
            && !var1.contains("piston")
            && !var1.contains("tnt")
            && !var1.contains("slab")
            && !var1.contains("stairs")
            && !var1.contains("fence")
            && !var1.contains("pane")
            && !var1.contains("iron_bars")
            && !var1.contains("glass_pane")
            && !var1.contains("cobblestone_wall")
            && !var1.contains("fence_gate")
            && !var1.contains("trapdoor");
      } else {
         return false;
      }
   }

   private void h() {
      if (b.player == null) {
         this.c = 0.0;
      } else {
         double var1 = b.player.getX();
         double var3 = b.player.getZ();
         long var5 = System.currentTimeMillis();
         if (!this.f) {
            this.g = var1;
            this.h = var3;
            this.i = var5;
            this.f = true;
         } else {
            long var7 = var5 - this.i;
            if (var7 >= 100L) {
               double var9 = Math.hypot(var1 - this.g, var3 - this.h) / ((double)var7 / 1000.0);
               if (var9 < 30.0) {
                  this.c = this.c * 0.6 + var9 * 0.4;
               }

               this.g = var1;
               this.h = var3;
               this.i = var5;
            }

            this.e = "Scaffold Toggled";
         }
      }
   }

   private ItemStack i() {
      if (b.player != null) {
         ItemStack var1 = b.player.getMainHandItem();
         if (var1.getItem() instanceof BlockItem) {
            return var1;
         }
      }

      return ItemStack.EMPTY;
   }

   @Override
   public void b(GuiGraphics var1, float var2, float var3) {
      if (this.c()) {
         this.h();
         int var4 = s__73.d();
         float var5 = 6.0F;
         float var6 = 0.4F;
         float var7 = 0.35F;
         float var8 = 35.0F;
         float var9 = 5.0F;
         float var10 = var2 + var5;
         float var11 = var3 + var5;
         dK__644b.b(var1, var10, var11, var8, var8, 5.0F, new Color(40, 40, 40, 200).getRGB());
         ItemStack var12 = this.i();
         if (!var12.isEmpty()) {
            var1.renderItem(var12, (int)(var10 + (var8 - 16.0F) / 2.0F), (int)(var11 + (var8 - 16.0F) / 2.0F));
            var1.renderItemDecorations(b.font, var12, (int)(var10 + (var8 - 16.0F) / 2.0F), (int)(var11 + (var8 - 16.0F) / 2.0F));
         } else {
            Color var13 = new Color(var4, false);
            dK__644b.b(var1, var10 + 7.5F, var11 + 7.5F, 20.0F, 20.0F, 3.0F, new Color(var13.getRed(), var13.getGreen(), var13.getBlue(), 100).getRGB());
            bl__626c.a.a(var1, "?", (double)(var10 + 13.0F), (double)(var11 + 11.0F), Color.WHITE, true, 0.8);
         }

         float var22 = var10 + var8 + var9;
         float var14 = var3 + var5;
         bl__626c.a.a(var1, this.e, (double)var22, (double)var14, Color.WHITE, true, (double)var6);
         int var15 = this.g();
         String var16 = var15 + " blocks left - " + String.format("%.2f", this.c) + " blocks/s";
         float var17 = (float)bl__626c.a.a(true, (double)var6);
         bl__626c.a.a(var1, var16, (double)var22, (double)(var14 + var17 + 4.0F), new Color(200, 200, 200, 255), true, (double)var7);
         float var18 = var17 + 4.0F + (float)bl__626c.a.a(true, (double)var7);
         float var19 = var3 + var5 + var18 + 8.0F;
         float var20 = this.d() - var5 * 2.0F;
         dK__644b.b(var1, var2 + var5, var19, var20, 6.0F, 3.0F, new Color(30, 30, 30, 200).getRGB());
         this.d.a = Math.min((float)var15 / 100.0F, 1.0F);
         this.d.b = 0.05F;
         this.d.a(true);
         float var21 = var20 * this.d.c;
         if (var21 > 0.0F) {
            dK__644b.b(var1, var2 + var5, var19, var21, 6.0F, 3.0F, new Color(var4, false).getRGB());
         }
      }
   }

   @Override
   public float d() {
      if (!this.c()) {
         return 200.0F;
      } else {
         int var1 = this.g();
         String var2 = var1 + " blocks left - " + String.format("%.2f", this.c) + " blocks/s";
         float var3 = bl__626c.a.a(this.e, 0.4);
         float var4 = bl__626c.a.a(var2, 0.35);
         return 46.0F + Math.max(var3, var4) + 6.0F;
      }
   }

   @Override
   public float e() {
      return !this.c() ? 40.0F : 6.0F + (float)bl__626c.a.a(true, 0.4) + 12.0F + (float)bl__626c.a.a(true, 0.35) + 6.0F + 6.0F;
   }
}
