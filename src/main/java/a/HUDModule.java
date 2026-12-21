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
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "HUD",
   description = "Displays information on your screen",
   category = ModuleCategory.RENDER
)
public class HUDModule extends Module {
   public static final int m = -15634482;
   public static final int o = -1876679644;
   public static final int p = new Color(0, 0, 0, 40).getRGB();
   private static final SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");
   public BooleanValue settingWaterMark = ValueBuilder.create(this, "Water Mark").defaultValue(true).build().asBoolean();
   public FloatValue settingWatermarkSize = ValueBuilder.create(this, "Watermark Size").visibleWhen(this.settingWaterMark::getValue).defaultValue(0.4F).increment(0.01F).minimum(0.1F).maximum(1.0F).build().asFloat();
   public BooleanValue settingModuleToggleSound = ValueBuilder.create(this, "Module Toggle Sound").defaultValue(true).build().asBoolean();
   public BooleanValue settingNotification = ValueBuilder.create(this, "Notification").defaultValue(true).build().asBoolean();
   public BooleanValue settingArrayList = ValueBuilder.create(this, "Array List").defaultValue(true).build().asBoolean();
   public BooleanValue settingPrettyModuleName = ValueBuilder.create(this, "Pretty Module Name").onChange(HUDModule::b).visibleWhen(this.settingArrayList::getValue).defaultValue(false).build().asBoolean();
   public BooleanValue settingHideRenderModules = ValueBuilder.create(this, "Hide Render Modules").onChange(HUDModule::a).visibleWhen(this.settingArrayList::getValue).defaultValue(false).build().asBoolean();
   public BooleanValue settingRainbow = ValueBuilder.create(this, "Rainbow").defaultValue(true).visibleWhen(this.settingArrayList::getValue).build().asBoolean();
   public FloatValue settingRainbowSpeed = ValueBuilder.create(this, "Rainbow Speed").visibleWhen(this.settingArrayList::getValue).minimum(1.0F).maximum(20.0F).defaultValue(10.0F).increment(0.1F).build().asFloat();
   public FloatValue settingRainbowOffset = ValueBuilder.create(this, "Rainbow Offset").visibleWhen(this.settingArrayList::getValue).minimum(1.0F).maximum(20.0F).defaultValue(10.0F).increment(0.1F).build().asFloat();
   public ModeValue settingArrayListDirection = ValueBuilder.create(this, "ArrayList Direction").visibleWhen(this.settingArrayList::getValue).defaultValue(0).modes("Right", "Left").build().asMode();
   public FloatValue settingXOffset = ValueBuilder.create(this, "X Offset").visibleWhen(this.settingArrayList::getValue).minimum(-100.0F).maximum(100.0F).defaultValue(1.0F).increment(1.0F).build().asFloat();
   public FloatValue settingYOffset = ValueBuilder.create(this, "Y Offset").visibleWhen(this.settingArrayList::getValue).minimum(1.0F).maximum(100.0F).defaultValue(1.0F).increment(1.0F).build().asFloat();
   public FloatValue settingArrayListSize = ValueBuilder.create(this, "ArrayList Size").visibleWhen(this.settingArrayList::getValue).defaultValue(0.4F).increment(0.01F).minimum(0.1F).maximum(1.0F).build().asFloat();
   public BooleanValue settingTargetHUD = ValueBuilder.create(this, "Target HUD").defaultValue(true).build().asBoolean();
   public BooleanValue settingTargetHUDScoreboardHealth = ValueBuilder.create(this, "Target HUD Scoreboard Health").visibleWhen(this.settingTargetHUD::getValue).defaultValue(true).build().asBoolean();
   public FloatValue settingTargetHUDX = ValueBuilder.create(this, "Target HUD X").visibleWhen(this.settingTargetHUD::getValue).minimum(0.0F).maximum(600.0F).defaultValue(6.0F).increment(1.0F).build().asFloat();
   public FloatValue settingTargetHUDY = ValueBuilder.create(this, "Target HUD Y").visibleWhen(this.settingTargetHUD::getValue).minimum(0.0F).maximum(600.0F).defaultValue(40.0F).increment(1.0F).build().asFloat();
   public BooleanValue settingKeyBinds = ValueBuilder.create(this, "Key Binds").defaultValue(true).build().asBoolean();
   public FloatValue settingKeyBindsOpacity = ValueBuilder.create(this, "Key Binds Opacity").visibleWhen(this.settingKeyBinds::getValue).minimum(0.0F).maximum(255.0F).defaultValue(90.0F).increment(1.0F).build().asFloat();
   public FloatValue settingKeyBindsX = ValueBuilder.create(this, "Key Binds X").visibleWhen(this.settingKeyBinds::getValue).minimum(0.0F).maximum(600.0F).defaultValue(6.0F).increment(1.0F).build().asFloat();
   public FloatValue settingKeyBindsY = ValueBuilder.create(this, "Key Binds Y").visibleWhen(this.settingKeyBinds::getValue).minimum(0.0F).maximum(600.0F).defaultValue(96.0F).increment(1.0F).build().asFloat();
   List<Module> N;
   float O;
   float P;
   List<Vector4f> Q = new ArrayList<>();
   private final Map<String, Integer> R = new HashMap<>();
   private LivingEntity S;
   private long T;
   private final AnimatedFloat U = new AnimatedFloat(0.0F, 0.0F, 0.45F);
   private final AnimatedFloat V = new AnimatedFloat(0.0F, 0.0F, 0.5F);
   private final AnimatedFloat W = new AnimatedFloat(0.0F, 0.0F, 0.2F);
   private LivingEntity X;
   private int Y;
   private long Z;
   private final List<AnimatedModuleEntry> aa = new ArrayList<>();

