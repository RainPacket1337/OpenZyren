package a;

import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.AirBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "Scaffold",
   description = "Automatically places blocks under you",
   category = ModuleCategory.MOVEMENT
)
public class ScaffoldModule extends Module {
   public static final List<Block> m = Arrays.asList(
      Blocks.ENCHANTING_TABLE,
      Blocks.OAK_SIGN,
      Blocks.CHEST,
      Blocks.ENDER_CHEST,
      Blocks.TRAPPED_CHEST,
      Blocks.ANVIL,
      Blocks.SAND,
      Blocks.COBWEB,
      Blocks.TORCH,
      Blocks.CRAFTING_TABLE,
      Blocks.FURNACE,
      Blocks.WATER_CAULDRON,
      Blocks.DISPENSER,
      Blocks.STONE_PRESSURE_PLATE,
      Blocks.BAMBOO_PRESSURE_PLATE,
      Blocks.NOTE_BLOCK,
      Blocks.DROPPER,
      Blocks.TNT,
      Blocks.REDSTONE_TORCH,
      Blocks.DAYLIGHT_DETECTOR,
      Blocks.OAK_SIGN,
      Blocks.BIRCH_SIGN,
      Blocks.SPRUCE_SIGN,
      Blocks.JUNGLE_SIGN,
      Blocks.ACACIA_SIGN,
      Blocks.DARK_OAK_SIGN,
      Blocks.MANGROVE_SIGN,
      Blocks.CHERRY_SIGN,
      Blocks.BAMBOO_SIGN,
      Blocks.CRIMSON_SIGN,
      Blocks.WARPED_SIGN,
      Blocks.OAK_HANGING_SIGN,
      Blocks.BIRCH_HANGING_SIGN,
      Blocks.SPRUCE_HANGING_SIGN,
      Blocks.JUNGLE_HANGING_SIGN,
      Blocks.ACACIA_HANGING_SIGN,
      Blocks.DARK_OAK_HANGING_SIGN,
      Blocks.MANGROVE_HANGING_SIGN,
      Blocks.CHERRY_HANGING_SIGN,
      Blocks.BAMBOO_HANGING_SIGN,
      Blocks.CRIMSON_HANGING_SIGN,
      Blocks.WARPED_HANGING_SIGN
   );
   private static final List<Block> o = Arrays.asList(
      Blocks.ANVIL,
      Blocks.AIR,
      Blocks.WATER,
      Blocks.FIRE,
      Blocks.LAVA,
      Blocks.SKELETON_SKULL,
      Blocks.OAK_SIGN,
      Blocks.TRAPPED_CHEST,
      Blocks.CHEST,
      Blocks.ENCHANTING_TABLE,
      Blocks.ENDER_CHEST,
      Blocks.CRAFTING_TABLE,
      Blocks.DAYLIGHT_DETECTOR,
      Blocks.COBWEB,
      Blocks.SHORT_GRASS,
      Blocks.FLOWER_POT,
      Blocks.CHORUS_FLOWER,
      Blocks.SUNFLOWER,
      Blocks.CORNFLOWER,
      Blocks.TORCHFLOWER,
      Blocks.OAK_BUTTON,
      Blocks.ACACIA_BUTTON,
      Blocks.BIRCH_BUTTON,
      Blocks.CRIMSON_BUTTON,
      Blocks.CHERRY_BUTTON,
      Blocks.DARK_OAK_BUTTON,
      Blocks.JUNGLE_BUTTON,
      Blocks.STONE_BUTTON,
      Blocks.WARPED_BUTTON,
      Blocks.SPRUCE_BUTTON,
      Blocks.NOTE_BLOCK,
      Blocks.PLAYER_HEAD
   );
   public ClientVector2 p = new ClientVector2();
   public ClientVector2 q = new ClientVector2();
   public final ModeValue r = ValueBuilder.create(this, "Mode").modes("Telly", "Snap", "Normal").defaultValue(0).build().asMode();
   public final BooleanValue s = ValueBuilder.create(this, "Always Update Rotation").defaultValue(false).build().asBoolean();
   public final FloatValue t = ValueBuilder.create(this, "PlaceTick").defaultValue(1.0F).minimum(1.0F).maximum(5.0F).increment(1.0F).visibleWhen(this::af).build().asFloat();
   public final FloatValue u = ValueBuilder.create(this, "RotationTick").defaultValue(1.0F).minimum(1.0F).maximum(5.0F).increment(1.0F).build().asFloat();
   public final BooleanValue v = ValueBuilder.create(this, "Spoof Item").defaultValue(true).build().asBoolean();
   public final BooleanValue w = ValueBuilder.create(this, "No Swing").defaultValue(false).build().asBoolean();
   public final BooleanValue x = ValueBuilder.create(this, "Eagle").defaultValue(false).build().asBoolean();
   public final BooleanValue y = ValueBuilder.create(this, "Snap").defaultValue(false).build().asBoolean();
   public final BooleanValue z = ValueBuilder.create(this, "No Uptelly").defaultValue(true).build().asBoolean();
   public final BooleanValue settingSlowInitialTurn = ValueBuilder.create(this, "Slow Initial Turn").defaultValue(true).build().asBoolean();
   public final FloatValue settingInitialTurnLimit = ValueBuilder.create(this, "Initial Turn Limit").defaultValue(11.0F).minimum(1.0F).maximum(90.0F).increment(0.5F).visibleWhen(this::ae).build().asFloat();
   public final FloatValue settingRotationLimit = ValueBuilder.create(this, "Rotation Limit").defaultValue(0.0F).minimum(0.0F).maximum(90.0F).increment(0.5F).build().asFloat();
   public final FloatValue settingRotationSpeed = ValueBuilder.create(this, "Rotation Speed").defaultValue(180.0F).minimum(1.0F).maximum(180.0F).increment(1.0F).build().asFloat();
   public final BooleanValue settingGodBridge = ValueBuilder.create(this, "GodBridge").defaultValue(false).visibleWhen(this::ad).build().asBoolean();
   public final BooleanValue settingHeypixelUpTelly = ValueBuilder.create(this, "Heypixel UpTelly").defaultValue(true).visibleWhen(this::ac).build().asBoolean();
   public final BooleanValue settingTellySprint = ValueBuilder.create(this, "Telly Sprint").defaultValue(false).visibleWhen(this::ab).build().asBoolean();
   public final BooleanValue settingSafeMode = ValueBuilder.create(this, "Safe Mode").defaultValue(false).visibleWhen(this::aa).build().asBoolean();
   public final BooleanValue settingTestOnGround = ValueBuilder.create(this, "Test OnGround").defaultValue(false).build().asBoolean();
   public final BooleanValue settingFixRotation = ValueBuilder.create(this, "Fix Rotation").defaultValue(true).build().asBoolean();
   public final BooleanValue settingSlowUpTelly = ValueBuilder.create(this, "SlowUpTelly").defaultValue(false).build().asBoolean();
   public final BooleanValue settingBlockFly = ValueBuilder.create(this, "Block Fly").defaultValue(false).build().asBoolean();
   public final BooleanValue settingAbuseRotation = ValueBuilder.create(this, "Abuse Rotation").defaultValue(true).build().asBoolean();
   public final ModeValue settingBlockSlotMode = ValueBuilder.create(this, "Block Slot Mode").modes("Farthest", "Most Blocks").defaultValue(0).build().asMode();
   public final ModeValue settingJumpMode = ValueBuilder.create(this, "Jump Mode").modes("Parkour", "Normal", "None").defaultValue(1).visibleWhen(this::Z).build().asMode();
   public final FloatValue settingClutchSafeDistance = ValueBuilder.create(this, "Clutch Safe Distance").defaultValue(4.5F).minimum(1.0F).maximum(5.0F).increment(0.25F).build().asFloat();
   public final FloatValue settingEagleTick = ValueBuilder.create(this, "EagleTick").defaultValue(1.0F).minimum(1.0F).maximum(5.0F).increment(1.0F).visibleWhen(this::Y).build().asFloat();
   public final FloatValue settingKeepEagleTick = ValueBuilder.create(this, "KeepEagleTick").defaultValue(1.0F).minimum(1.0F).maximum(5.0F).increment(1.0F).visibleWhen(this::X).build().asFloat();
   public final BooleanValue settingDebug = ValueBuilder.create(this, "Debug").defaultValue(false).build().asBoolean();
   public final BooleanValue settingKeepFoV = ValueBuilder.create(this, "Keep FoV").defaultValue(true).build().asBoolean();
   public final FloatValue settingFov = ValueBuilder.create(this, "Fov").defaultValue(1.1F).minimum(1.0F).maximum(2.1F).increment(0.05F).visibleWhen(this::W).build().asFloat();
   public final BooleanValue settingMark = ValueBuilder.create(this, "Mark").defaultValue(true).build().asBoolean();
   public final FloatValue settingMarkLineColor = ValueBuilder.create(this, "Mark Line Color").defaultValue(1.6777215E7F).minimum(0.0F).maximum(1.6777215E7F).increment(1.0F).visibleWhen(this::V).build().asFloat();
   public final FloatValue settingMarkSideColor = ValueBuilder.create(this, "Mark Side Color").defaultValue(1.6777215E7F).minimum(0.0F).maximum(1.6777215E7F).increment(1.0F).visibleWhen(this::U).build().asFloat();
   public final BooleanValue settingDuplicateRotPlace = ValueBuilder.create(this, "DuplicateRotPlace").defaultValue(true).build().asBoolean();
   public final BooleanValue settingInteractItemBeforePlace = ValueBuilder.create(this, "Interact Item Before Place").defaultValue(false).build().asBoolean();
   public final BooleanValue settingBlockCount = ValueBuilder.create(this, "BlockCount").defaultValue(true).build().asBoolean();
   public final ModeValue settingBlockCountStyle = ValueBuilder.create(this, "BlockCount Style").modes("Retro", "Old").defaultValue(0).visibleWhen(this::T).build().asMode();
   public final FloatValue settingBlockCountYOffset = ValueBuilder.create(this, "BlockCount Y Offset").defaultValue(0.0F).minimum(0.0F).maximum(200.0F).increment(1.0F).visibleWhen(this::S).build().asFloat();
   public final BooleanValue settingHideSnapRotation = ValueBuilder.create(this, "Hide Snap Rotation").defaultValue(false).visibleWhen(ScaffoldModule::R).build().asBoolean();
   public ClientVector2 ae;
   public final BooleanValue settingACABypass = ValueBuilder.create(this, "ACA Bypass").defaultValue(true).build().asBoolean();
   public final BooleanValue settingACARotation = ValueBuilder.create(this, "ACA Rotation").defaultValue(true).visibleWhen(this::Q).build().asBoolean();
   public final FloatValue settingACAYawSpeed = ValueBuilder.create(this, "ACA Yaw Speed").defaultValue(12.0F).minimum(1.0F).maximum(18.0F).increment(0.5F).visibleWhen(this::P).build().asFloat();
   public final FloatValue settingACAPitchSpeed = ValueBuilder.create(this, "ACA Pitch Speed").defaultValue(8.0F).minimum(1.0F).maximum(18.0F).increment(0.5F).visibleWhen(this::O).build().asFloat();
   public final FloatValue settingACATurnSpeed = ValueBuilder.create(this, "ACA Turn Speed").defaultValue(1.0F).minimum(0.1F).maximum(3.0F).increment(0.05F).visibleWhen(this::N).build().asFloat();
   public final BooleanValue settingACAHeadAngle = ValueBuilder.create(this, "ACA Head Angle").defaultValue(true).visibleWhen(this::M).build().asBoolean();
   public final FloatValue settingACAMaxAngle = ValueBuilder.create(this, "ACA Max Angle").defaultValue(89.0F).minimum(30.0F).maximum(89.0F).increment(1.0F).visibleWhen(this::L).build().asFloat();
   public final BooleanValue settingACAFace = ValueBuilder.create(this, "ACA Face").defaultValue(true).visibleWhen(this::K).build().asBoolean();
   public final BooleanValue settingACANoSprint = ValueBuilder.create(this, "ACA No Sprint").defaultValue(true).visibleWhen(this::J).build().asBoolean();
   public final BooleanValue settingACANoJump = ValueBuilder.create(this, "ACA No Jump").defaultValue(false).visibleWhen(this::I).build().asBoolean();
   public final BooleanValue settingACASneak = ValueBuilder.create(this, "ACA Sneak").defaultValue(false).visibleWhen(this::H).build().asBoolean();
   public final BooleanValue settingACAJitter = ValueBuilder.create(this, "ACA Jitter").defaultValue(true).visibleWhen(this::G).build().asBoolean();
   public final FloatValue settingACAJitterRange = ValueBuilder.create(this, "ACA Jitter Range").defaultValue(0.22F).minimum(0.02F).maximum(1.0F).increment(0.02F).visibleWhen(this::F).build().asFloat();
   public final BooleanValue settingACATiming = ValueBuilder.create(this, "ACA Timing").defaultValue(true).visibleWhen(this::E).build().asBoolean();
   public final FloatValue settingACAPlaceDelay = ValueBuilder.create(this, "ACA Place Delay").defaultValue(245.0F).minimum(120.0F).maximum(600.0F).increment(5.0F).visibleWhen(this::D).build().asFloat();
   public final BooleanValue settingACADebug = ValueBuilder.create(this, "ACA Debug").defaultValue(false).build().asBoolean();
   private long av;
   private float aw;
   private float ax;
   private int ay;
   private HeldBlockSelection az;
   private HeldBlockSelection aA;
   private int aB;
   private int aC;
   private int aD = 1;
   private boolean aE;
   private BlockDirectionCandidate aF;
   private BlockDirectionCandidate aG;
   private int aH;
   private double aI;
   private BlockPos aJ;
   private int aK;
   private boolean aL;
   private Rotation aM;
   private Rotation aN;
   private double aO = 0.15;
   private int aP;
   private int aQ;
   private int aR;
   private int aS;
   private int aT;
   private double aU;
   private double aV;
   private float aW;
   private float aX;
   private int aY = -1;
   private static boolean aZ;
   private ClientVector2 a0;
   private long a1;

