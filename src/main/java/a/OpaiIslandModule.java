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
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "OpaiIsland",
   description = "Glass Dynamic Island (Raven B4 visual)",
   category = ModuleCategory.RENDER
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
   public FloatValue settingGuiSize = ValueBuilder.create(this, "Gui size").defaultValue(1.0F).increment(0.1F).minimum(0.6F).maximum(2.0F).build().asFloat();
   public FloatValue settingXOffset = ValueBuilder.create(this, "X Offset").defaultValue(0.0F).increment(1.0F).minimum(-400.0F).maximum(400.0F).build().asFloat();
   public FloatValue settingYOffset = ValueBuilder.create(this, "Y Offset").defaultValue(0.0F).increment(1.0F).minimum(-100.0F).maximum(200.0F).build().asFloat();
   public FloatValue settingBgOpacity = ValueBuilder.create(this, "Bg Opacity").defaultValue(72.0F).increment(1.0F).minimum(0.0F).maximum(100.0F).build().asFloat();
   public FloatValue settingGlow = ValueBuilder.create(this, "Glow").defaultValue(55.0F).increment(1.0F).minimum(0.0F).maximum(100.0F).build().asFloat();
   public FloatValue settingDisplayTime = ValueBuilder.create(this, "Display Time").defaultValue(1600.0F).increment(100.0F).minimum(500.0F).maximum(5000.0F).build().asFloat();
   public BooleanValue settingTextShadow = ValueBuilder.create(this, "Text Shadow").defaultValue(true).build().asBoolean();
   public BooleanValue settingFPSDynamicColor = ValueBuilder.create(this, "FPS Dynamic Color").defaultValue(true).build().asBoolean();
   public BooleanValue settingScaffoldCounter = ValueBuilder.create(this, "Scaffold Counter").defaultValue(true).build().asBoolean();
   public BooleanValue settingBedProgress = ValueBuilder.create(this, "Bed Progress").defaultValue(true).build().asBoolean();
   public BooleanValue settingBedAlert = ValueBuilder.create(this, "Bed Alert").defaultValue(true).build().asBoolean();
   public ModeValue settingBarTheme = ValueBuilder.create(this, "Bar Theme").modes(J).build().asMode();
   public FloatValue settingCustomRed = ValueBuilder.create(this, "Custom Red").defaultValue(255.0F).increment(1.0F).minimum(0.0F).maximum(255.0F).build().asFloat();
   public FloatValue settingCustomGreen = ValueBuilder.create(this, "Custom Green").defaultValue(85.0F).increment(1.0F).minimum(0.0F).maximum(255.0F).build().asFloat();
   public FloatValue settingCustomBlue = ValueBuilder.create(this, "Custom Blue").defaultValue(85.0F).increment(1.0F).minimum(0.0F).maximum(255.0F).build().asFloat();
   public ModeValue settingCardBarTheme = ValueBuilder.create(this, "Card Bar Theme").modes(J).defaultValue(8).build().asMode();
   public FloatValue settingCardBarR = ValueBuilder.create(this, "Card Bar R").defaultValue(255.0F).increment(1.0F).minimum(0.0F).maximum(255.0F).build().asFloat();
   public FloatValue settingCardBarG = ValueBuilder.create(this, "Card Bar G").defaultValue(255.0F).increment(1.0F).minimum(0.0F).maximum(255.0F).build().asFloat();
   public FloatValue settingCardBarB = ValueBuilder.create(this, "Card Bar B").defaultValue(255.0F).increment(1.0F).minimum(0.0F).maximum(255.0F).build().asFloat();
   public FloatValue settingCardBarOpacity = ValueBuilder.create(this, "Card Bar Opacity").defaultValue(100.0F).increment(1.0F).minimum(0.0F).maximum(100.0F).build().asFloat();
   public FloatValue settingCardBarBGOpacity = ValueBuilder.create(this, "Card Bar BG Opacity").defaultValue(15.0F).increment(1.0F).minimum(0.0F).maximum(100.0F).build().asFloat();
   public FloatValue settingBedBarOpacity = ValueBuilder.create(this, "Bed Bar Opacity").defaultValue(100.0F).increment(1.0F).minimum(0.0F).maximum(100.0F).build().asFloat();
   public FloatValue settingBedBarBGOpacity = ValueBuilder.create(this, "Bed Bar BG Opacity").defaultValue(15.0F).increment(1.0F).minimum(0.0F).maximum(100.0F).build().asFloat();
   public ModeValue settingRavenLogoTheme = ValueBuilder.create(this, "Raven Logo Theme").modes(K).build().asMode();
   public FloatValue settingRavenLogoR = ValueBuilder.create(this, "Raven Logo R").defaultValue(187.0F).increment(1.0F).minimum(0.0F).maximum(255.0F).build().asFloat();
   public FloatValue settingRavenLogoG = ValueBuilder.create(this, "Raven Logo G").defaultValue(195.0F).increment(1.0F).minimum(0.0F).maximum(255.0F).build().asFloat();
   public FloatValue settingRavenLogoB = ValueBuilder.create(this, "Raven Logo B").defaultValue(255.0F).increment(1.0F).minimum(0.0F).maximum(255.0F).build().asFloat();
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
   private final DampedSpring aI = new DampedSpring();
   private final DampedSpring aJ = new DampedSpring();
   private final DampedSpring aK = new DampedSpring();
   private static final float aL = 23.0F;
   private static final float aM = 36.0F;
   private static final float aN = 50.0F;
   private static final float aO = 48.0F;
   private static final float aP = 21.0F;
   private static final float aQ = 15.0F;
   private static final float aR = 8.5F;

   @Override
   public void onEnable() {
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
   public void onDisable() {
      this.ar.clear();
      this.au = 0;
      this.ay = false;
      this.aI.a();
      this.aJ.a();
      this.aK.a();
   }

   @Subscribe
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
      if (paramClientTickEvent.getPhase() == EventPhase.PRE && minecraft.player != null && minecraft.level != null) {
         long localLong = System.currentTimeMillis();
         List localList = NavenClient.getInstance().getModuleManager().getModules();
         if (!this.as) {
            for (Module localModule : (Iterable<Module>)localList) {
               if (!localModule.getName().equals("OpaiIsland")) {
                  this.ar.put(localModule.getName(), localModule.isEnabled());
               }
            }

            this.as = true;
         } else {
            for (Module localModule2 : (Iterable<Module>)localList) {
               if (!localModule2.getName().equals("OpaiIsland")) {
                  boolean localBoolean = localModule2.isEnabled();
                  Boolean localBoolean2 = this.ar.get(localModule2.getName());
                  if (localBoolean2 == null) {
                     this.ar.put(localModule2.getName(), localBoolean);
                  } else if (localBoolean2 != localBoolean) {
                     this.ar.put(localModule2.getName(), localBoolean);
                     this.ao = localLong;
                     this.aq = localBoolean;
                     this.ap = localModule2.getName();
                  }
               }
            }
         }
      }
   }

   @Subscribe
   public void onChatSend(ChatSendEvent paramChatSendEvent) {
      String localString = paramChatSendEvent.getMessage();
      if (localString != null) {
         String localString2 = localString.replaceAll("§.", "");
         if (localString2.contains("[BED_ALERT]")) {
            int localInt = localString2.indexOf("[BED_ALERT]");
            String localString3 = localString2.substring(localInt + "[BED_ALERT]".length()).trim();
            String[] localStringArray = localString3.split("\\|");
            if (localStringArray.length >= 2) {
               this.aD = localStringArray[0].trim();

               try {
                  this.aE = Integer.parseInt(localStringArray[1].trim());
               } catch (NumberFormatException caughtNumberFormatException) {
                  this.aE = 0;
               }

               this.aC = System.currentTimeMillis();
               long localLong = System.currentTimeMillis();
               if (localLong - this.aF > 2000L) {
                  this.aF = localLong;
                  if (minecraft.player != null) {
                     minecraft.player.playSound(SoundEvents.ANVIL_LAND, 1.0F, 1.0F);
                  }
               }
            }
         }
      }
   }

   private int a(float paramFloat, float paramFloat2, float paramFloat3) {
      paramFloat = (paramFloat % 360.0F + 360.0F) % 360.0F;
      float localFloat = paramFloat3 * paramFloat2;
      float localFloat2 = localFloat * (1.0F - Math.abs(paramFloat / 60.0F % 2.0F - 1.0F));
      float localFloat3 = paramFloat3 - localFloat;
      float localFloat4;
      float localFloat5;
      float localFloat6;
      if (paramFloat < 60.0F) {
         localFloat4 = localFloat;
         localFloat5 = localFloat2;
         localFloat6 = 0.0F;
      } else if (paramFloat < 120.0F) {
         localFloat4 = localFloat2;
         localFloat5 = localFloat;
         localFloat6 = 0.0F;
      } else if (paramFloat < 180.0F) {
         localFloat4 = 0.0F;
         localFloat5 = localFloat;
         localFloat6 = localFloat2;
      } else if (paramFloat < 240.0F) {
         localFloat4 = 0.0F;
         localFloat5 = localFloat2;
         localFloat6 = localFloat;
      } else if (paramFloat < 300.0F) {
         localFloat4 = localFloat2;
         localFloat5 = 0.0F;
         localFloat6 = localFloat;
      } else {
         localFloat4 = localFloat;
         localFloat5 = 0.0F;
         localFloat6 = localFloat2;
      }

      int localInt = Math.max(0, Math.min(255, (int)((localFloat4 + localFloat3) * 255.0F)));
      int localInt2 = Math.max(0, Math.min(255, (int)((localFloat5 + localFloat3) * 255.0F)));
      int localInt3 = Math.max(0, Math.min(255, (int)((localFloat6 + localFloat3) * 255.0F)));
      return 0xFF000000 | localInt << 16 | localInt2 << 8 | localInt3;
   }

   private int a(int paramInt, int paramInt2, int paramInt3, int paramInt4, long paramLong) {
      if (paramInt == 0) {
         return -5635841;
      } else if (paramInt == 1) {
         return this.a((float)(paramLong % 3000L) / 3000.0F * 360.0F, 1.0F, 1.0F);
      } else if (paramInt == 2) {
         return -48060;
      } else if (paramInt == 3) {
         return -11751600;
      } else if (paramInt == 4) {
         return -12285697;
      } else if (paramInt == 5) {
         return -8892;
      } else if (paramInt == 6) {
         return -39220;
      } else if (paramInt == 7) {
         return -12263971;
      } else if (paramInt == 8) {
         return -1;
      } else {
         int localInt = Math.max(0, Math.min(255, paramInt2));
         int localInt2 = Math.max(0, Math.min(255, paramInt3));
         int localInt3 = Math.max(0, Math.min(255, paramInt4));
         return 0xFF000000 | localInt << 16 | localInt2 << 8 | localInt3;
      }
   }

   private int a(long paramLong) {
      int localInt = this.settingRavenLogoTheme.getSelectedIndex();
      if (localInt == 0) {
         return 0;
      } else if (localInt == 1) {
         return -5635841;
      } else if (localInt == 2) {
         return this.a((float)(paramLong % 3000L) / 3000.0F * 360.0F, 1.0F, 1.0F);
      } else if (localInt == 3) {
         return -48060;
      } else if (localInt == 4) {
         return -11751600;
      } else if (localInt == 5) {
         return -12285697;
      } else if (localInt == 6) {
         return -8892;
      } else if (localInt == 7) {
         return -39220;
      } else if (localInt == 8) {
         return -12263971;
      } else if (localInt == 9) {
         return -1;
      } else {
         int localInt2 = Math.max(0, Math.min(255, (int)this.settingRavenLogoR.getValue()));
         int localInt3 = Math.max(0, Math.min(255, (int)this.settingRavenLogoG.getValue()));
         int localInt4 = Math.max(0, Math.min(255, (int)this.settingRavenLogoB.getValue()));
         return 0xFF000000 | localInt2 << 16 | localInt3 << 8 | localInt4;
      }
   }

   private int b(long paramLong) {
      return this.a(this.settingBarTheme.getSelectedIndex(), (int)this.settingCustomRed.getValue(), (int)this.settingCustomGreen.getValue(), (int)this.settingCustomBlue.getValue(), paramLong);
   }

   private int c(long paramLong) {
      return this.a(this.settingCardBarTheme.getSelectedIndex(), (int)this.settingCardBarR.getValue(), (int)this.settingCardBarG.getValue(), (int)this.settingCardBarB.getValue(), paramLong);
   }

   private int a(int paramInt, float paramFloat) {
      if (paramFloat < 0.0F) {
         paramFloat = 0.0F;
      }

      if (paramFloat > 1.0F) {
         paramFloat = 1.0F;
      }

      int localInt = (int)((float)(paramInt >> 24 & 0xFF) * paramFloat);
      return localInt << 24 | paramInt & 16777215;
   }

   private boolean a(ItemStack paramItemStack) {
      if (paramItemStack != null && paramItemStack.getItem() instanceof BlockItem && paramItemStack.getCount() > 0) {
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

   private int c() {
      int localInt = 0;

      for (int index = 0; index < 36; index++) {
         ItemStack localItemStack = minecraft.player.getInventory().getItem(index);
         if (this.a(localItemStack)) {
            localInt += localItemStack.getCount();
         }
      }

      return localInt;
   }

   private boolean q() {
      ScaffoldModule localScaffoldModule = (ScaffoldModule)NavenClient.getInstance().getModuleManager().getModule(ScaffoldModule.class);
      return localScaffoldModule != null && localScaffoldModule.isEnabled();
   }

   private void r() {
      if (minecraft.player == null) {
         this.ay = false;
      } else {
         double localDouble = minecraft.player.getX();
         double localDouble2 = minecraft.player.getZ();
         long localLong = System.currentTimeMillis();
         if (!this.ay) {
            this.av = localDouble;
            this.aw = localDouble2;
            this.ax = localLong;
            this.ay = true;
         } else {
            long localLong2 = localLong - this.ax;
            if (localLong2 >= 100L) {
               double localDouble3 = localDouble - this.av;
               double localDouble4 = localDouble2 - this.aw;
               double localDouble5 = Math.sqrt(localDouble3 * localDouble3 + localDouble4 * localDouble4);
               double localDouble6 = localDouble5 / ((double)localLong2 / 1000.0);
               if (localDouble6 < 30.0) {
                  this.az = this.az * 0.6F + (float)localDouble6 * 0.4F;
               }

               this.av = localDouble;
               this.aw = localDouble2;
               this.ax = localLong;
            }
         }
      }
   }

   private void a(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, int paramInt) {
      RenderUtils.b(paramGuiGraphics, paramFloat, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramInt);
   }

   private void a(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt) {
      RenderUtils.c(paramGuiGraphics, paramFloat, paramFloat2, paramFloat3, paramFloat4, paramInt);
   }

   private void b(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, int paramInt) {
      float localFloat = paramFloat3 - paramFloat;
      float localFloat2 = paramFloat4 - paramFloat2;
      float localFloat3 = (float)Math.sqrt((double)(localFloat * localFloat + localFloat2 * localFloat2));
      if (!(localFloat3 < 0.001F)) {
         int localInt = Math.max(1, (int)(localFloat3 / Math.max(0.5F, paramFloat5 * 0.5F)));

         for (int index = 0; index <= localInt; index++) {
            float localFloat4 = (float)index / (float)localInt;
            float localFloat5 = paramFloat + localFloat * localFloat4;
            float localFloat6 = paramFloat2 + localFloat2 * localFloat4;
            this.a(paramGuiGraphics, localFloat5 - paramFloat5 / 2.0F, localFloat6 - paramFloat5 / 2.0F, localFloat5 + paramFloat5 / 2.0F, localFloat6 + paramFloat5 / 2.0F, paramInt);
         }
      }
   }

   private void a(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2, float paramFloat3, int paramInt) {
      this.a(paramGuiGraphics, paramFloat - paramFloat3, paramFloat2 - paramFloat3, paramFloat3 * 2.0F, paramFloat3 * 2.0F, paramFloat3, paramInt);
   }

   private float a(String paramString, float paramFloat) {
      return (float)FontRegistry.b.a(paramString, this.settingTextShadow.getValue(), (double)(0.3F * paramFloat));
   }

   private float a(GuiGraphics paramGuiGraphics, String paramString, float paramFloat, float paramFloat2, float paramFloat3, int paramInt) {
      return (float)FontRegistry.b.a(paramGuiGraphics, paramString, (double)paramFloat, (double)paramFloat2, new Color(paramInt, true), this.settingTextShadow.getValue(), (double)(0.3F * paramFloat3));
   }

   private void b(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt) {
      float localFloat = paramFloat3 * 0.5F;
      float localFloat2 = paramFloat2 - localFloat;
      float localFloat3 = paramFloat2 + localFloat;
      float localFloat4 = paramFloat - localFloat * 0.9F;
      float localFloat5 = paramFloat + localFloat * 0.9F;
      float localFloat6 = paramFloat2 - localFloat * 0.5F;
      float localFloat7 = paramFloat2 + localFloat * 0.5F;
      this.b(paramGuiGraphics, paramFloat, localFloat2, localFloat5, localFloat6, paramFloat4, paramInt);
      this.b(paramGuiGraphics, localFloat5, localFloat6, paramFloat, paramFloat2, paramFloat4, paramInt);
      this.b(paramGuiGraphics, paramFloat, paramFloat2, localFloat4, localFloat6, paramFloat4, paramInt);
      this.b(paramGuiGraphics, localFloat4, localFloat6, paramFloat, localFloat2, paramFloat4, paramInt);
      this.b(paramGuiGraphics, localFloat4, localFloat6, localFloat4, localFloat7, paramFloat4, paramInt);
      this.b(paramGuiGraphics, localFloat4, localFloat7, paramFloat, localFloat3, paramFloat4, paramInt);
      this.b(paramGuiGraphics, paramFloat, localFloat3, localFloat5, localFloat7, paramFloat4, paramInt);
      this.b(paramGuiGraphics, localFloat5, localFloat7, localFloat5, localFloat6, paramFloat4, paramInt);
      this.b(paramGuiGraphics, paramFloat, paramFloat2, paramFloat, localFloat3, paramFloat4, paramInt);
   }

   private void b(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2, float paramFloat3, int paramInt) {
      float localFloat = paramFloat3 / 24.0F;
      this.a(paramGuiGraphics, paramFloat + 0.0F * localFloat, paramFloat2 + 4.0F * localFloat, 3.0F * localFloat, 14.0F * localFloat, 1.2F * localFloat, paramInt);
      this.a(paramGuiGraphics, paramFloat + 3.0F * localFloat, paramFloat2 + 11.0F * localFloat, 21.0F * localFloat, 4.0F * localFloat, 1.2F * localFloat, paramInt);
      this.a(paramGuiGraphics, paramFloat + 6.0F * localFloat, paramFloat2 + 6.0F * localFloat, 10.0F * localFloat, 5.0F * localFloat, 1.2F * localFloat, paramInt);
   }

   private void a(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6) {
      float[] localFloatArray = new float[]{8.0F, 6.0F, 4.0F, 2.0F};
      float[] localFloatArray2 = new float[]{0.04F, 0.07F, 0.1F, 0.15F};

      for (int index = 0; index < localFloatArray.length; index++) {
         float localFloat = localFloatArray[index];
         int localInt = (int)(localFloatArray2[index] * paramFloat6 * 255.0F);
         if (localInt > 0) {
            this.a(paramGuiGraphics, paramFloat - localFloat, paramFloat2 - localFloat, paramFloat3 + 2.0F * localFloat, paramFloat4 + 2.0F * localFloat, paramFloat5 + localFloat, localInt << 24 | 0);
         }
      }
   }

   private void a(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2, float paramFloat3, int paramInt, int paramInt2, int paramInt3) {
      this.a(paramGuiGraphics, paramFloat + 5.0F, paramFloat2 + 10.0F, 26.0F, 16.0F, 8.0F, paramInt);
      this.a(paramGuiGraphics, paramFloat + 6.0F, paramFloat2 + 11.0F, 24.0F, 14.0F, 7.0F, paramInt2);
      float localFloat = 8.0F + 3.5F * paramFloat3;
      float localFloat2 = paramFloat + 8.5F + 8.5F * paramFloat3;
      float localFloat3 = paramFloat2 + 13.5F - 1.25F * paramFloat3;
      this.a(paramGuiGraphics, localFloat2, localFloat3, localFloat, localFloat, localFloat / 2.0F, paramInt3);
   }

   private void a(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2, int paramInt, int paramInt2, int paramInt3) {
      this.a(paramGuiGraphics, paramFloat + 7.0F, paramFloat2 + 8.0F, 24.0F, 24.0F, 7.0F, paramInt);
      if (paramInt3 == 0) {
         this.b(paramGuiGraphics, paramFloat + 13.0F, paramFloat2 + 20.0F, paramFloat + 18.0F, paramFloat2 + 25.0F, 2.0F, paramInt2);
         this.b(paramGuiGraphics, paramFloat + 18.0F, paramFloat2 + 25.0F, paramFloat + 26.0F, paramFloat2 + 14.0F, 2.0F, paramInt2);
      } else if (paramInt3 == 1) {
         this.b(paramGuiGraphics, paramFloat + 19.0F, paramFloat2 + 13.0F, paramFloat + 19.0F, paramFloat2 + 22.0F, 2.0F, paramInt2);
         this.a(paramGuiGraphics, paramFloat + 19.0F, paramFloat2 + 26.0F, 1.2F, paramInt2);
      } else {
         this.b(paramGuiGraphics, paramFloat + 19.0F, paramFloat2 + 16.0F, paramFloat + 19.0F, paramFloat2 + 26.0F, 2.0F, paramInt2);
         this.a(paramGuiGraphics, paramFloat + 19.0F, paramFloat2 + 13.0F, 1.2F, paramInt2);
      }
   }

   private void c(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2, float paramFloat3, int paramInt) {
      float localFloat = paramFloat3 * 0.32F;
      this.a(paramGuiGraphics, paramFloat + paramFloat3 / 2.0F, paramFloat2 + paramFloat3 * 0.35F, localFloat, paramInt);
      this.a(paramGuiGraphics, paramFloat + paramFloat3 * 0.15F, paramFloat2 + paramFloat3 * 0.68F, paramFloat3 * 0.7F, paramFloat3 * 0.27F, paramFloat3 * 0.15F, paramInt);
   }

   @Subscribe
   public void onRenderHud(RenderHudEvent paramRenderHudEvent) {
      try {
         GuiGraphics localGuiGraphics = paramRenderHudEvent.getGuiGraphics();
         float localFloat = this.settingGuiSize.getValue();
         boolean localBoolean = this.settingTextShadow.getValue();
         float localFloat2 = this.settingDisplayTime.getValue();
         long localLong = System.currentTimeMillis();
         boolean localBoolean2 = this.settingScaffoldCounter.getValue() && this.q();
         if (localBoolean2) {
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
         float localFloat3 = 0.0F;
         if (this.settingBedAlert.getValue() && this.aC != -1L) {
            long localLong2 = localLong - this.aC;
            if (localLong2 < 3000L) {
               localFloat3 = 1.0F;
            } else {
               this.aC = -1L;
            }
         }

         float localFloat4 = 0.0F;
         if (this.ao != -1L) {
            if ((float)(localLong - this.ao) < localFloat2) {
               localFloat4 = 1.0F;
            } else {
               this.ao = -1L;
            }
         }

         byte localByte = 0;
         if (localFloat3 > 0.0F) {
            localByte = 1;
         } else if (localBoolean2) {
            localByte = 2;
         } else if (this.aB) {
            localByte = 3;
         } else if (localFloat4 > 0.0F) {
            localByte = 4;
         }

         float localFloat5 = 8.0F * localFloat;
         float localFloat6 = 24.0F * localFloat;
         float localFloat7 = 18.0F * localFloat;
         float localFloat8 = 12.0F * localFloat;
         float localFloat9 = 4.0F * localFloat;
         float localFloat10 = 8.0F * localFloat;
         float localFloat11 = 1.0F;
         float localFloat12 = 1.05F;
         float localFloat13 = 0.95F;
         float localFloat14 = 1.0F;
         float localFloat15 = 0.95F;
         float localFloat16 = 0.9F;
         int localInt = this.a(localLong);
         String localString = "60";
         int localInt2 = -8337392;

         try {
            int localInt3 = minecraft.getFps();
            localString = String.valueOf(localInt3);
            if (this.settingFPSDynamicColor.getValue()) {
               if (localInt3 < 30) {
                  localInt2 = -3523026;
               } else if (localInt3 < 60) {
                  localInt2 = -3637976;
               } else {
                  localInt2 = -8337392;
               }
            } else {
               localInt2 = -1777178;
            }
         } catch (Throwable caughtThrowable) {
         }

         float localFloat17 = this.a(localString, localFloat11);
         float localFloat18 = this.a("FPS:", localFloat11);
         String localString2 = minecraft.player == null ? "Player" : minecraft.player.getGameProfile().name();
         float localFloat19 = 0.0F;
         localFloat19 += localFloat7 + localFloat9;
         localFloat19 += this.a("ccbulexNaven NextGen", localFloat11);
         localFloat19 += 5.0F * localFloat;
         localFloat19 += this.a(localString2, localFloat11);
         localFloat19 += 5.0F * localFloat;
         localFloat19 += localFloat18 + localFloat9;
         localFloat19 += localFloat17;
         float localFloat20 = localFloat10 + localFloat19 + localFloat10;
         String localString3 = "Scaffold Toggled";
         String localString4 = String.format("%.2f", this.az);
         String localString5 = this.at + " blocks left - " + localString4 + " block/s";
         float localFloat21 = this.a(localString3, localFloat12);
         float localFloat22 = this.a(localString5, localFloat13);
         float localFloat23 = Math.max(localFloat21, localFloat22);
         float localFloat24 = 36.0F * localFloat + localFloat23 + 8.0F * localFloat;
         String localString6 = "Breaking Bed";
         String localString7 = "Break Progress: ";
         String localString8 = (int)(this.aA * 100.0F) + "%";
         String localString9 = localString7 + localString8;
         float localFloat25 = Math.max(this.a(localString6, localFloat15), this.a(localString9, localFloat16));
         float localFloat26 = 28.0F * localFloat + localFloat25;
         String localString10 = "Module Toggled";
         String localString11 = this.ap + " has been ";
         String localString12 = this.aq ? "Enabled" : "Disabled";
         String localString13 = localString11 + localString12;
         float localFloat27 = this.a(localString10, localFloat12);
         float localFloat28 = this.a(localString13, localFloat13);
         float localFloat29 = Math.max(localFloat27, localFloat28);
         float localFloat30 = 80.0F * localFloat + localFloat29;
         String localString14 = "Bed Alert!";
         String localString15 = this.aD + " is " + this.aE + " blocks away";
         float localFloat31 = Math.max(this.a(localString14, localFloat12), this.a(localString15, localFloat13));
         float localFloat32 = 28.0F * localFloat + localFloat31;
         float localFloat33;
         float localFloat34;
         float localFloat35;
         switch (localByte) {
            case 1:
               localFloat33 = localFloat32;
               localFloat34 = 36.0F * localFloat;
               localFloat35 = 15.0F * localFloat;
               break;
            case 2:
               localFloat33 = localFloat24;
               localFloat34 = 50.0F * localFloat;
               localFloat35 = 15.0F * localFloat;
               break;
            case 3:
               localFloat33 = localFloat26;
               localFloat34 = 48.0F * localFloat;
               localFloat35 = 15.0F * localFloat;
               break;
            case 4:
               localFloat33 = localFloat30;
               localFloat34 = 36.0F * localFloat;
               localFloat35 = 15.0F * localFloat;
               break;
            default:
               localFloat33 = localFloat20;
               localFloat34 = 23.0F * localFloat;
               localFloat35 = 21.0F * localFloat;
         }

         float localFloat36 = 175.0F * localFloat;
         if (localFloat33 < localFloat36) {
            localFloat33 = localFloat36;
         }

         boolean localBoolean3 = localByte == 0;
         double localDouble = localBoolean3 != (this.aJ.b == (double)(23.0F * localFloat)) ? (localBoolean3 ? 5.5 : 7.25) : 0.0;
         float localFloat37 = this.aI.a(localFloat33, localLong, localDouble);
         float localFloat38 = this.aJ.a(localFloat34, localLong, localDouble);
         float localFloat39 = this.aK.a(localFloat35, localLong, localDouble);
         float localFloat40 = localFloat37;
         float localFloat41 = localFloat38;
         float localFloat42 = localBoolean3 ? localFloat38 / 2.0F : 8.5F * localFloat;
         float localFloat43 = (float)minecraft.getWindow().getGuiScaledWidth();
         float localFloat44 = (localFloat43 - localFloat37) / 2.0F + this.settingXOffset.getValue();
         float localFloat45 = localFloat39 + this.settingYOffset.getValue();
         float localFloat46 = this.settingGlow.getValue() / 100.0F;
         if (localFloat46 > 0.01F) {
            float[][] localFloatArrayArray = new float[][]{{10.0F, 0.05F}, {7.0F, 0.09F}, {4.5F, 0.14F}, {2.5F, 0.2F}, {1.0F, 0.28F}};

            for (float[] localFloatArray : localFloatArrayArray) {
               float localFloat47 = localFloatArray[0] * localFloat;
               int localInt4 = (int)(localFloatArray[1] * localFloat46 * 255.0F);
               localInt4 = Math.max(0, Math.min(255, localInt4));
               this.a(localGuiGraphics, localFloat44 - localFloat47, localFloat45 - localFloat47, localFloat40 + 2.0F * localFloat47, localFloat41 + 2.0F * localFloat47, localFloat42 + localFloat47, localInt4 << 24 | 1315860);
            }
         }

         if (!localBoolean3) {
            this.a(localGuiGraphics, localFloat44, localFloat45, localFloat40, localFloat41, localFloat42, 0.9F);
         }

         int localInt5 = Math.max(0, Math.min(255, (int)((double)this.settingBgOpacity.getValue() / 100.0 * 255.0)));
         int localInt6 = localInt5 << 24 | 2961463;
         this.a(localGuiGraphics, localFloat44, localFloat45, localFloat40, localFloat41, localFloat42, localInt6);
         if (localByte == 1) {
            float localFloat48 = localFloat44 + 14.0F * localFloat;
            this.a(localGuiGraphics, localString14, localFloat48, localFloat45 + 13.5F * localFloat, localFloat12, -43691);
            this.a(localGuiGraphics, localString15, localFloat48, localFloat45 + 24.75F * localFloat, localFloat13, -1);
         } else if (localByte == 2) {
            float localFloat49 = 28.0F * localFloat;
            float localFloat50 = localFloat44 + 4.0F * localFloat;
            float localFloat51 = localFloat45 + 5.0F * localFloat;
            this.a(localGuiGraphics, localFloat50, localFloat51, localFloat49, localFloat49, 7.0F * localFloat, -938207722);
            this.b(localGuiGraphics, localFloat50 + localFloat49 / 2.0F, localFloat51 + localFloat49 / 2.0F, localFloat49 * 0.5F, 1.4F * localFloat, -4471809);
            float localFloat52 = localFloat44 + 36.0F * localFloat;
            this.a(localGuiGraphics, localString3, localFloat52, localFloat45 + 13.0F * localFloat, localFloat14, -4471809);
            String localString16 = this.at + " blocks left - ";
            this.a(localGuiGraphics, localString16, localFloat52, localFloat45 + 25.0F * localFloat, localFloat13, -1);
            float localFloat53 = this.a(localString16, localFloat13);
            this.a(localGuiGraphics, localString4 + " block/s", localFloat52 + localFloat53, localFloat45 + 25.0F * localFloat, localFloat13, -11141291);
            float localFloat54 = localFloat44 + 4.0F * localFloat;
            float localFloat55 = localFloat40 - 8.0F * localFloat;
            float localFloat56 = 8.0F * localFloat;
            float localFloat57 = localFloat45 + localFloat41 - localFloat56 - 5.0F * localFloat;
            this.a(localGuiGraphics, localFloat54, localFloat57, localFloat55, localFloat56, localFloat56 / 2.0F, -13355466);
            float localFloat58 = 0.0F;
            if (this.au > 0) {
               localFloat58 = Math.min((float)this.at / (float)this.au, 1.0F);
            }

            if (localFloat58 > 0.005F) {
               float localFloat59 = localFloat55 * localFloat58;
               if (localFloat59 < localFloat56) {
                  localFloat59 = localFloat56;
               }

               int localInt7 = this.a(this.c(localLong), this.settingCardBarOpacity.getValue() / 100.0F);
               this.a(localGuiGraphics, localFloat54, localFloat57, localFloat59, localFloat56, Math.min(localFloat56 / 2.0F, localFloat59 / 2.0F), localInt7);
            }
         } else if (localByte == 3) {
            float localFloat60 = localFloat44 + 14.0F * localFloat;
            this.a(localGuiGraphics, localString6, localFloat60, localFloat45 + 12.0F * localFloat, localFloat15, -4471809);
            this.a(localGuiGraphics, localString7, localFloat60, localFloat45 + 24.0F * localFloat, localFloat16, -1);
            float localFloat61 = this.a(localString7, localFloat16);
            this.a(localGuiGraphics, localString8, localFloat60 + localFloat61, localFloat45 + 24.0F * localFloat, localFloat16, -1);
            float localFloat62 = localFloat44 + 4.0F * localFloat;
            float localFloat63 = localFloat40 - 8.0F * localFloat;
            float localFloat64 = 7.5F * localFloat;
            float localFloat65 = localFloat45 + localFloat41 - localFloat64 - 5.5F * localFloat;
            this.a(localGuiGraphics, localFloat62, localFloat65, localFloat63, localFloat64, localFloat64 / 2.0F, 1882469437);
            if (this.aA > 0.005F) {
               float localFloat66 = localFloat63 * this.aA;
               if (localFloat66 < localFloat64) {
                  localFloat66 = localFloat64;
               }

               int localInt8 = this.a(this.b(localLong), this.settingBedBarOpacity.getValue() / 100.0F);
               this.a(localGuiGraphics, localFloat62, localFloat65, localFloat66, localFloat64, Math.min(localFloat64 / 2.0F, localFloat66 / 2.0F), localInt8);
            }
         } else if (localByte == 4) {
            float localFloat67 = this.aq ? 1.0F : 0.0F;
            int localInt9 = this.aq ? -4471809 : -9935494;
            int localInt10 = this.aq ? -4471809 : -13224901;
            this.a(localGuiGraphics, localFloat44, localFloat45, localFloat67, localInt9, localInt10, -8027000);
            float localFloat68 = localFloat44 + (localFloat40 - localFloat29) / 2.0F;
            this.a(localGuiGraphics, localString10, localFloat68, localFloat45 + 11.0F * localFloat, localFloat12, -1);
            int localInt11 = this.aq ? -11141291 : -43691;
            this.a(localGuiGraphics, localString11, localFloat68, localFloat45 + 22.0F * localFloat, localFloat13, -1777178);
            float localFloat69 = this.a(localString11, localFloat13);
            this.a(localGuiGraphics, localString12, localFloat68 + localFloat69, localFloat45 + 22.0F * localFloat, localFloat13, localInt11);
         } else {
            float localFloat70 = localFloat45 + localFloat41 / 2.0F;
            float localFloat71 = localFloat44 + localFloat10;
            float localFloat72 = localFloat70 - localFloat7 / 2.0F;
            localGuiGraphics.blit(M, (int)localFloat71, (int)localFloat72, 0, 0, (float)((int)localFloat7), (float)((int)localFloat7), 225.0F, 225.0F);
            if (localInt != 0) {
               int localInt12 = localInt & 16777215 | 1610612736;
               this.a(localGuiGraphics, localFloat71, localFloat72, localFloat7, localFloat7, localFloat7 / 2.0F, localInt12);
            }

            localFloat71 += localFloat7 + localFloat9;
            int localInt13 = localInt == 0 ? -4471809 : localInt;
            this.a(localGuiGraphics, "ccbulexNaven NextGen", localFloat71, localFloat70 - 3.0F * localFloat, localFloat11, localInt13);
            localFloat71 += this.a("ccbulexNaven NextGen", localFloat11);
            localFloat71 += 5.0F * localFloat;
            this.a(localGuiGraphics, localString2, localFloat71, localFloat70 - 3.0F * localFloat, localFloat11, -1777178);
            localFloat71 += this.a(localString2, localFloat11);
            localFloat71 += 5.0F * localFloat;
            this.a(localGuiGraphics, "FPS:", localFloat71, localFloat70 - 3.0F * localFloat, localFloat11, localInt2);
            localFloat71 += localFloat18 + localFloat9;
            this.a(localGuiGraphics, localString, localFloat71, localFloat70 - 3.0F * localFloat, localFloat11, localInt2);
         }
      } catch (Throwable caughtThrowable2) {
      }
   }
}