   public String a(Module paramModule) {
      String localString = this.settingPrettyModuleName.getValue() ? paramModule.getDisplayName() : paramModule.getName();
      return localString + (paramModule.getSuffix() == null ? "" : " §7" + paramModule.getSuffix());
   }

   @Subscribe
   public void onRenderNotifications(RenderHudEvent paramRenderHudEvent) {
      if (this.settingNotification.getValue()) {
         NavenClient.getInstance().getNotificationManager().a(paramRenderHudEvent);
      }
   }

   @Subscribe
   public void onMonitoredPacket(MonitoredPacketEvent paramMonitoredPacketEvent) {
      if (this.settingTargetHUD.getValue() && this.settingTargetHUDScoreboardHealth.getValue()) {
         if (paramMonitoredPacketEvent.getPhase() == EventPhase.RECEIVE && minecraft.player != null) {
            if (paramMonitoredPacketEvent.getPacket() instanceof ClientboundSetScorePacket localClientboundSetScorePacket) {
               String localString = localClientboundSetScorePacket.objectiveName();
               if ("belowHealth".equals(localString) || "health".equals(localString)) {
                  if (!localClientboundSetScorePacket.owner().equals(minecraft.player.getScoreboardName())) {
                     this.R.put(localClientboundSetScorePacket.owner(), localClientboundSetScorePacket.score());
                  }
               }
            }
         }
      }
   }

   @Subscribe
   public void onPostProcessMask(PostProcessMaskEvent paramPostProcessMaskEvent) {
      boolean localBoolean = paramPostProcessMaskEvent.getPhase() == EventPhase.BLUR || paramPostProcessMaskEvent.getPhase() == EventPhase.SHADOW || paramPostProcessMaskEvent.getPhase() == EventPhase.GLOW;
      if (this.settingNotification.getValue() && localBoolean) {
         NavenClient.getInstance().getNotificationManager().a(paramPostProcessMaskEvent);
      }

      if (localBoolean) {
         for (Vector4f localVector4f : this.Q) {
            if (localVector4f.z() > 0.0F && localVector4f.w() > 0.0F) {
               RenderUtils.a(paramPostProcessMaskEvent.getPoseStack(), localVector4f.x(), localVector4f.y(), localVector4f.x() + localVector4f.z(), localVector4f.y() + localVector4f.w(), 1073741824);
            }
         }

         if (this.settingWaterMark.getValue() && this.O > 0.0F && this.P > 0.0F) {
            RenderUtils.b(paramPostProcessMaskEvent.getPoseStack(), 5.0F, 5.0F, this.O, this.P + 8.0F, 5.0F, Integer.MIN_VALUE);
         }

         if (this.settingTargetHUD.getValue() && this.U.c > 1.0F) {
            RenderUtils.b(paramPostProcessMaskEvent.getPoseStack(), this.settingTargetHUDX.getValue(), this.settingTargetHUDY.getValue(), 120.0F, 46.0F, 5.0F, Integer.MIN_VALUE);
         }
      }
   }

