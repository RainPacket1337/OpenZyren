package a;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Vector4f;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "NameTags",
   category = ModuleCategory.RENDER,
   description = "Renders name tags"
)
public class NameTagsModule extends Module {
   public BooleanValue settingMiddleClickFriend = ValueBuilder.create(this, "Middle Click Friend").defaultValue(true).build().asBoolean();
   public BooleanValue settingCompassPosition = ValueBuilder.create(this, "Compass Position").defaultValue(true).build().asBoolean();
   public BooleanValue settingCompassOnly = ValueBuilder.create(this, "Compass Only").defaultValue(true).visibleWhen(this::t).build().asBoolean();
   public BooleanValue settingNoPlayerOnly = ValueBuilder.create(this, "No Player Only").defaultValue(true).visibleWhen(this::s).build().asBoolean();
   public BooleanValue settingSharedESP = ValueBuilder.create(this, "Shared ESP").defaultValue(true).build().asBoolean();
   public BooleanValue settingShowPlayerEquipment = ValueBuilder.create(this, "Show Player Equipment").defaultValue(false).build().asBoolean();
   public FloatValue settingScale = ValueBuilder.create(this, "Scale").defaultValue(0.3F).increment(0.01F).minimum(0.1F).maximum(0.5F).build().asFloat();
   private static final int u = new Color(0, 0, 0, 25).getRGB();
   private static final int v = new Color(0, 0, 0, 55).getRGB();
   private static final int w = new Color(0, 0, 0, 40).getRGB();
   private static final int x = new Color(0, 0, 0, 80).getRGB();
   private final Map<Entity, ClientVector2> y = new ConcurrentHashMap<>();
   private final List<NameTagData> z = new CopyOnWriteArrayList<>();
   List<Vector4f> A = new ArrayList<>();
   private BlockPos B;
   private ClientVector2 screenPosition;
   private final Map<Player, Integer> D = new ConcurrentHashMap<>();
   private Player E;

   private boolean c() {
      for (Entity localEntity : minecraft.level.entitiesForRendering()) {
         if (localEntity != minecraft.player && !(localEntity instanceof FakeRemotePlayer) && localEntity instanceof Player) {
            return true;
         }
      }

      return false;
   }