   public static boolean a(ItemStack paramItemStack) {
      BlockItem localBlockItem;
      Item localItem;
      return paramItemStack != null && !paramItemStack.isEmpty() && (localItem = paramItemStack.getItem()) instanceof BlockItem ? !m.contains((localBlockItem = (BlockItem)localItem).getBlock()) : false;
   }

   @Override
   public void onEnable() {
      this.aQ = 0;
      this.aR = 0;
      if (minecraft.player != null) {
         if (this.settingBlockFly.getValue()) {
            ScaffoldPlacementState.a(true);
         }

         this.aO = MathUtils.a(0.1, 0.2);
         this.aM = new Rotation(minecraft.player.getYRot(), minecraft.player.getXRot());
         this.a0 = null;
         this.a1 = System.currentTimeMillis();
         this.az = new HeldBlockSelection(minecraft.player.getInventory().getSelectedSlot(), InteractionHand.MAIN_HAND);
         this.aP = minecraft.player.getInventory().getSelectedSlot();
         this.aA = null;
         this.aD = Math.max(1, this.x());
         this.aF = null;
         this.aE = true;
         this.aJ = null;
         this.aK = 0;
         this.aL = false;
         this.aN = null;
         this.aS = 0;
         this.aT = 0;
         this.aU = 0.0;
         this.aV = 0.0;
         this.aW = minecraft.player.getYRot();
         this.aX = minecraft.player.getXRot();
         this.aY = -1;
         this.p = new ClientVector2(minecraft.player.getYRot(), minecraft.player.getXRot());
         this.q = new ClientVector2(minecraft.player.getYRot(), minecraft.player.getXRot());
         this.av = 0L;
         this.aw = 0.0F;
         this.ax = 0.0F;
         this.ay = 0;
         aZ = false;
      }
   }

   @Override
   public void onDisable() {
      if (minecraft.player != null) {
         if (this.az != null) {
            InteractionUtils.b(minecraft.player.getInventory(), this.az.b());
         }

         InteractionUtils.b(minecraft.player.getInventory(), this.aP);
         minecraft.options.keyShift.setDown(false);
         aZ = false;
         this.aF = null;
         this.aG = null;
         this.aE = false;
      }
   }

   @Subscribe
   public void onUpdateFov(UpdateFovEvent paramUpdateFovEvent) {
      if (this.settingKeepFoV.getValue() && PlayerMovementUtils.a()) {
         paramUpdateFovEvent.setFov(this.settingFov.getValue() + (float)PlayerMovementUtils.b() * 0.13F);
      }
   }

   @Subscribe
   public void onHeldItemUpdate(HeldItemUpdateEvent paramHeldItemUpdateEvent) {
      if (this.v.getValue() && paramHeldItemUpdateEvent.getHand() == InteractionHand.MAIN_HAND && minecraft.player != null) {
         paramHeldItemUpdateEvent.setItemStack(minecraft.player.getInventory().getItem(this.aP));
      }
   }