   @Subscribe
   public void onRenderHud(RenderHudEvent paramRenderHudEvent) {
      GuiGraphics localGuiGraphics = paramRenderHudEvent.getGuiGraphics();
      FontRenderer localFontRenderer = FontRegistry.a;
      if (this.settingWaterMark.getValue()) {
         String localString = "Zyren | " + BuildChannel.a() + " | Huty | " + minecraft.getFps() + " FPS | " + dateFormat.format(new Date());
         this.O = localFontRenderer.a(localString, (double)this.settingWatermarkSize.getValue()) + 14.0F;
         this.P = (float)localFontRenderer.a(true, (double)this.settingWatermarkSize.getValue());
         PolygonClipper.beginMask(false);
         RenderUtils.b(localGuiGraphics, 5.0F, 5.0F, this.O, this.P + 8.0F, 5.0F, Integer.MIN_VALUE);
         PolygonClipper.beginClip(true);
         RenderUtils.c(localGuiGraphics, 5.0F, 5.0F, 9.0F + this.O, 8.0F, -15634482);
         RenderUtils.c(localGuiGraphics, 5.0F, 8.0F, 9.0F + this.O, 16.0F + this.P, -1876679644);
         PolygonClipper.reset();
         localFontRenderer.a(localGuiGraphics, localString, 12.0, 10.0, Color.WHITE, true, (double)this.settingWatermarkSize.getValue());
      }

      this.Q.clear();
      if (this.settingArrayList.getValue()) {
         ModuleManager localModuleManager = NavenClient.getInstance().getModuleManager();
         if (moduleListDirty || this.N == null) {
            this.N = new ArrayList<>(localModuleManager.getModules());
            if (this.settingHideRenderModules.getValue()) {
               this.N.removeIf(HUDModule::b);
            }

            this.N.sort((left, right) -> this.a(localFontRenderer, left, right));
         }

         float localFloat = this.N.isEmpty() ? 0.0F : localFontRenderer.a(this.a(this.N.get(0)), (double)this.settingArrayListSize.getValue());
         float localFloat2 = this.settingArrayListDirection.isMode("Right") ? (float)minecraft.getWindow().getGuiScaledWidth() - localFloat - 6.0F + this.settingXOffset.getValue() : 3.0F + this.settingXOffset.getValue();
         float localFloat3 = this.settingYOffset.getValue();
         float localFloat4 = 0.0F;
         double localDouble = localFontRenderer.a(true, (double)this.settingArrayListSize.getValue());

         for (Module localModule : this.N) {
            AnimatedFloat localAnimatedFloat = localModule.getAnimation();
            localAnimatedFloat.a = localModule.isEnabled() ? 100.0F : 0.0F;
            localAnimatedFloat.a(true);
            if (localAnimatedFloat.c > 0.0F) {
               String localString2 = this.a(localModule);
               float localFloat5 = localFontRenderer.a(localString2, (double)this.settingArrayListSize.getValue());
               float localFloat6 = -localFloat5 * (1.0F - localAnimatedFloat.c / 100.0F);
               float localFloat7 = localFloat - localFloat5 * (localAnimatedFloat.c / 100.0F);
               float localFloat8 = this.settingArrayListDirection.isMode("Left") ? localFloat6 : localFloat7;
               RenderUtils.e(localGuiGraphics, localFloat2 + localFloat8, localFloat3 + localFloat4 + 2.0F, localFloat5 + 3.0F, (float)((double)(localAnimatedFloat.c / 100.0F) * localDouble), p);
               this.Q.add(new Vector4f(localFloat2 + localFloat8, localFloat3 + localFloat4 + 2.0F, localFloat5 + 3.0F, (float)((double)(localAnimatedFloat.c / 100.0F) * localDouble)));
               int localInt = -7700993;
               if (this.settingRainbow.getValue()) {
                  float localFloat9 = (21.0F - this.settingRainbowSpeed.getValue()) * 1000.0F;
                  float localFloat10 = (float)((System.currentTimeMillis() + (long)(-localFloat4 * this.settingRainbowOffset.getValue())) % (long)localFloat9) / localFloat9;
                  localInt = Color.HSBtoRGB(0.66F + 0.12F * localFloat10, 0.55F, 1.0F);
               }

               float localFloat11 = localAnimatedFloat.c / 100.0F;
               localFontRenderer.a(localFloat11);
               localFontRenderer.a(localGuiGraphics, localString2, (double)(localFloat2 + localFloat8 + 1.5F), (double)(localFloat3 + localFloat4 + 1.0F), new Color(localInt), true, (double)this.settingArrayListSize.getValue());
               localFloat4 += (float)((double)(localAnimatedFloat.c / 100.0F) * localDouble);
            }
         }

         localFontRenderer.a(1.0F);
      }

      if (this.settingTargetHUD.getValue()) {
         this.a(localGuiGraphics, localFontRenderer);
      }

      if (this.settingKeyBinds.getValue()) {
         this.b(localGuiGraphics, localFontRenderer);
      }

      localFontRenderer.a(1.0F);
   }