   private BlockPos a(ClientLevel paramClientLevel) {
      return paramClientLevel.dimensionType().natural() ? paramClientLevel.getRespawnData().pos() : null;
   }

   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (paramMovementPacketEvent.getPhase() == EventPhase.PRE) {
         if (!this.settingMiddleClickFriend.getValue()) {
            this.E = null;
         } else {
            for (Player localPlayer : minecraft.level.players()) {
               if (!(localPlayer instanceof FakeRemotePlayer) && localPlayer != minecraft.player) {
                  if (a(localPlayer, minecraft.player.getYRot(), minecraft.player.getXRot())) {
                     if (this.D.containsKey(localPlayer)) {
                        this.D.put(localPlayer, this.D.get(localPlayer) + 1);
                     } else {
                        this.D.put(localPlayer, 1);
                     }

                     if (this.D.get(localPlayer) >= 10) {
                        this.E = localPlayer;
                        break;
                     }
                  } else if (this.D.containsKey(localPlayer) && this.D.get(localPlayer) > 0) {
                     this.D.put(localPlayer, this.D.get(localPlayer) - 1);
                  } else {
                     this.D.put(localPlayer, 0);
                  }
               }
            }

            if (this.E != null && this.D.containsKey(this.E) && this.D.get(this.E) <= 0) {
               this.E = null;
            }
         }

         this.B = null;
         if (!InventoryItemUtils.b(Items.COMPASS) && this.settingCompassOnly.getValue()) {
            return;
         }

         if (this.c() && this.settingNoPlayerOnly.getValue()) {
            return;
         }

         this.B = this.a(minecraft.level);
      }
   }

   public static boolean a(Entity paramEntity, float paramFloat, float paramFloat2) {
      Vec3 localVec3 = new Vec3(minecraft.player.getX(), minecraft.player.getY() + (double)minecraft.player.getEyeHeight(), minecraft.player.getZ());
      HitResult localHitResult = RotationUtils.a(paramEntity.getBoundingBox(), new ClientVector2(paramFloat, paramFloat2), localVec3, 150.0);
      if (localHitResult == null) {
         return false;
      } else {
         return localHitResult.getType() != Type.ENTITY ? false : localHitResult.getLocation().distanceTo(localVec3) < 150.0;
      }
   }

   private static void a(List<ItemStack> paramList, ItemStack paramItemStack) {
      if (paramItemStack != null && !paramItemStack.isEmpty()) {
         paramList.add(paramItemStack);
      }
   }

   private static boolean a(float paramFloat) {
      return !Float.isNaN(paramFloat) && !Float.isInfinite(paramFloat);
   }

   private static boolean a(ClientVector2 paramClientVector2) {
      if (paramClientVector2 == null) {
         return false;
      } else {
         float localFloat = paramClientVector2.getX();
         float localFloat2 = paramClientVector2.getY();
         return a(localFloat) && a(localFloat2) ? Math.abs(localFloat) < 1000000.0F && Math.abs(localFloat2) < 1000000.0F : false;
      }
   }

   private static ItemStack a(ItemStack paramItemStack) {
      return paramItemStack != null && !paramItemStack.isEmpty() ? paramItemStack.copy() : ItemStack.EMPTY;
   }

   private static void q() {
   }

   private void a(GuiGraphics paramGuiGraphics, Player paramPlayer, float paramFloat, float paramFloat2) {
      ArrayList localArrayList = new ArrayList();
      a(localArrayList, a(paramPlayer.getMainHandItem()));
      a(localArrayList, a(paramPlayer.getItemBySlot(EquipmentSlot.HEAD)));
      a(localArrayList, a(paramPlayer.getItemBySlot(EquipmentSlot.CHEST)));
      a(localArrayList, a(paramPlayer.getItemBySlot(EquipmentSlot.LEGS)));
      a(localArrayList, a(paramPlayer.getItemBySlot(EquipmentSlot.FEET)));
      a(localArrayList, a(paramPlayer.getOffhandItem()));
      if (!localArrayList.isEmpty()) {
         float localFloat = 1.0F;
         float localFloat2 = 16.0F;
         float localFloat3 = 2.0F;
         float localFloat4 = (float)localArrayList.size() * localFloat2 + (float)(localArrayList.size() - 1) * localFloat3;
         float localFloat5 = paramFloat - localFloat4 / 2.0F;
         float localFloat6 = paramFloat2 - localFloat2 - 3.0F * localFloat;
         if (a(localFloat5) && a(localFloat6) && !(Math.abs(localFloat5) > 1000000.0F) && !(Math.abs(localFloat6) > 1000000.0F)) {
            float localFloat7 = localFloat5;

            for (ItemStack localItemStack : (Iterable<ItemStack>)localArrayList) {
               if (localItemStack.isEmpty()) {
                  localFloat7 += localFloat2 + localFloat3;
               } else if (a(localFloat7) && a(localFloat6)) {
                  int localInt = Mth.floor(localFloat7);
                  int localInt2 = Mth.floor(localFloat6);

                  try {
                     paramGuiGraphics.renderItem(localItemStack, localInt, localInt2);
                     paramGuiGraphics.renderItemDecorations(minecraft.font, localItemStack, localInt, localInt2);
                  } catch (Throwable caughtThrowable) {
                     q();
                  } finally {
                     q();
                  }

                  localFloat7 += localFloat2 + localFloat3;
               } else {
                  localFloat7 += localFloat2 + localFloat3;
               }
            }

            q();
         }
      }
   }

   @Subscribe
   public void onPostProcessMask(PostProcessMaskEvent paramPostProcessMaskEvent) {
      if (paramPostProcessMaskEvent.getPhase() == EventPhase.BLUR || paramPostProcessMaskEvent.getPhase() == EventPhase.SHADOW || paramPostProcessMaskEvent.getPhase() == EventPhase.GLOW) {
         float localFloat = (float)minecraft.getWindow().getGuiScaledWidth();
         float localFloat2 = (float)minecraft.getWindow().getGuiScaledHeight();

         for (Vector4f localVector4f : this.A) {
            float localFloat3 = localVector4f.x();
            float localFloat4 = localVector4f.y();
            float localFloat5 = localVector4f.z();
            float localFloat6 = localVector4f.w();
            if (a(localFloat3) && a(localFloat4) && a(localFloat5) && a(localFloat6)) {
               localFloat3 = Mth.clamp(localFloat3, 0.0F, localFloat);
               localFloat4 = Mth.clamp(localFloat4, 0.0F, localFloat2);
               localFloat5 = Mth.clamp(localFloat5, 0.0F, localFloat);
               localFloat6 = Mth.clamp(localFloat6, 0.0F, localFloat2);
               if (!(Math.abs(localFloat5 - localFloat3) < 0.5F) && !(Math.abs(localFloat6 - localFloat4) < 0.5F)) {
                  RenderUtils.a(paramPostProcessMaskEvent.getPoseStack(), localFloat3, localFloat4, localFloat5, localFloat6, 1073741824);
               }
            }
         }
      }
   }

   @Subscribe
   public void onRenderWorld(RenderWorldEvent paramRenderWorldEvent) {
      try {
         this.b(paramRenderWorldEvent.getPartialTick());
         this.screenPosition = null;
         if (this.B != null) {
            ClientVector2 localClientVector2 = WorldProjectionUtils.a((double)this.B.getX() + 0.5, (double)this.B.getY() + 1.75, (double)this.B.getZ() + 0.5, paramRenderWorldEvent.getPartialTick());
            if (a(localClientVector2)) {
               this.screenPosition = localClientVector2;
            }
         }
      } catch (Exception caughtException) {
      }
   }

   @Subscribe
   public void onMouseClick(MouseClickEvent paramMouseClickEvent) {
      if (paramMouseClickEvent.getKeyCode() == 2 && !paramMouseClickEvent.isReleased() && this.settingMiddleClickFriend.getValue() && this.E != null) {
         if (FriendList.a((Entity)this.E)) {
            ChatMessages.a("Removed " + this.E.getName().getString() + " from friends!");
            FriendList.b(this.E);
         } else {
            ChatMessages.a("Added " + this.E.getName().getString() + " as friends!");
            FriendList.a(this.E);
         }
      }
   }

   @Subscribe
   public void onRenderHud(RenderHudEvent paramRenderHudEvent) {
      if (this.r()) {
         this.b(paramRenderHudEvent);
      } else {
         this.c(paramRenderHudEvent);
      }
   }

   private boolean r() {
      return true;
   }

   private void b(RenderHudEvent paramRenderHudEvent) {
      GuiGraphics localGuiGraphics = paramRenderHudEvent.getGuiGraphics();
      this.A.clear();
      if (this.screenPosition != null) {
         ClientVector2 localClientVector2 = this.screenPosition;
         float localFloat = Math.max(
               80.0F - Mth.sqrt((float)minecraft.player.distanceToSqr((double)this.B.getX() + 0.5, (double)this.B.getY() + 1.75, (double)this.B.getZ() + 0.5)), 0.0F
            )
            * this.settingScale.getValue()
            / 80.0F;
         String localString = "Compass";
         float localFloat2 = FontRegistry.c.a(localString, (double)localFloat);
         double localDouble = FontRegistry.c.a(true, (double)localFloat);
         float localFloat3 = localClientVector2.y - 3.0F;
         float localFloat4 = (float)((double)localClientVector2.y + localDouble) + 1.0F;
         this.A.add(new Vector4f(localClientVector2.x - localFloat2 / 2.0F - 2.0F, localFloat3, localClientVector2.x + localFloat2 / 2.0F + 2.0F, localFloat4));
         PolygonClipper.beginMask(false);

         try {
            RenderUtils.c(localGuiGraphics, localClientVector2.x - localFloat2 / 2.0F - 2.0F, localFloat3, localClientVector2.x + localFloat2 / 2.0F + 2.0F, localFloat4, -1);
            PolygonClipper.beginClip(true);
            RenderUtils.c(localGuiGraphics, localClientVector2.x - localFloat2 / 2.0F - 2.0F, localFloat3, localClientVector2.x + localFloat2 / 2.0F + 2.0F, localFloat4, u);
         } finally {
            q();
            PolygonClipper.reset();
         }

         FontRegistry.c.a(0.8F);
         FontRegistry.c.a(localGuiGraphics, localString, (double)(localClientVector2.x - localFloat2 / 2.0F), (double)(localClientVector2.y - 1.0F), Color.WHITE, true, (double)localFloat);
      }

      for (Entry localEntry : this.y.entrySet()) {
         if (localEntry.getKey() != minecraft.player && localEntry.getKey() instanceof Player) {
            Player localPlayer = (Player)localEntry.getKey();
            localGuiGraphics.pose().pushMatrix();
            float localFloat5 = localPlayer.getHealth();
            if (localFloat5 > 20.0F) {
               localPlayer.setHealth(20.0F);
            }

            ClientVector2 localClientVector22 = (ClientVector2)localEntry.getValue();
            String localString2 = localPlayer.getName().getString();
            String localString3 = localString2.replace(minecraft.player.getName().getString(), "§dHidden§7");
            ClientFriendModule localClientFriendModule = (ClientFriendModule)NavenClient.getInstance().getModuleManager().getModule(ClientFriendModule.class);
            if (localClientFriendModule != null && localClientFriendModule.isEnabled()) {
               boolean localBoolean = true;
            } else {
               boolean localBoolean2 = false;
            }

            float localFloat6 = this.settingScale.getValue();
            FontRenderer localFontRenderer = FontRegistry.c;
            double localDouble2 = (double)localFloat6;
            double localDouble3 = (double)minecraft.player.distanceTo(localPlayer);
            String localString4 = "[" + String.format(Locale.ROOT, "%.1f", localDouble3) + "m] ";
            Color localColor = new Color(160, 160, 160);
            boolean localBoolean3 = TeamsModule.a(localPlayer);
            boolean localBoolean4 = FriendList.a((Entity)localPlayer);
            boolean localBoolean5 = this.E == localPlayer;
            boolean localBoolean6 = localBoolean5 && localBoolean4;
            boolean localBoolean7 = localBoolean5 && !localBoolean4;
            String localString5 = (localBoolean3 ? "§aTeam§f " : "") + localString3;
            String localString6 = Math.round(localFloat5) + (localPlayer.getAbsorptionAmount() > 0.0F ? "+" + Math.round(localPlayer.getAbsorptionAmount()) : "") + "HP";
            String localString7 = (localString5.isEmpty() ? "" : " ") + localString6;
            float localFloat7 = localFontRenderer.a(localString4, localDouble2);
            float localFloat8 = localFontRenderer.a(localString5, localDouble2);
            float localFloat9 = localFontRenderer.a(localString7, localDouble2);
            float localFloat10 = localFloat7 + localFloat8 + localFloat9;
            float localFloat11 = 0.0F;
            if (localBoolean5) {
               localFloat11 = localFontRenderer.a(localBoolean6 ? "Friend" : "Aiming", localDouble2);
            }

            float localFloat12 = Math.max(localFloat10, localFloat11);
            float localFloat13 = 1.0F - localPlayer.getHealth() / localPlayer.getMaxHealth();
            float localFloat14 = (float)localFontRenderer.a(true, localDouble2);
            float localFloat15 = localClientVector22.x - localFloat12 / 2.0F - 2.0F;
            float localFloat16 = localClientVector22.x + localFloat12 / 2.0F + 2.0F;
            float localFloat17 = localClientVector22.y - 3.0F;
            float localFloat18 = localClientVector22.y + localFloat14 + 1.0F;
            float localFloat19 = localClientVector22.y - 1.0F;
            float localFloat20 = localFloat19;
            if (localBoolean5) {
               localFloat17 -= localFloat14 + 2.0F;
               localFloat20 = localFloat19 - localFloat14 - 2.0F;
            }

            this.A.add(new Vector4f(localFloat15, localFloat17, localFloat16, localFloat18));
            RenderUtils.c(localGuiGraphics, localFloat15, localFloat17, localFloat16, localFloat18, u);
            RenderUtils.c(localGuiGraphics, localFloat15, localFloat17, localFloat16 - (localFloat12 + 4.0F) * localFloat13, localFloat18, v);
            float localFloat21 = localClientVector22.x - localFloat10 / 2.0F;
            localFontRenderer.a(0.8F);
            if (localBoolean5 && localFloat11 > 0.0F) {
               float localFloat22 = localClientVector22.x - localFloat11 / 2.0F;
               if (localBoolean6) {
                  localFontRenderer.a(localGuiGraphics, "Friend", (double)localFloat22, (double)localFloat20, new Color(85, 255, 85), true, localDouble2);
               } else if (localBoolean7) {
                  localFontRenderer.a(localGuiGraphics, "Aiming", (double)localFloat22, (double)localFloat20, new Color(255, 85, 85), true, localDouble2);
               }
            }

            localFontRenderer.a(localGuiGraphics, localString4, (double)localFloat21, (double)localFloat19, localColor, true, localDouble2);
            localFontRenderer.a(localGuiGraphics, localString5, (double)(localFloat21 + localFloat7), (double)localFloat19, Color.WHITE, true, localDouble2);
            Color localColor2 = a(localFloat5, localPlayer.getMaxHealth());
            localFontRenderer.a(localGuiGraphics, localString7, (double)(localFloat21 + localFloat7 + localFloat8), (double)localFloat19, localColor2, true, localDouble2);
            localFontRenderer.a(1.0F);
            if (this.settingShowPlayerEquipment.getValue()) {
               float localFloat23 = localClientVector22.y - 2.0F;
               if (localBoolean5) {
                  localFloat23 -= localFloat14 + 2.0F;
               }

               this.a(localGuiGraphics, localPlayer, localClientVector22.x, localFloat23);
            }

            localGuiGraphics.pose().popMatrix();
         }
      }

      if (this.settingSharedESP.getValue()) {
         for (NameTagData localNameTagData : this.z) {
            localGuiGraphics.pose().pushMatrix();
            ClientVector2 localClientVector23 = localNameTagData.getScreenPosition();
            float localFloat24 = this.settingScale.getValue();
            FontRenderer localFontRenderer2 = FontRegistry.c;
            double localDouble4 = (double)localFloat24;
            double localDouble5 = minecraft.player.position().distanceTo(localNameTagData.e());
            String localString8 = "[" + String.format(Locale.ROOT, "%.1f", localDouble5) + "m] ";
            Color localColor3 = new Color(160, 160, 160);
            String localString9 = localNameTagData.a() + " §aShared§f";
            String localString10 = Math.round(localNameTagData.b()) + (localNameTagData.d() > 0.0 ? "+" + Math.round(localNameTagData.d()) : "") + "HP";
            String localString11 = " " + localString10;
            float localFloat25 = localFontRenderer2.a(localString8, localDouble4);
            float localFloat26 = localFontRenderer2.a(localString9, localDouble4);
            float localFloat27 = localFontRenderer2.a(localString11, localDouble4);
            float localFloat28 = localFloat25 + localFloat26 + localFloat27;
            double localDouble6 = 1.0 - localNameTagData.b() / localNameTagData.c();
            float localFloat29 = (float)localFontRenderer2.a(true, localDouble4);
            float localFloat30 = localClientVector23.x - localFloat28 / 2.0F - 2.0F;
            float localFloat31 = localClientVector23.x + localFloat28 / 2.0F + 2.0F;
            float localFloat32 = localClientVector23.y - 3.0F;
            float localFloat33 = localClientVector23.y + localFloat29 + 1.0F;
            this.A.add(new Vector4f(localFloat30, localFloat32, localFloat31, localFloat33));
            RenderUtils.c(localGuiGraphics, localFloat30, localFloat32, localFloat31, localFloat33, u);
            RenderUtils.c(localGuiGraphics, localFloat30, localFloat32, (float)((double)localFloat31 - (double)(localFloat28 + 4.0F) * localDouble6), localFloat33, v);
            float localFloat34 = localClientVector23.x - localFloat28 / 2.0F;
            float localFloat35 = localClientVector23.y - 1.0F;
            localFontRenderer2.a(0.8F);
            localFontRenderer2.a(localGuiGraphics, localString8, (double)localFloat34, (double)localFloat35, localColor3, true, localDouble4);
            localFontRenderer2.a(localGuiGraphics, localString9, (double)(localFloat34 + localFloat25), (double)localFloat35, Color.WHITE, true, localDouble4);
            Color localColor4 = a((float)localNameTagData.b(), (float)localNameTagData.c());
            localFontRenderer2.a(localGuiGraphics, localString11, (double)(localFloat34 + localFloat25 + localFloat26), (double)localFloat35, localColor4, true, localDouble4);
            localFontRenderer2.a(1.0F);
            localGuiGraphics.pose().popMatrix();
         }
      }
   }

   private void c(RenderHudEvent paramRenderHudEvent) {
      GuiGraphics localGuiGraphics = paramRenderHudEvent.getGuiGraphics();
      this.A.clear();
      if (this.screenPosition != null) {
         ClientVector2 localClientVector2 = this.screenPosition;
         float localFloat = Math.max(
               80.0F - Mth.sqrt((float)minecraft.player.distanceToSqr((double)this.B.getX() + 0.5, (double)this.B.getY() + 1.75, (double)this.B.getZ() + 0.5)), 0.0F
            )
            * this.settingScale.getValue()
            / 80.0F;
         String localString = "Compass";
         float localFloat2 = FontRegistry.c.a(localString, (double)localFloat);
         double localDouble = FontRegistry.c.a(true, (double)localFloat);
         float localFloat3 = localClientVector2.y - 2.0F;
         float localFloat4 = (float)((double)localClientVector2.y + localDouble);
         this.A.add(new Vector4f(localClientVector2.x - localFloat2 / 2.0F - 2.0F, localFloat3, localClientVector2.x + localFloat2 / 2.0F + 2.0F, localFloat4));
         PolygonClipper.beginMask(false);

         try {
            RenderUtils.c(localGuiGraphics, localClientVector2.x - localFloat2 / 2.0F - 2.0F, localFloat3, localClientVector2.x + localFloat2 / 2.0F + 2.0F, localFloat4, -1);
            PolygonClipper.beginClip(true);
            RenderUtils.c(localGuiGraphics, localClientVector2.x - localFloat2 / 2.0F - 2.0F, localFloat3, localClientVector2.x + localFloat2 / 2.0F + 2.0F, localFloat4, w);
         } finally {
            q();
            PolygonClipper.reset();
         }

         FontRegistry.c.a(0.8F);
         FontRegistry.c.a(localGuiGraphics, localString, (double)(localClientVector2.x - localFloat2 / 2.0F), (double)(localClientVector2.y - 1.0F), Color.WHITE, true, (double)localFloat);
      }

      for (Entry localEntry : this.y.entrySet()) {
         if (localEntry.getKey() != minecraft.player && localEntry.getKey() instanceof Player) {
            Player localPlayer = (Player)localEntry.getKey();
            localGuiGraphics.pose().pushMatrix();
            float localFloat5 = localPlayer.getHealth();
            if (localFloat5 > 20.0F) {
               localPlayer.setHealth(20.0F);
            }

            ClientVector2 localClientVector22 = (ClientVector2)localEntry.getValue();
            String localString2 = localPlayer.getName().getString();
            String localString3 = localString2.replace(minecraft.player.getName().getString(), "§dHidden§7");
            ClientFriendModule localClientFriendModule = (ClientFriendModule)NavenClient.getInstance().getModuleManager().getModule(ClientFriendModule.class);
            if (localClientFriendModule != null && localClientFriendModule.isEnabled()) {
               boolean localBoolean = true;
            } else {
               boolean localBoolean2 = false;
            }

            String localString4 = "";
            if (TeamsModule.a(localPlayer)) {
               localString4 = localString4 + "§aTeam§f | ";
            }

            if (FriendList.a((Entity)localPlayer)) {
               localString4 = localString4 + "§aFriend§f | ";
            }

            if (this.E == localPlayer) {
               localString4 = localString4 + "§cAiming§f | ";
            }

            localString4 = localString4 + localString3;
            localString4 = localString4 + "§f | §c" + Math.round(localFloat5) + (localPlayer.getAbsorptionAmount() > 0.0F ? "+" + Math.round(localPlayer.getAbsorptionAmount()) : "") + "HP";
            float localFloat6 = this.settingScale.getValue();
            float localFloat7 = FontRegistry.c.a(localString4, (double)localFloat6);
            float localFloat8 = 1.0F - localPlayer.getHealth() / localPlayer.getMaxHealth();
            double localDouble2 = FontRegistry.c.a(true, (double)localFloat6);
            this.A.add(new Vector4f(localClientVector22.x - localFloat7 / 2.0F - 2.0F, localClientVector22.y - 2.0F, localClientVector22.x + localFloat7 / 2.0F + 2.0F, (float)((double)localClientVector22.y + localDouble2)));
            RenderUtils.c(localGuiGraphics, localClientVector22.x - localFloat7 / 2.0F - 2.0F, localClientVector22.y - 2.0F, localClientVector22.x + localFloat7 / 2.0F + 2.0F, (float)((double)localClientVector22.y + localDouble2), w);
            RenderUtils.c(
               localGuiGraphics, localClientVector22.x - localFloat7 / 2.0F - 2.0F, localClientVector22.y - 2.0F, localClientVector22.x + localFloat7 / 2.0F + 2.0F - (localFloat7 + 4.0F) * localFloat8, (float)((double)localClientVector22.y + localDouble2), x
            );
            FontRegistry.c.a(0.8F);
            FontRegistry.c.a(localGuiGraphics, localString4, (double)(localClientVector22.x - localFloat7 / 2.0F), (double)(localClientVector22.y - 1.0F), Color.WHITE, true, (double)localFloat6);
            FontRegistry.c.a(1.0F);
            if (this.settingShowPlayerEquipment.getValue()) {
               this.a(localGuiGraphics, localPlayer, localClientVector22.x, localClientVector22.y - 2.0F);
            }

            localGuiGraphics.pose().popMatrix();
         }
      }

      if (this.settingSharedESP.getValue()) {
         for (NameTagData localNameTagData : this.z) {
            localGuiGraphics.pose().pushMatrix();
            ClientVector2 localClientVector23 = localNameTagData.getScreenPosition();
            String localString5 = "§aShared§f | " + localNameTagData.a();
            localString5 = localString5 + "§f | §c" + Math.round(localNameTagData.b()) + (localNameTagData.d() > 0.0 ? "+" + Math.round(localNameTagData.d()) : "") + "HP";
            float localFloat9 = this.settingScale.getValue();
            float localFloat10 = FontRegistry.c.a(localString5, (double)localFloat9);
            double localDouble3 = localNameTagData.c() <= 0.0 ? 20.0 : localNameTagData.c();
            double localDouble4 = 1.0 - localNameTagData.b() / localDouble3;
            double localDouble5 = FontRegistry.c.a(true, (double)localFloat9);
            this.A.add(new Vector4f(localClientVector23.x - localFloat10 / 2.0F - 2.0F, localClientVector23.y - 2.0F, localClientVector23.x + localFloat10 / 2.0F + 2.0F, (float)((double)localClientVector23.y + localDouble5)));
            RenderUtils.c(localGuiGraphics, localClientVector23.x - localFloat10 / 2.0F - 2.0F, localClientVector23.y - 2.0F, localClientVector23.x + localFloat10 / 2.0F + 2.0F, (float)((double)localClientVector23.y + localDouble5), w);
            RenderUtils.c(
               localGuiGraphics,
               localClientVector23.x - localFloat10 / 2.0F - 2.0F,
               localClientVector23.y - 2.0F,
               (float)((double)(localClientVector23.x + localFloat10 / 2.0F + 2.0F) - (double)(localFloat10 + 4.0F) * localDouble4),
               (float)((double)localClientVector23.y + localDouble5),
               x
            );
            FontRegistry.c.a(0.8F);
            FontRegistry.c.a(localGuiGraphics, localString5, (double)(localClientVector23.x - localFloat10 / 2.0F), (double)(localClientVector23.y - 1.0F), Color.WHITE, true, (double)localFloat9);
            FontRegistry.c.a(1.0F);
            localGuiGraphics.pose().popMatrix();
         }
      }
   }

   private static Color a(float paramFloat, float paramFloat2) {
      float localFloat = paramFloat2 <= 0.0F ? 20.0F : paramFloat2;
      float localFloat2 = paramFloat / localFloat;
      localFloat2 = Mth.clamp(localFloat2, 0.0F, 1.0F);
      int localInt;
      int localInt2;
      if (localFloat2 >= 0.5F) {
         float localFloat3 = (localFloat2 - 0.5F) / 0.5F;
         localInt = (int)(255.0F * (1.0F - localFloat3));
         localInt2 = 255;
      } else {
         float localFloat4 = localFloat2 / 0.5F;
         localInt = 255;
         localInt2 = (int)(255.0F * localFloat4);
      }

      return new Color(Mth.clamp(localInt, 0, 255), Mth.clamp(localInt2, 0, 255), 0);
   }

   private void b(float paramFloat) {
      this.y.clear();
      this.z.clear();

      for (Entity localEntity : minecraft.level.entitiesForRendering()) {
         if (localEntity instanceof Player && !localEntity.getName().getString().startsWith("CIT-")) {
            double localDouble = MathUtils.a(paramFloat, localEntity.xo, localEntity.getX());
            double localDouble2 = MathUtils.a(paramFloat, localEntity.yo, localEntity.getY()) + (double)localEntity.getBbHeight() + 0.5;
            double localDouble3 = MathUtils.a(paramFloat, localEntity.zo, localEntity.getZ());
            ClientVector2 localClientVector2 = WorldProjectionUtils.a(localDouble, localDouble2, localDouble3, paramFloat);
            if (a(localClientVector2)) {
               localClientVector2.setY(localClientVector2.getY() - 2.0F);
               this.y.put(localEntity, localClientVector2);
            }
         }
      }

      if (this.settingSharedESP.getValue()) {
         Map localMap = SharedItemTracker.a();

         for (SharedEspData localSharedEspData : (Iterable<SharedEspData>)localMap.values()) {
            double localDouble4 = localSharedEspData.b();
            double localDouble5 = localSharedEspData.c() + (double)minecraft.player.getBbHeight() + 0.5;
            double localDouble6 = localSharedEspData.d();
            ClientVector2 localClientVector22 = WorldProjectionUtils.a(localDouble4, localDouble5, localDouble6, paramFloat);
            if (a(localClientVector22)) {
               localClientVector22.setY(localClientVector22.getY() - 2.0F);
               String localString = localSharedEspData.a();
               this.z.add(new NameTagData(localString, localSharedEspData.e(), localSharedEspData.f(), localSharedEspData.g(), new Vec3(localDouble4, localDouble5, localDouble6), localClientVector22));
            }
         }
      }
   }

   private Boolean s() {
      return this.settingCompassPosition.getValue();
   }

   private Boolean t() {
      return this.settingCompassPosition.getValue();
   }
}