   @Subscribe
   public void onRenderWorld(RenderWorldEvent paramRenderWorldEvent) {
      if (this.aJ != null && this.settingMark.getValue()) {
         PoseStack localPoseStack = paramRenderWorldEvent.getPoseStack();
         Vec3 localVec3 = RenderUtils.b();
         AABB localAABB = new AABB(this.aJ).move(-localVec3.x, -localVec3.y, -localVec3.z);
         int localInt = (int)this.settingMarkLineColor.getValue();
         int localInt2 = (int)this.settingMarkSideColor.getValue();
         WorldShapeRenderer.b(localPoseStack, localAABB, (float)(localInt >> 16 & 0xFF) / 255.0F, (float)(localInt >> 8 & 0xFF) / 255.0F, (float)(localInt & 0xFF) / 255.0F, 0.5882353F);
         WorldShapeRenderer.a(localPoseStack, localAABB, (float)(localInt2 >> 16 & 0xFF) / 255.0F, (float)(localInt2 >> 8 & 0xFF) / 255.0F, (float)(localInt2 & 0xFF) / 255.0F, 0.27450982F);
      }
   }

   @Subscribe
   public void onRenderHud(RenderHudEvent paramRenderHudEvent) {
      if (this.isEnabled() && minecraft.player != null && this.settingBlockCount.getValue()) {
         int localInt = Math.max(0, this.x());
         if (localInt > this.aD) {
            this.aD = localInt;
         }

         float localFloat = Mth.clamp((float)localInt / (float)this.aD, 0.0F, 1.0F);
         float localFloat2 = (float)minecraft.getWindow().getGuiScaledWidth() / 2.0F;
         float localFloat3 = (float)minecraft.getWindow().getGuiScaledHeight() / 2.0F;
         float localFloat4 = localFloat3 + 15.0F + this.settingBlockCountYOffset.getValue();
         GuiGraphics localGuiGraphics = paramRenderHudEvent.getGuiGraphics();
         if (this.settingBlockCountStyle.isMode("Old")) {
            String localString = localInt + " Blocks";
            int localInt2 = Math.round(localFloat2 - (float)minecraft.font.width(localString) / 2.0F);
            localGuiGraphics.drawString(minecraft.font, localString, localInt2, Math.round(localFloat4), this.c(localInt), true);
            this.aC = localInt;
            this.aB = localInt;
         } else {
            if (this.settingBlockCountStyle.isMode("Retro") && FontRegistry.a != null) {
               ItemStack localItemStack = this.v();
               float localFloat5 = 1.0F;
               float localFloat6 = 26.0F * localFloat5;
               float localFloat7 = 5.0F * localFloat5;
               float localFloat8 = 5.0F * localFloat5;
               float localFloat9 = 18.0F * localFloat5;
               float localFloat10 = 4.0F * localFloat5;
               float localFloat11 = 10.0F * localFloat5;
               float localFloat12 = 10.0F * localFloat5;
               float localFloat13 = localFloat12 / 32.0F;
               float localFloat14 = localFloat11 / 32.0F;
               String localString2 = "Blocks";
               String localString3 = String.valueOf(localInt);
               float localFloat15 = 3.0F * localFloat5;
               float localFloat16 = FontRegistry.a.a(localString2, (double)localFloat13);
               float localFloat17 = FontRegistry.a.a(localString3, (double)localFloat14);
               float localFloat18 = localFloat16 + localFloat15 + localFloat17;
               float localFloat19 = localFloat10 + localFloat9 + localFloat8 + localFloat18 + localFloat8;
               float localFloat20 = localFloat2 - localFloat19 / 2.0F;
               int localInt3 = new Color(0, 0, 0, 90).getRGB();
               int localInt4 = new Color(255, 255, 255, 90).getRGB();
               float localFloat21 = localFloat20 + localFloat10 + localFloat9 + localFloat8;
               float localFloat22 = localFloat20 + localFloat19 - localFloat8;
               float localFloat23 = Math.max(0.0F, localFloat22 - localFloat21);
               float localFloat24 = localFloat21 + Math.max(0.0F, (localFloat23 - localFloat18) / 2.0F);
               float localFloat25 = localFloat4 + (localFloat6 - localFloat11) / 2.0F;
               RenderUtils.b(localGuiGraphics, localFloat20, localFloat4, localFloat19, localFloat6, localFloat7, localInt3);
               FontRegistry.a.a(localGuiGraphics, localString2, (double)localFloat24, (double)localFloat25, new Color(220, 220, 220), false, (double)localFloat13);
               FontRegistry.a.a(localGuiGraphics, localString3, (double)(localFloat24 + localFloat16 + localFloat15), (double)localFloat25, new Color(this.c(localInt), true), false, (double)localFloat14);
               int localInt5;
               if (localFloat > 0.0F && (localInt5 = (int)(localFloat20 + localFloat19 * localFloat)) > (int)localFloat20) {
                  localGuiGraphics.enableScissor((int)localFloat20, (int)localFloat4, localInt5, (int)(localFloat4 + localFloat6));
                  RenderUtils.b(localGuiGraphics, localFloat20, localFloat4, localFloat19, localFloat6, localFloat7, localInt4);
                  FontRegistry.a.a(localGuiGraphics, localString2, (double)localFloat24, (double)localFloat25, new Color(0, 0, 0, 204), false, (double)localFloat13);
                  FontRegistry.a.a(localGuiGraphics, localString3, (double)(localFloat24 + localFloat16 + localFloat15), (double)localFloat25, new Color(this.e(localInt), true), false, (double)localFloat14);
                  localGuiGraphics.disableScissor();
               }

               if (!localItemStack.isEmpty()) {
                  localGuiGraphics.renderItem(localItemStack, (int)(localFloat20 + localFloat10), (int)(localFloat4 + (localFloat6 - 16.0F) / 2.0F));
               }
            }

            this.aC = localInt;
            this.aB = localInt;
         }
      }
   }