   private void a(GuiGraphics paramGuiGraphics, FontRenderer paramFontRenderer) {
      if (minecraft.level != null && minecraft.player != null) {
         this.c();
         LivingEntity localLivingEntity = null;
         if (minecraft.screen instanceof ChatScreen) {
            localLivingEntity = minecraft.player;
         } else if (KillAuraModule.r instanceof LivingEntity) {
            localLivingEntity = (LivingEntity)KillAuraModule.r;
         }

         long localLong = System.currentTimeMillis();
         if (localLivingEntity != null) {
            this.S = (LivingEntity)localLivingEntity;
            this.T = localLong;
         }

         boolean localBoolean = localLivingEntity != null || this.S != null && localLong - this.T < 300L;
         LivingEntity localLivingEntity2 = localLivingEntity != null ? localLivingEntity : this.S;
         this.U.a = localBoolean ? 100.0F : 0.0F;
         this.U.a(true);
         float localFloat = this.U.c / 100.0F;
         if (localLivingEntity2 != null && !(localFloat <= 0.01F)) {
            if (this.T == 0L) {
               this.T = localLong;
            }

            float localFloat2 = this.settingTargetHUDX.getValue();
            float localFloat3 = this.settingTargetHUDY.getValue();
            float localFloat4 = 120.0F;
            float localFloat5 = 46.0F;
            RenderUtils.b(paramGuiGraphics, localFloat2, localFloat3, localFloat4, localFloat5, 5.0F, new Color(0, 0, 0, (int)(80.0F * localFloat)).getRGB());
            if (localLivingEntity2 != this.X) {
               this.X = (LivingEntity)localLivingEntity2;
               this.Y = ((LivingEntity)localLivingEntity2).hurtTime;
               this.Z = 0L;
            }

            if (((LivingEntity)localLivingEntity2).hurtTime > this.Y) {
               this.Z = localLong;
            }

            this.Y = ((LivingEntity)localLivingEntity2).hurtTime;
            float localFloat6 = 1.0F;
            float localFloat7 = 0.0F;
            if (this.Z != 0L) {
               float localFloat8 = (float)(localLong - this.Z) / 1500.0F;
               if (localFloat8 >= 1.0F) {
                  this.Z = 0L;
               } else {
                  localFloat6 = 0.7F + 0.3F * a(localFloat8);
               }

               float localFloat9 = (float)(localLong - this.Z) / 260.0F;
               if (this.Z != 0L && localFloat9 < 1.0F) {
                  localFloat7 = 1.0F - localFloat9;
               }
            }

            float localFloat10 = localFloat6 * Math.max(0.7F, localFloat);
            float localFloat11 = 30.0F * localFloat10;
            float localFloat12 = localFloat2 + 4.0F + (30.0F - localFloat11) / 2.0F;
            float localFloat13 = localFloat3 + 5.0F + (30.0F - localFloat11) / 2.0F;
            PlayerSkin localPlayerSkin = this.a((LivingEntity)localLivingEntity2);
            if (localPlayerSkin != null) {
               PlayerFaceRenderer.draw(paramGuiGraphics, localPlayerSkin, Math.round(localFloat12), Math.round(localFloat13), Math.max(1, Math.round(localFloat11)));
            }

            String localString = localLivingEntity2 == minecraft.player ? NameProtectModule.d(localLivingEntity2.getName().getString()) : localLivingEntity2.getName().getString();
            paramFontRenderer.a(localFloat);
            GuiTextUtils.a(paramFontRenderer, paramGuiGraphics, localString, (double)localFloat2 + 38.0, (double)localFloat3 + 5.0, Color.WHITE, true, 0.38F);
            float localFloat14 = Math.min(localLivingEntity2.getMaxHealth(), 20.0F);
            float localFloat15 = Math.min(localLivingEntity2.getHealth(), 20.0F);
            float localFloat16 = localFloat14 > 0.0F ? Math.max(0.0F, Math.min(1.0F, localFloat15 / localFloat14)) : 0.0F;
            this.V.a = localFloat16 * 100.0F;
            this.W.a = localFloat16 * 100.0F;
            this.V.a(true);
            this.W.a(true);
            float localFloat17 = localFloat2 + 38.0F;
            float localFloat18 = localFloat3 + 22.0F;
            float localFloat19 = localFloat4 - 44.0F;
            float localFloat20 = 5.0F;
            RenderUtils.b(paramGuiGraphics, localFloat17, localFloat18, localFloat19, localFloat20, 2.5F, new Color(0, 0, 0, (int)(110.0F * localFloat)).getRGB());
            RenderUtils.b(paramGuiGraphics, localFloat17, localFloat18, localFloat19 * (this.W.c / 100.0F), localFloat20, 2.5F, new Color(99, 99, 99, (int)(120.0F * localFloat)).getRGB());
            RenderUtils.b(paramGuiGraphics, localFloat17, localFloat18, localFloat19 * (this.V.c / 100.0F), localFloat20, 2.5F, new Color(0, 140, 255, (int)(255.0F * localFloat)).getRGB());
            paramFontRenderer.a(1.0F);
            int localInt = (int)(localFloat2 + 38.0F);
            int localInt2 = (int)(localFloat3 + 29.0F);

            for (EquipmentSlot localEquipmentSlot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
               ItemStack localItemStack = localLivingEntity2.getItemBySlot(localEquipmentSlot);
               if (localItemStack != null && !localItemStack.isEmpty()) {
                  GuiTextUtils.a(paramGuiGraphics, localItemStack, localInt, localInt2);
                  localInt += 16;
               }
            }

            if (localFloat7 > 0.0F) {
               RenderUtils.b(paramGuiGraphics, localFloat2, localFloat3, localFloat4, localFloat5, 5.0F, new Color(255, 45, 45, (int)(110.0F * localFloat7 * localFloat)).getRGB());
            }
         }
      } else {
         this.U.a = 0.0F;
         this.U.a(true);
      }
   }

   private static float a(float paramFloat) {
      if (paramFloat <= 0.0F) {
         return 0.0F;
      } else if (paramFloat >= 1.0F) {
         return 1.0F;
      } else {
         double localDouble = Math.PI * 2.0 / 3.0;
         return (float)(Math.pow(2.0, -10.0 * (double)paramFloat) * Math.sin(((double)paramFloat * 10.0 - 0.75) * localDouble) + 1.0);
      }
   }

   private PlayerSkin a(LivingEntity paramLivingEntity) {
      try {
         if (minecraft.getConnection() == null) {
            return null;
         } else {
            PlayerInfo localPlayerInfo = minecraft.getConnection().getPlayerInfo(paramLivingEntity.getUUID());
            return localPlayerInfo != null ? localPlayerInfo.getSkin() : null;
         }
      } catch (Exception caughtException) {
         return null;
      }
   }

   private void c() {
      if (!this.R.isEmpty() && minecraft.level != null) {
         for (AbstractClientPlayer localAbstractClientPlayer : minecraft.level.players()) {
            Integer localInteger = this.R.get(localAbstractClientPlayer.getScoreboardName());
            if (localInteger != null) {
               float localFloat = Math.max(1.0F, (float)localInteger.intValue());
               if (Math.abs(localAbstractClientPlayer.getHealth() - localFloat) > 0.01F) {
                  localAbstractClientPlayer.setHealth(localFloat);
               }
            }
         }
      }
   }