   @Subscribe
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
      if (paramClientTickEvent.getPhase() == EventPhase.POST) {
         if (this.settingBlockFly.getValue() && ScaffoldPlacementState.b > 16) {
            ScaffoldPlacementState.b(true);
         }
      } else if (minecraft.player != null && minecraft.level != null && minecraft.screen == null) {
         this.setSuffix(this.r.getValue());
         BlockRaycastUtils.a();
         if (this.r.isMode("Telly") && !this.settingTellySprint.getValue()) {
            if (minecraft.options.keySprint.isDown()) {
               minecraft.options.keySprint.setDown(false);
            }

            if (minecraft.player.isSprinting()) {
               minecraft.player.setSprinting(false);
            }
         }

         aZ = false;
         if (minecraft.player.onGround()) {
            this.aS++;
            this.aT = 0;
         } else {
            this.aT++;
            this.aS = 0;
         }

         this.aA = null;
         if (c(minecraft.player.getOffhandItem()) && this.a(minecraft.player.getOffhandItem().getItem())) {
            this.aA = new HeldBlockSelection(40, InteractionHand.OFF_HAND);
         }

         if (this.aA == null && !this.settingBlockSlotMode.isMode("Most Blocks") && c(minecraft.player.getMainHandItem()) && this.a(minecraft.player.getMainHandItem().getItem())) {
            this.aA = new HeldBlockSelection(minecraft.player.getInventory().getSelectedSlot(), InteractionHand.MAIN_HAND);
         }

         int localInt;
         if (this.aA == null && (localInt = this.t()) != -1) {
            this.aA = new HeldBlockSelection(localInt, InteractionHand.MAIN_HAND);
         }

         if (this.aA != null && !this.aA.a()) {
            if (minecraft.player.onGround()) {
               this.aI = Math.floor(minecraft.player.getY() - 1.0);
            }

            if (minecraft.options.keyJump.isDown()) {
               this.aI = (double)(minecraft.player.getBlockY() - 1);
            }

            BlockDirectionCandidate localBlockDirectionCandidate = BlockRaycastUtils.a(
                  minecraft.level
                     .getBlockState(
                        BlockPos.containing((double)Mth.floor(minecraft.player.getX()), (double)Mth.floor(minecraft.player.getY()), (double)Mth.floor(minecraft.player.getZ()))
                     )
               )
               ? this.b(BlockPos.containing((double)Mth.floor(minecraft.player.getX()), this.aI, (double)Mth.floor(minecraft.player.getZ())))
               : null;
            if (localBlockDirectionCandidate != null) {
               this.aF = localBlockDirectionCandidate;
            }

            this.aG = localBlockDirectionCandidate;
            if (this.r.isMode("Normal")) {
               this.aE = true;
            } else if (this.r.isMode("Snap")) {
               this.aE = this.g(1);
            } else {
               boolean localBoolean = this.aE = this.aT >= (int)this.t.getValue();
               if (this.settingSafeMode.getValue() && this.settingTestOnGround.getValue() && !this.aE && minecraft.options.keyJump.isDown()) {
                  boolean localBoolean2 = this.aE = this.aS == 1;
               }
            }

            if (this.aA.c() == InteractionHand.MAIN_HAND) {
               InteractionUtils.b(minecraft.player.getInventory(), this.aA.b());
            }

            PlayerMotionSimulation localPlayerMotionSimulation = new PlayerMotionSimulation(minecraft.player);
            boolean localBoolean3 = true;
            localPlayerMotionSimulation.a(1);
            Vec3 localVec3 = localPlayerMotionSimulation.g();
            localPlayerMotionSimulation.a(1);
            BlockDirectionCandidate localBlockDirectionCandidate2 = this.b(BlockPos.containing((double)Mth.floor(minecraft.player.getX()), (double)(minecraft.player.getBlockY() - 1), (double)Mth.floor(minecraft.player.getZ())));
            boolean localBoolean4 = false;
            if (localBlockDirectionCandidate2 != null) {
               if (this.settingSafeMode.getValue() && this.settingTestOnGround.getValue() && this.aS == 1 && minecraft.options.keyJump.isDown()) {
                  localBoolean4 = true;
               }

               if (localVec3.distanceTo(Vec3.atCenterOf(localBlockDirectionCandidate2.j())) >= (double)this.settingClutchSafeDistance.getValue() || (double)localBlockDirectionCandidate2.j().getY() > localPlayerMotionSimulation.b) {
                  this.aE = true;
                  localBoolean3 = false;
                  this.aF = localBlockDirectionCandidate2;
                  this.aG = localBlockDirectionCandidate2;
               }
            }

            if (this.aF != null) {
               AABB localAABB = new AABB(this.aF.j()).setMinY((double)this.aF.j().getY() - 1.0).setMaxY((double)this.aF.j().getY() + 1.0);
               if ((double)this.aF.j().getY() > localPlayerMotionSimulation.b && !localAABB.contains(minecraft.player.position())) {
                  this.aE = true;
                  localBoolean3 = false;
                  this.aI = (double)(minecraft.player.getBlockY() - 1);
                  this.aG = this.aF = this.b(BlockPos.containing((double)Mth.floor(minecraft.player.getX()), Math.floor(this.aI), (double)Mth.floor(minecraft.player.getZ())));
               }
            }

            if (!localBoolean3 && this.aH < 8) {
               if (this.settingDebug.getValue() && this.aH == 1) {
                  ChatMessages.a("working");
               }

               aZ = true;
               this.aH++;
            } else {
               this.aH = 0;
            }

            if (this.z()) {
               if (this.settingACANoSprint.getValue() && minecraft.player.isSprinting()) {
                  minecraft.player.setSprinting(false);
               }

               if (this.settingACASneak.getValue() && !minecraft.options.keyShift.isDown()) {
                  minecraft.options.keyShift.setDown(true);
               }
            }

            this.aN = this.b(localBoolean4);
            if (this.aN != null) {
               if (this.settingDuplicateRotPlace.getValue()) {
                  this.aN.b(this.aN.e() - e(0.001F, 0.003F));
                  this.aN.a(this.aN.d() - e(1.0E-4F, 3.0E-4F));

                  do {
                     this.aN.b(this.aN.e() - e(0.001F, 0.003F));
                  } while (this.aN.e() > 90.0F);

                  if (this.aN.e() < -90.0F) {
                     this.aN.b(-90.0F);
                  }
               }

               if (this.settingFixRotation.getValue() && this.aN != null) {
                  this.aN.a(Float.valueOf(((Double)minecraft.options.sensitivity().get()).floatValue()));
               }

               if (this.A()) {
                  this.aN = this.a(this.aN, this.aW, this.aX);
               }

               this.aN = this.a(this.aN);
               if (a(this.aF, this.aN)) {
                  aZ = false;
                  this.aH = 0;
               }

               ClientVector2 localClientVector2 = this.a(new ClientVector2(this.aN.d(), this.aN.e()));
               if (this.p == null) {
                  this.p = new ClientVector2(localClientVector2.x, localClientVector2.y);
               } else {
                  this.p.a(localClientVector2.x, localClientVector2.y);
               }

               this.q.a(localClientVector2.x, localClientVector2.y);
               RotationManager.a(new ClientVector2(localClientVector2.x, localClientVector2.y));
               RotationManager.g = true;
               if (this.aF != null) {
                  if (minecraft.player.isSpectator()) {
                     this.setEnabled(false);
                  }

                  if (!this.r.isMode("Telly") && this.aL) {
                     this.aK++;
                     if (this.aK == (int)this.settingEagleTick.getValue() && !minecraft.options.keyShift.isDown()) {
                        minecraft.options.keyShift.setDown(true);
                     }

                     if (this.aK == (int)this.settingEagleTick.getValue() + (int)this.settingKeepEagleTick.getValue()) {
                        minecraft.options.keyShift.setDown(false);
                        this.aL = false;
                        this.aK = 0;
                     }
                  }
               }
            }
         } else {
            this.aF = null;
            this.aG = null;
            this.aE = false;
            this.p = null;
         }
      } else {
         this.p = null;
         this.aE = false;
      }
   }

   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (paramMovementPacketEvent.getPhase() == EventPhase.POST && minecraft.player != null) {
         this.aU = (double)Math.abs(paramMovementPacketEvent.getPitch() - this.aX);
         this.aW = paramMovementPacketEvent.getYaw();
         this.aX = paramMovementPacketEvent.getPitch();
         if (this.settingAbuseRotation.getValue() && this.aN != null && !this.A()) {
            this.a(30.0F, this.aN.d());
         }

         this.q();
      }
   }

   @Subscribe
   public void onClick(ClickEvent paramClickEvent) {
      if (minecraft.player != null && minecraft.level != null && minecraft.screen == null && !minecraft.player.isUsingItem() && this.aF != null && this.aA != null && !this.aA.a() && this.aE) {
         paramClickEvent.setCancelled(true);
         this.q();
      }
   }

   @Subscribe
   public void onMoveInput(MoveInputEvent paramMoveInputEvent) {
      if (this.aA != null
         && !this.aA.a()
         && this.aS > (this.settingHeypixelUpTelly.getValue() && this.settingSafeMode.getValue() && !this.settingTestOnGround.getValue() ? 1 : 0)
         && !minecraft.options.keyJump.isDown()
         && PlayerMovementUtils.a()
         && this.r.isMode("Telly")) {
         if (this.settingJumpMode.isMode("Normal")) {
            this.c();
         } else if (this.settingJumpMode.isMode("Parkour")) {
            double localDouble = Math.toRadians((double)minecraft.player.getYRot());
            double localDouble2 = -Math.sin(localDouble);
            double localDouble3 = Math.cos(localDouble);
            BlockPos localBlockPos = BlockPos.containing((double)((int)(minecraft.player.getX() + localDouble2)), minecraft.player.getY() - 0.1, (double)((int)(minecraft.player.getZ() + localDouble3)));
            BlockPos localBlockPos2 = BlockPos.containing(
               (double)((int)(minecraft.player.getX() + localDouble2 * 2.0)), minecraft.player.getY() - 0.1, (double)((int)(minecraft.player.getZ() + localDouble3 * 2.0))
            );
            if (minecraft.level.getBlockState(localBlockPos).getBlock() instanceof AirBlock || minecraft.level.getBlockState(localBlockPos2).getBlock() instanceof AirBlock) {
               this.c();
            }
         }

         if (this.x.getValue() && this.r.isMode("Telly")) {
            this.aL = true;
            this.aK = 0;
         }
      }

      if (this.r.isMode("Telly") && this.x.getValue()) {
         paramMoveInputEvent.setSneaking(this.aQ % 4 == 0);
      }

      if (this.z() && this.settingACANoJump.getValue() && this.aF != null && this.aE) {
         paramMoveInputEvent.setJumping(false);
      }

      if (aZ) {
         boolean localBoolean = this.r.isMode("Telly") && (minecraft.options.keySprint.isDown() || minecraft.player.isSprinting());
         if (!localBoolean) {
            paramMoveInputEvent.setForward(0.0F);
            paramMoveInputEvent.setStrafe(0.0F);
         }
      }

      if (this.aS == 1 && this.settingTestOnGround.getValue() && this.settingHeypixelUpTelly.getValue() && !this.z.getValue() && this.settingSafeMode.getValue() && minecraft.options.keyJump.isDown()) {
         paramMoveInputEvent.setForward(paramMoveInputEvent.getForward() * 0.2F);
         paramMoveInputEvent.setStrafe(paramMoveInputEvent.getStrafe() * 0.2F);
      }
   }

   private void c() {
      if (minecraft.player != null && minecraft.player.onGround()) {
         Vec3 localVec3 = minecraft.player.getDeltaMovement();
         double localDouble = 0.42;
         minecraft.player.setDeltaMovement(localVec3.x, Math.max(localDouble, localVec3.y), localVec3.z);
         if (minecraft.player.isSprinting()) {
            float localFloat = minecraft.player.getYRot() * (float) (Math.PI / 180.0);
            minecraft.player.setDeltaMovement(minecraft.player.getDeltaMovement().add((double)(-Mth.sin(localFloat)) * 0.2, 0.0, (double)Mth.cos(localFloat) * 0.2));
         }
      }
   }

   private ClientVector2 a(ClientVector2 paramClientVector2) {
      if (paramClientVector2 == null) {
         return null;
      } else {
         float localFloat = this.settingRotationLimit.getValue();
         if (this.settingSlowInitialTurn.getValue() && System.currentTimeMillis() - this.a1 <= 2500L) {
            float localFloat2 = this.settingInitialTurnLimit.getValue();
            localFloat = localFloat > 0.5F ? Math.min(localFloat, localFloat2) : localFloat2;
         }

         if (localFloat <= 0.5F) {
            this.a0 = null;
            return new ClientVector2(paramClientVector2.x, paramClientVector2.y);
         } else if (this.a0 == null) {
            this.a0 = new ClientVector2(paramClientVector2.x, paramClientVector2.y);
            return new ClientVector2(paramClientVector2.x, paramClientVector2.y);
         } else {
            float localFloat3 = Mth.wrapDegrees(paramClientVector2.x - this.a0.x);
            float localFloat4 = paramClientVector2.y - this.a0.y;
            double localDouble = Math.hypot((double)localFloat3, (double)localFloat4);
            if (localDouble < 1.0E-4) {
               this.a0 = new ClientVector2(paramClientVector2.x, paramClientVector2.y);
               return new ClientVector2(paramClientVector2.x, paramClientVector2.y);
            } else {
               float localFloat5 = (float)Math.min((double)localFloat, localDouble);
               this.a0 = new ClientVector2(Mth.wrapDegrees(this.a0.x + localFloat3 / (float)localDouble * localFloat5), Mth.clamp(this.a0.y + localFloat4 / (float)localDouble * localFloat5, -90.0F, 90.0F));
               return new ClientVector2(this.a0.x, this.a0.y);
            }
         }
      }
   }

   private Rotation a(Rotation paramRotation) {
      if (paramRotation == null) {
         return null;
      } else {
         float localFloat = this.settingRotationSpeed.getValue();
         if (localFloat >= 179.5F) {
            return paramRotation;
         } else {
            float localFloat2 = this.a0 != null ? this.a0.x : this.aW;
            float localFloat3 = this.a0 != null ? this.a0.y : this.aX;
            float localFloat4 = Mth.wrapDegrees(paramRotation.d() - localFloat2);
            float localFloat5 = paramRotation.e() - localFloat3;
            double localDouble = Math.hypot((double)localFloat4, (double)localFloat5);
            if (!(localDouble <= (double)localFloat) && !(localDouble < 1.0E-4)) {
               float localFloat6 = Mth.wrapDegrees(localFloat2 + (float)((double)localFloat4 / localDouble * (double)localFloat));
               float localFloat7 = Mth.clamp(localFloat3 + (float)((double)localFloat5 / localDouble * (double)localFloat), -90.0F, 90.0F);
               return new Rotation(localFloat6, localFloat7);
            } else {
               return paramRotation;
            }
         }
      }
   }

   private Rotation b(boolean paramBoolean) {
      Rotation localRotation = this.aF != null ? a(this.aF.j(), this.aF.k(), this.aW, this.aX) : null;
      if (localRotation == null) {
         localRotation = this.r.isMode("Telly")
            ? new Rotation(this.aW, this.aX)
            : (
               d(minecraft.player.getYRot() + 100.0F, this.aW) < d(minecraft.player.getYRot() - 100.0F, this.aW)
                  ? new Rotation(minecraft.player.getYRot() + 100.0F, this.aX)
                  : new Rotation(minecraft.player.getYRot() - 100.0F, this.aX)
            );
      }

      if (aZ && this.aF != null) {
         return a(this.aF.j(), this.aF.k(), this.aW, this.aX);
      } else {
         double localDouble = (double)c(localRotation.d(), this.aW);
         if (this.r.isMode("Telly")) {
            if (minecraft.options.keyJump.isDown() && this.z.getValue()) {
               return localRotation;
            }

            if (minecraft.options.keyJump.isDown() && this.settingSlowUpTelly.getValue()) {
               this.aR++;
               if (this.aR % 2 == 0) {
                  return localRotation;
               }
            }

            if (!this.settingHeypixelUpTelly.getValue() || this.aT >= (int)this.u.getValue() && !this.settingSafeMode.getValue()) {
               if (this.y.getValue() && minecraft.options.keyJump.isDown() ? this.aG == null || this.aT < (int)this.u.getValue() : this.aT < (int)this.u.getValue()) {
                  return new Rotation(minecraft.player.getYRot(), 85.0F + (float)Math.random());
               }
            } else if (this.aS > 0) {
               if (!this.settingSafeMode.getValue() || this.settingTestOnGround.getValue() && !minecraft.options.keyJump.isDown()) {
                  return new Rotation(minecraft.player.getYRot(), 75.5F);
               }

               switch (this.aS) {
                  case 1:
                     if (!paramBoolean) {
                        localRotation.a(this.aW + b((float)localDouble, (float)(localDouble / 2.0)));
                        localRotation.b(75.5F);
                     } else if (this.aF != null) {
                        localRotation = a(this.aF.j(), this.aF.k(), minecraft.player.getYRot(), this.aX);
                     }
                     break;
                  case 2:
                     return new Rotation(minecraft.player.getYRot(), 75.5F);
               }
            } else {
               float localFloat = this.aT == 1 ? 80.0F : 50.0F;
               localRotation.a(this.aW + b((float)localDouble, localFloat - e(0.001F, 0.005F)));
            }
         }

         if (this.aM != null && this.aF != null && BlockRaycastUtils.a(minecraft.player, this.aM.d(), this.aM.e(), this.aF.j(), this.aF.k(), true)) {
            return this.aM;
         } else if (this.aF != null && !this.s.getValue() && this.aT >= (int)this.u.getValue() && !a(this.aF, localRotation) && this.aT >= (int)this.u.getValue()) {
            this.aM.a(this.aM.d() + (float)Math.random());
            return this.aM;
         } else {
            this.aM = localRotation;
            return localRotation;
         }
      }
   }

   private void q() {
      if (!InteractionUtils.b()) {
         BlockHitResult localBlockHitResult;
         Rotation localRotation;
         if (this.aF != null
            && !this.r()
            && minecraft.player != null
            && minecraft.gameMode != null
            && !minecraft.player.isUsingItem()
            && (localRotation = this.s()) != null
            && this.aE
            && this.aA != null
            && !this.aA.a()
            && (localBlockHitResult = BlockRaycastUtils.a(localRotation.d(), localRotation.e())) != null
            && BlockRaycastUtils.a(minecraft.player, localRotation.d(), localRotation.e(), this.aF.j(), this.aF.k(), true)) {
            if (!this.C()) {
               return;
            }

            if (this.aY != minecraft.player.tickCount) {
               if (this.aA.c() == InteractionHand.MAIN_HAND) {
                  InteractionUtils.b(minecraft.player.getInventory(), this.aA.b());
               }

               if (this.settingDuplicateRotPlace.getValue() && this.aU > 2.0 && Math.abs(this.aU - this.aV) < 1.0E-4) {
                  return;
               }

               this.aY = minecraft.player.tickCount;
               if (this.settingBlockFly.getValue()) {
                  if (!ScaffoldPlacementState.a) {
                     ScaffoldPlacementState.a();
                  }

                  if (this.aQ == 0) {
                     PacketMonitor.a(new ServerboundPlayerActionPacket(Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ZERO, Direction.DOWN));
                     ScaffoldFlags.a = true;
                  }
               }

               if (this.settingInteractItemBeforePlace.getValue()) {
                  InteractionUtils.b(minecraft.gameMode, minecraft.player, InteractionHand.MAIN_HAND);
               }

               InteractionResult localInteractionResult = InteractionUtils.b(minecraft.gameMode, minecraft.player, this.aA.c(), localBlockHitResult);
               ScaffoldFlags.b = true;
               if (localInteractionResult == InteractionResult.SUCCESS) {
                  this.aQ++;
                  this.av = System.currentTimeMillis();
                  if (this.settingACADebug.getValue()) {
                     this.d("ACA | dYaw " + String.format("%.3f", this.aw) + " dPitch " + String.format("%.3f", this.ax) + " blocked " + this.ay);
                  }

                  this.aJ = this.aF.j().relative(this.aF.k());
                  if (this.aU > 0.0) {
                     this.aV = this.aU;
                  }

                  if (this.w.getValue()) {
                     if (minecraft.getConnection() != null) {
                        minecraft.getConnection().send(new ServerboundSwingPacket(this.aA.c()));
                     }
                  } else {
                     minecraft.player.swing(this.aA.c());
                  }
               }
            }
         }
      }
   }

   private boolean r() {
      try {
         return NavenClient.getInstance().getModuleManager().getModule(BlinkModule.class).isEnabled();
      } catch (Exception caughtException) {
         return false;
      }
   }

   private Rotation s() {
      return this.p == null ? null : new Rotation(this.p.x, this.p.y);
   }

   private boolean a(Item paramItem) {
      BlockItem localBlockItem;
      return paramItem instanceof BlockItem && !m.contains((localBlockItem = (BlockItem)paramItem).getBlock());
   }

   private int t() {
      if (this.settingBlockSlotMode.isMode("Most Blocks")) {
         return this.u();
      } else {
         int localInt = -1;

         for (int index = 0; index <= 8; index++) {
            ItemStack localItemStack = minecraft.player.getInventory().getItem(index);
            if (c(localItemStack) && this.a(localItemStack.getItem())) {
               localInt = index;
            }
         }

         return localInt;
      }
   }

   private int u() {
      int localInt = minecraft.player.getInventory().getSelectedSlot();
      int localInt2 = -1;
      int localInt3 = -1;
      ItemStack localItemStack = minecraft.player.getInventory().getItem(localInt);
      if (c(localItemStack) && this.a(localItemStack.getItem())) {
         localInt2 = localInt;
         localInt3 = localItemStack.getCount();
      }

      for (int index = 0; index <= 8; index++) {
         ItemStack localItemStack2 = minecraft.player.getInventory().getItem(index);
         if (c(localItemStack2) && this.a(localItemStack2.getItem()) && localItemStack2.getCount() > localInt3) {
            localInt2 = index;
            localInt3 = localItemStack2.getCount();
         }
      }

      return localInt2;
   }

   private ItemStack v() {
      if (minecraft.player == null) {
         return ItemStack.EMPTY;
      } else {
         ItemStack localItemStack = minecraft.player.getMainHandItem();
         if (this.b(localItemStack)) {
            return localItemStack;
         } else {
            ItemStack localItemStack2 = minecraft.player.getOffhandItem();
            return this.b(localItemStack2) ? localItemStack2 : ItemStack.EMPTY;
         }
      }
   }

   private boolean b(ItemStack paramItemStack) {
      return paramItemStack != null && !paramItemStack.isEmpty() ? this.a(paramItemStack.getItem()) : false;
   }

   private int c(int paramInt) {
      if (paramInt < 16) {
         return new Color(255, 80, 80).getRGB();
      } else {
         return paramInt < 32 ? new Color(255, 220, 80).getRGB() : Color.WHITE.getRGB();
      }
   }

   private int e(int paramInt) {
      if (paramInt < 16) {
         return new Color(255, 80, 80).getRGB();
      } else {
         return paramInt < 32 ? new Color(255, 220, 80).getRGB() : Color.BLACK.getRGB();
      }
   }

   public int w() {
      int localInt = 0;

      for (int index = 9; index < 45; index++) {
         if (minecraft.player == null) {
            return -1;
         }

         ItemStack localItemStack = minecraft.player.getInventory().getItem(index);
         BlockItem localBlockItem;
         Item localItem;
         if (localItemStack.isStackable() && (localItem = localItemStack.getItem()) instanceof BlockItem && this.a(localBlockItem = (BlockItem)localItem)) {
            localInt += localItemStack.getCount();
         }
      }

      return localInt;
   }

   public int x() {
      if (minecraft.player == null) {
         return 0;
      } else {
         int localInt = 0;

         for (int index = 0; index <= 8; index++) {
            ItemStack localItemStack = minecraft.player.getInventory().getItem(index);
            BlockItem localBlockItem;
            Item localItem;
            if (!localItemStack.isEmpty() && (localItem = localItemStack.getItem()) instanceof BlockItem && this.a(localBlockItem = (BlockItem)localItem)) {
               localInt += localItemStack.getCount();
            }
         }

         ItemStack localItemStack2 = minecraft.player.getOffhandItem();
         Item localItem2;
         if (!localItemStack2.isEmpty() && (localItem2 = localItemStack2.getItem()) instanceof BlockItem && this.a((BlockItem)localItem2)) {
            localInt += localItemStack2.getCount();
         }

         return localInt;
      }
   }

   private BlockDirectionCandidate b(BlockPos paramBlockPos) {
      BlockDirectionCandidate localBlockDirectionCandidate;
      if (this.f(paramBlockPos) == null) {
         BlockPos localBlockPos = this.y();
         if (localBlockPos == null) {
            return null;
         }

         Direction localDirection = this.c(localBlockPos);
         if (localDirection == null) {
            return null;
         }

         localBlockDirectionCandidate = new BlockDirectionCandidate(localBlockPos, localDirection);
      } else {
         localBlockDirectionCandidate = this.f(paramBlockPos);
      }

      return BlockRaycastUtils.a(minecraft.level.getBlockState(localBlockDirectionCandidate.j().relative(localBlockDirectionCandidate.k()))) ? localBlockDirectionCandidate : null;
   }

   private Direction c(BlockPos paramBlockPos) {
      ArrayList<BlockDirectionCandidate> localArrayList = new ArrayList<>();
      BlockPos localBlockPos = BlockPos.containing((double)Mth.floor(minecraft.player.getX()), (double)Mth.floor(minecraft.player.getY()), (double)Mth.floor(minecraft.player.getZ()));
      if (this.d(paramBlockPos.east()) && !paramBlockPos.east().equals(localBlockPos)) {
         localArrayList.add(new BlockDirectionCandidate(paramBlockPos.east(), Direction.EAST));
      }

      if (this.d(paramBlockPos.north()) && !paramBlockPos.north().equals(localBlockPos)) {
         localArrayList.add(new BlockDirectionCandidate(paramBlockPos.north(), Direction.NORTH));
      }

      if (this.d(paramBlockPos.south()) && !paramBlockPos.south().equals(localBlockPos)) {
         localArrayList.add(new BlockDirectionCandidate(paramBlockPos.south(), Direction.SOUTH));
      }

      if (this.d(paramBlockPos.west()) && !paramBlockPos.west().equals(localBlockPos)) {
         localArrayList.add(new BlockDirectionCandidate(paramBlockPos.west(), Direction.WEST));
      }

      if (localArrayList.isEmpty()) {
         return null;
      } else {
         Vec3 localVec3 = minecraft.player.getDeltaMovement();
         double localDouble = Math.hypot(localVec3.x, localVec3.z);
         if (localDouble > 0.05) {
            localArrayList.removeIf(candidate -> ScaffoldModule.a(localVec3, localDouble, candidate));
            if (localArrayList.isEmpty()) {
               return null;
            }
         }

         if (this.B()) {
            localArrayList.removeIf(this::b);
            if (localArrayList.isEmpty()) {
               return null;
            }
         }

         localArrayList.sort(Comparator.comparingDouble(candidate -> ScaffoldModule.a(localBlockPos, candidate)));
         localArrayList.removeIf(ScaffoldModule::a);
         return ((BlockDirectionCandidate)localArrayList.getFirst()).k();
      }
   }

   private BlockPos y() {
      BlockPos localBlockPos = BlockPos.containing((double)Mth.floor(minecraft.player.getX()), (double)Mth.floor(minecraft.player.getY()), (double)Mth.floor(minecraft.player.getZ()));
      ArrayList<BlockPos> localArrayList = new ArrayList<>();
      Map localMap = this.f(5);

      for (Entry localEntry : (Iterable<Entry>)localMap.entrySet()) {
         if (this.g((BlockPos)localEntry.getKey())) {
            localArrayList.add((BlockPos)localEntry.getKey());
         }
      }

      localArrayList.removeIf(candidate -> ScaffoldModule.b(localBlockPos, candidate));
      if (localArrayList.isEmpty()) {
         return null;
      } else {
         localArrayList.sort(Comparator.comparingDouble(candidate -> ScaffoldModule.a(localBlockPos, candidate)));
         return (BlockPos)localArrayList.getFirst();
      }
   }

   public boolean d(BlockPos paramBlockPos) {
      return BlockRaycastUtils.a(minecraft.level.getBlockState(paramBlockPos));
   }

   public float a(Entity paramEntity, BlockPos paramBlockPos) {
      float localFloat = (float)(paramEntity.getX() - (double)paramBlockPos.getX());
      float localFloat2 = (float)(paramEntity.getY() - (double)paramBlockPos.getY());
      float localFloat3 = (float)(paramEntity.getZ() - (double)paramBlockPos.getZ());
      return Mth.sqrt(localFloat * localFloat + localFloat2 * localFloat2 + localFloat3 * localFloat3);
   }

   public Block e(BlockPos paramBlockPos) {
      return minecraft.level.getBlockState(paramBlockPos).getBlock();
   }

   public Map<BlockPos, Block> f(int paramInt) {
      HashMap localHashMap = new HashMap();
      LocalPlayer localLocalPlayer = minecraft.player;
      if (localLocalPlayer == null) {
         return localHashMap;
      } else {
         for (int index = paramInt; index >= -paramInt + 1; index--) {
            for (int index2 = paramInt; index2 >= -paramInt + 1; index2--) {
               for (int index3 = paramInt; index3 >= -paramInt + 1; index3--) {
                  BlockPos localBlockPos = new BlockPos(localLocalPlayer.getBlockX() + index, localLocalPlayer.getBlockY() + index2, localLocalPlayer.getBlockZ() + index3);
                  Block localBlock = this.e(localBlockPos);
                  if (localBlock != null) {
                     localHashMap.put(localBlockPos, localBlock);
                  }
               }
            }
         }

         return localHashMap;
      }
   }

   public BlockDirectionCandidate f(BlockPos paramBlockPos) {
      if (this.g(paramBlockPos.offset(-1, 0, 0))) {
         return new BlockDirectionCandidate(paramBlockPos.offset(-1, 0, 0), Direction.EAST);
      } else if (this.g(paramBlockPos.offset(1, 0, 0))) {
         return new BlockDirectionCandidate(paramBlockPos.offset(1, 0, 0), Direction.WEST);
      } else if (this.g(paramBlockPos.offset(0, 0, 1))) {
         return new BlockDirectionCandidate(paramBlockPos.offset(0, 0, 1), Direction.NORTH);
      } else if (this.g(paramBlockPos.offset(0, 0, -1))) {
         return new BlockDirectionCandidate(paramBlockPos.offset(0, 0, -1), Direction.SOUTH);
      } else {
         return this.g(paramBlockPos.offset(0, -1, 0)) ? new BlockDirectionCandidate(paramBlockPos.offset(0, -1, 0), Direction.UP) : null;
      }
   }

   public boolean g(BlockPos paramBlockPos) {
      Block localBlock = minecraft.level.getBlockState(paramBlockPos).getBlock();
      return !(localBlock instanceof TrapDoorBlock) && !(localBlock instanceof DoorBlock) && !(localBlock instanceof FenceGateBlock)
         ? !o.contains(localBlock) && !BlockRaycastUtils.a(minecraft.level.getBlockState(paramBlockPos))
         : false;
   }

   public boolean g(int paramInt) {
      return minecraft.level.getBlockState(BlockPos.containing(minecraft.player.getX(), minecraft.player.getY() - (double)paramInt, minecraft.player.getZ())).isAir();
   }

   public static Vec3 a(BlockPos paramBlockPos, Direction paramDirection) {
      double localDouble = (double)paramBlockPos.getX() + 0.5;
      double localDouble2 = (double)paramBlockPos.getY() + 0.5;
      double localDouble3 = (double)paramBlockPos.getZ() + 0.5;
      if (paramDirection != Direction.UP && paramDirection != Direction.DOWN) {
         localDouble2 += MathUtils.a(-0.3, 0.3);
      } else {
         localDouble += MathUtils.a(-0.3, 0.3);
         localDouble3 += MathUtils.a(-0.3, 0.3);
      }

      if (paramDirection == Direction.WEST || paramDirection == Direction.EAST) {
         localDouble3 += MathUtils.a(-0.3, 0.3);
      }

      if (paramDirection == Direction.SOUTH || paramDirection == Direction.NORTH) {
         localDouble += MathUtils.a(-0.3, 0.3);
      }

      return new Vec3(localDouble, localDouble2, localDouble3);
   }

   public static Vec3 b(BlockPos paramBlockPos, Direction paramDirection) {
      return new Vec3(
         (double)paramBlockPos.getX() + 0.5 + (double)paramDirection.getUnitVec3i().getX() * 0.5,
         (double)paramBlockPos.getY() + 0.5 + (double)paramDirection.getUnitVec3i().getY() * 0.5,
         (double)paramBlockPos.getZ() + 0.5 + (double)paramDirection.getUnitVec3i().getZ() * 0.5
      );
   }

   public static Rotation a(BlockPos paramBlockPos, Direction paramDirection, float paramFloat, float paramFloat2) {
      if (minecraft.player == null) {
         return null;
      } else {
         Vec3 localVec3 = BlockRaycastUtils.c != null ? BlockRaycastUtils.c : minecraft.player.getEyePosition();
         Vec3 localVec32 = b(paramBlockPos, paramDirection);
         Vec3 localVec33 = Vec3.atLowerCornerOf(paramDirection.getUnitVec3i());
         Vec3 localVec34 = RotationUtils.b(paramFloat, paramFloat2);
         Vec3 localVec35 = localVec32;
         double localDouble = localVec34.dot(localVec33);
         double localDouble2;
         if (Math.abs(localDouble) > 1.0E-6 && (localDouble2 = localVec32.subtract(localVec3).dot(localVec33) / localDouble) > 0.0) {
            Vec3 localVec36 = localVec3.add(localVec34.scale(localDouble2));
            Vec3 localVec37 = localVec36.subtract(localVec32);
            localVec35 = localVec32.add(Mth.clamp(localVec37.x, -0.3, 0.3), Mth.clamp(localVec37.y, -0.3, 0.3), Mth.clamp(localVec37.z, -0.3, 0.3));
         }

         Rotation localRotation;
         if (BlockRaycastUtils.a(minecraft.player, (localRotation = new Rotation(localVec3, localVec35)).d(), localRotation.e(), paramBlockPos, paramDirection, true)) {
            return localRotation;
         } else {
            Rotation localRotation2 = new Rotation(localVec3, localVec32);
            if (BlockRaycastUtils.a(minecraft.player, localRotation2.d(), localRotation2.e(), paramBlockPos, paramDirection, true)) {
               return localRotation2;
            } else {
               for (int index = 0; index < 8; index++) {
                  Vec3 localVec38 = localVec32.add(MathUtils.a(-0.3, 0.3), MathUtils.a(-0.3, 0.3), MathUtils.a(-0.3, 0.3));
                  Rotation localRotation3 = new Rotation(localVec3, localVec38);
                  if (BlockRaycastUtils.a(minecraft.player, localRotation3.d(), localRotation3.e(), paramBlockPos, paramDirection, true)) {
                     return localRotation3;
                  }
               }

               return localRotation2;
            }
         }
      }
   }

   public void a(float paramFloat, float paramFloat2) {
      if (minecraft.player != null && minecraft.gameMode != null && this.p != null) {
         float localFloat = this.aM != null ? this.aM.d() : paramFloat2;
         double localDouble = (double)c(localFloat, paramFloat2);
         int localInt = (int)(Math.abs(localDouble) / (double)paramFloat);
         float localFloat2 = localFloat;
         ClientVector2 localClientVector2 = RotationManager.c;
         float localFloat3 = this.p.y;

         for (int index = 0; index < localInt; index++) {
            float localFloat4 = b((float)localDouble, paramFloat);
            RotationManager.c = new ClientVector2(localFloat2 += localFloat4, localFloat3);
            RotationManager.g = true;
            InteractionUtils.b(minecraft.gameMode, minecraft.player, InteractionHand.MAIN_HAND);
            ScaffoldFlags.b = true;
         }

         RotationManager.c = localClientVector2 != null ? localClientVector2 : new ClientVector2(paramFloat2, localFloat3);
         RotationManager.g = true;
      }
   }

   private static boolean a(BlockDirectionCandidate paramBlockDirectionCandidate, Rotation paramRotation) {
      return paramBlockDirectionCandidate == null || paramRotation == null || !BlockRaycastUtils.a(minecraft.player, paramRotation.d(), paramRotation.e(), paramBlockDirectionCandidate.j(), paramBlockDirectionCandidate.k(), true);
   }

   private static float b(float paramFloat, float paramFloat2) {
      return Mth.clamp(paramFloat, -Math.abs(paramFloat2), Math.abs(paramFloat2));
   }

   private static float c(float paramFloat, float paramFloat2) {
      return Mth.wrapDegrees(paramFloat - paramFloat2);
   }

   private static float d(float paramFloat, float paramFloat2) {
      return Math.abs(Mth.wrapDegrees(paramFloat - paramFloat2));
   }

   private static float e(float paramFloat, float paramFloat2) {
      return (float)MathUtils.a((double)paramFloat, (double)paramFloat2);
   }

   private static boolean c(ItemStack paramItemStack) {
      BlockItem localBlockItem;
      Item localItem;
      return paramItemStack != null && !paramItemStack.isEmpty() && (localItem = paramItemStack.getItem()) instanceof BlockItem
         ? !((localBlockItem = (BlockItem)localItem).getBlock() instanceof AirBlock)
         : false;
   }

   private boolean z() {
      return this.settingACABypass.getValue();
   }

   private boolean A() {
      return this.z() && this.settingACARotation.getValue();
   }

   private boolean B() {
      return this.z() && this.settingACAFace.getValue();
   }

   private float f(float paramFloat, float paramFloat2) {
      return (float)MathUtils.a((double)paramFloat, (double)paramFloat2);
   }

   private void d(String paramString) {
      if (this.settingACADebug.getValue()) {
         ChatMessages.a(paramString);
      }
   }

   private Rotation a(Rotation paramRotation, float paramFloat, float paramFloat2) {
      float localFloat = this.settingACAYawSpeed.getValue() * this.settingACATurnSpeed.getValue();
      float localFloat2 = this.settingACAPitchSpeed.getValue() * this.settingACATurnSpeed.getValue();
      float localFloat3 = Mth.wrapDegrees(paramRotation.d() - paramFloat);
      float localFloat4 = Mth.clamp(paramRotation.e(), -89.0F, 89.0F) - paramFloat2;
      float localFloat5 = Mth.clamp(localFloat3, -localFloat, localFloat);
      float localFloat6 = Mth.clamp(localFloat4, -localFloat2, localFloat2);
      if (Math.abs(localFloat5) < 0.02F && Math.abs(localFloat6) > 0.6F) {
         localFloat5 = (localFloat5 < 0.0F ? -1.0F : 1.0F) * this.f(0.05F, 0.2F);
      }

      if (Math.abs(localFloat6) < 0.02F && Math.abs(localFloat5) > 0.6F) {
         localFloat6 = (localFloat6 < 0.0F ? -1.0F : 1.0F) * this.f(0.04F, 0.12F);
      }

      float localFloat7 = paramFloat + localFloat5;
      float localFloat8 = paramFloat2 + localFloat6;
      if (this.settingACAJitter.getValue()) {
         float localFloat9 = this.settingACAJitterRange.getValue();
         localFloat7 += this.f(-localFloat9, localFloat9);
         localFloat8 += this.f(-localFloat9, localFloat9) * 0.4F;
      }

      localFloat8 = Mth.clamp(localFloat8, -89.0F, 89.0F);
      if (Math.abs(Mth.wrapDegrees(localFloat7 - paramFloat)) < 0.008F) {
         localFloat7 = paramFloat + 0.011F;
      }

      if (Math.abs(localFloat8 - paramFloat2) < 0.004F) {
         localFloat8 = Mth.clamp(paramFloat2 + (localFloat8 >= 89.0F ? -0.006F : 0.006F), -89.0F, 89.0F);
      }

      this.aw = Mth.wrapDegrees(localFloat7 - paramFloat);
      this.ax = localFloat8 - paramFloat2;
      return new Rotation(Mth.wrapDegrees(localFloat7), localFloat8);
   }

   private boolean c(BlockPos paramBlockPos, Direction paramDirection) {
      if (paramBlockPos != null && paramDirection != null && minecraft.player != null) {
         Vec3 localVec3 = new Vec3((double)paramDirection.getStepX(), (double)paramDirection.getStepY(), (double)paramDirection.getStepZ());
         Vec3 localVec32 = b(paramBlockPos, paramDirection);
         Vec3 localVec33 = BlockRaycastUtils.c != null ? BlockRaycastUtils.c : minecraft.player.getEyePosition();
         Vec3 localVec34 = paramDirection.getStepY() == 0 ? new Vec3(localVec32.x - localVec33.x, 0.0, localVec32.z - localVec33.z) : localVec32.subtract(localVec33);
         double localDouble;
         Vec3 localVec35;
         return localVec34.lengthSqr() > 1.0E-6 && localVec34.normalize().dot(localVec3) <= 0.0
            ? false
            : !this.settingACAHeadAngle.getValue()
               || !((localVec35 = localVec32.subtract(localVec33)).lengthSqr() > 1.0E-6)
               || !((localDouble = localVec35.normalize().dot(localVec3)) <= 0.0) && !(Math.toDegrees(Math.acos(localDouble)) > (double)this.settingACAMaxAngle.getValue());
      } else {
         return true;
      }
   }

   private boolean C() {
      if (!this.z()) {
         return true;
      } else {
         if (this.settingACATiming.getValue()) {
            long localLong = (long)this.settingACAPlaceDelay.getValue();
            if (this.settingACASneak.getValue() && minecraft.player != null && minecraft.player.isShiftKeyDown()) {
               localLong += 120L;
            }

            if (System.currentTimeMillis() - this.av < localLong) {
               this.ay++;
               return false;
            }
         }

         return !this.B() || this.aF == null || this.c(this.aF.j(), this.aF.k());
      }
   }

   private static double a(BlockPos paramBlockPos, BlockPos paramBlockPos2) {
      return paramBlockPos2.distSqr(paramBlockPos);
   }

   private static boolean b(BlockPos paramBlockPos, BlockPos paramBlockPos2) {
      return paramBlockPos2.getY() >= paramBlockPos.getY();
   }

   private static boolean a(BlockDirectionCandidate paramBlockDirectionCandidate) {
      return !BlockRaycastUtils.a(minecraft.level.getBlockState(paramBlockDirectionCandidate.j().relative(paramBlockDirectionCandidate.k())));
   }

   private static double a(BlockPos paramBlockPos, BlockDirectionCandidate paramBlockDirectionCandidate) {
      return paramBlockDirectionCandidate.j().distSqr(paramBlockPos);
   }

   private boolean b(BlockDirectionCandidate paramBlockDirectionCandidate) {
      return !this.c(paramBlockDirectionCandidate.j().relative(paramBlockDirectionCandidate.k().getOpposite()), paramBlockDirectionCandidate.k());
   }

   private static boolean a(Vec3 paramVec3, double paramDouble, BlockDirectionCandidate paramBlockDirectionCandidate) {
      Direction localDirection = paramBlockDirectionCandidate.k();
      return (paramVec3.x * (double)localDirection.getStepX() + paramVec3.z * (double)localDirection.getStepZ()) / paramDouble < 0.3;
   }

   private Boolean D() {
      return this.settingACABypass.getValue() && this.settingACATiming.getValue();
   }

   private Boolean E() {
      return this.settingACABypass.getValue();
   }

   private Boolean F() {
      return this.settingACABypass.getValue() && this.settingACAJitter.getValue();
   }

   private Boolean G() {
      return this.settingACABypass.getValue();
   }

   private Boolean H() {
      return this.settingACABypass.getValue();
   }

   private Boolean I() {
      return this.settingACABypass.getValue();
   }

   private Boolean J() {
      return this.settingACABypass.getValue();
   }

   private Boolean K() {
      return this.settingACABypass.getValue();
   }

   private Boolean L() {
      return this.settingACABypass.getValue() && this.settingACAHeadAngle.getValue();
   }

   private Boolean M() {
      return this.settingACABypass.getValue();
   }

   private Boolean N() {
      return this.settingACABypass.getValue();
   }

   private Boolean O() {
      return this.settingACABypass.getValue() && this.settingACARotation.getValue();
   }

   private Boolean P() {
      return this.settingACABypass.getValue() && this.settingACARotation.getValue();
   }

   private Boolean Q() {
      return this.settingACABypass.getValue();
   }

   private static Boolean R() {
      return false;
   }

   private Boolean S() {
      return this.settingBlockCount.getValue();
   }

   private Boolean T() {
      return this.settingBlockCount.getValue();
   }

   private Boolean U() {
      return this.settingMark.getValue();
   }

   private Boolean V() {
      return this.settingMark.getValue();
   }

   private Boolean W() {
      return this.settingKeepFoV.getValue();
   }

   private Boolean X() {
      return this.x.getValue();
   }

   private Boolean Y() {
      return this.x.getValue();
   }

   private Boolean Z() {
      return this.r.isMode("Telly");
   }

   private Boolean aa() {
      return this.settingHeypixelUpTelly.getValue();
   }

   private Boolean ab() {
      return this.r.isMode("Telly");
   }

   private Boolean ac() {
      return this.r.isMode("Telly");
   }

   private Boolean ad() {
      return this.r.isMode("Normal");
   }

   private Boolean ae() {
      return this.settingSlowInitialTurn.getValue();
   }

   private Boolean af() {
      return this.r.isMode("Telly");
   }

   static Minecraft ag() {
      return minecraft;
   }

   static Minecraft ah() {
      return minecraft;
   }

   static Minecraft ai() {
      return minecraft;
   }
}