   private void b(GuiGraphics paramGuiGraphics, FontRenderer paramFontRenderer) {
      if (minecraft.player == null) {
         this.aa.clear();
      } else {
         ArrayList localArrayList = new ArrayList();

         for (Module localModule : NavenClient.getInstance().getModuleManager().getModules()) {
            if (localModule.isEnabled() && localModule.getMouseBind() != 0 && !(localModule instanceof ClickGUIModule)) {
               localArrayList.add(localModule);
            }
         }

         for (Module localModule2 : (Iterable<Module>)localArrayList) {
            boolean localBoolean = false;

            for (AnimatedModuleEntry localAnimatedModuleEntry : this.aa) {
               if (localAnimatedModuleEntry.a == localModule2) {
                  localBoolean = true;
                  break;
               }
            }

            if (!localBoolean) {
               AnimatedModuleEntry localAnimatedModuleEntry2 = new AnimatedModuleEntry(localModule2);
               localAnimatedModuleEntry2.animation.a = 100.0F;
               localAnimatedModuleEntry2.animation.c = 0.0F;
               this.aa.add(localAnimatedModuleEntry2);
            }
         }

         this.aa.removeIf(candidate -> HUDModule.a(localArrayList, candidate));
         if (!this.aa.isEmpty()) {
            float localFloat = 0.4F;
            float localFloat2 = (float)paramFontRenderer.a(true, (double)localFloat);
            float localFloat3 = localFloat2 + 8.0F;
            float localFloat4 = localFloat2 + 6.0F;
            float localFloat5 = 2.0F;
            float localFloat6 = 0.0F;

            for (AnimatedModuleEntry localAnimatedModuleEntry3 : this.aa) {
               localAnimatedModuleEntry3.animation.a(true);
               localAnimatedModuleEntry3.c = localAnimatedModuleEntry3.a.getDisplayName();
               localAnimatedModuleEntry3.b = c(localAnimatedModuleEntry3.a.getMouseBind());
               float localFloat7 = paramFontRenderer.a(localAnimatedModuleEntry3.b, (double)localFloat) + 8.0F;
               if (localFloat7 < localFloat4) {
                  localFloat7 = localFloat4;
               }

               float localFloat8 = localFloat7 + 3.0F + paramFontRenderer.a(localAnimatedModuleEntry3.c, (double)localFloat) + 10.0F;
               if (localFloat8 > localFloat6) {
                  localFloat6 = localFloat8;
               }
            }

            float localFloat9 = paramFontRenderer.a("Hotkeys", (double)localFloat) + 10.0F;
            float localFloat10 = Math.max(localFloat9, localFloat6);
            float localFloat11 = this.settingKeyBindsX.getValue();
            float localFloat12 = this.settingKeyBindsY.getValue();
            float localFloat13 = this.settingKeyBindsOpacity.getValue();
            RenderUtils.b(paramGuiGraphics, localFloat11, localFloat12, localFloat10, localFloat3, 4.5F, new Color(0, 0, 0, (int)localFloat13).getRGB());
            paramFontRenderer.a(1.0F);
            paramFontRenderer.a(paramGuiGraphics, "Hotkeys", (double)localFloat11 + 5.0, (double)localFloat12 + (double)(localFloat3 - localFloat2) / 2.0, Color.WHITE, true, (double)localFloat);
            float localFloat14 = localFloat12 + localFloat3 + 3.0F;

            for (AnimatedModuleEntry localAnimatedModuleEntry4 : this.aa) {
               float localFloat15 = localAnimatedModuleEntry4.animation.c / 100.0F;
               if (!(localFloat15 <= 0.01F)) {
                  int localInt = new Color(0, 0, 0, (int)(localFloat13 * localFloat15)).getRGB();
                  float localFloat16 = paramFontRenderer.a(localAnimatedModuleEntry4.b, (double)localFloat) + 8.0F;
                  if (localFloat16 < localFloat4) {
                     localFloat16 = localFloat4;
                  }

                  float localFloat17 = paramFontRenderer.a(localAnimatedModuleEntry4.c, (double)localFloat) + 10.0F;
                  RenderUtils.b(paramGuiGraphics, localFloat11, localFloat14, localFloat16, localFloat4, 4.5F, localInt);
                  RenderUtils.b(paramGuiGraphics, localFloat11 + localFloat16 + 3.0F, localFloat14, localFloat17, localFloat4, 4.5F, localInt);
                  paramFontRenderer.a(localFloat15);
                  paramFontRenderer.a(
                     paramGuiGraphics,
                     localAnimatedModuleEntry4.b,
                     (double)localFloat11 + (double)(localFloat16 - paramFontRenderer.a(localAnimatedModuleEntry4.b, (double)localFloat)) / 2.0,
                     (double)localFloat14 + (double)(localFloat4 - localFloat2) / 2.0,
                     Color.WHITE,
                     true,
                     (double)localFloat
                  );
                  paramFontRenderer.a(paramGuiGraphics, localAnimatedModuleEntry4.c, (double)(localFloat11 + localFloat16 + 8.0F), (double)localFloat14 + (double)(localFloat4 - localFloat2) / 2.0, Color.WHITE, true, (double)localFloat);
                  localFloat14 += (localFloat4 + localFloat5) * localFloat15;
               }
            }

            paramFontRenderer.a(1.0F);
         }
      }
   }

   private static String c(int paramInt) {
      try {
         return paramInt < 0 ? "M" + -paramInt : Type.KEYSYM.getOrCreate(paramInt).getDisplayName().getString().toUpperCase(Locale.ROOT);
      } catch (Exception caughtException) {
         return "?";
      }
   }

   private static boolean a(List paramList, AnimatedModuleEntry paramAnimatedModuleEntry) {
      if (paramList.contains(paramAnimatedModuleEntry.a)) {
         return false;
      } else {
         paramAnimatedModuleEntry.animation.a = 0.0F;
         paramAnimatedModuleEntry.animation.a(true);
         return paramAnimatedModuleEntry.animation.c <= 0.5F;
      }
   }

   private int a(FontRenderer paramFontRenderer, Module paramModule, Module paramModule2) {
      float localFloat = paramFontRenderer.a(this.a(paramModule), (double)this.settingArrayListSize.getValue());
      float localFloat2 = paramFontRenderer.a(this.a(paramModule2), (double)this.settingArrayListSize.getValue());
      return Float.compare(localFloat2, localFloat);
   }

   private static boolean b(Module paramModule) {
      return paramModule.getCategory() == ModuleCategory.RENDER;
   }

   private static void a(Value paramValue) {
      Module.moduleListDirty = true;
   }

   private static void b(Value paramValue) {
      Module.moduleListDirty = true;
   }
}


