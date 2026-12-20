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
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "Scaffold",
   c = "Automatically places blocks under you",
   d = ModuleCategory.MOVEMENT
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
   public bh__6268 p = new bh__6268();
   public bh__6268 q = new bh__6268();
   public final ck__636b r = cI__6349.a(this, "Mode").a("Telly", "Snap", "Normal").a(0).a().f();
   public final cl__636c s = cI__6349.a(this, "Always Update Rotation").a(false).a().c();
   public final cm__636d t = cI__6349.a(this, "PlaceTick").a(1.0F).b(1.0F).c(5.0F).d(1.0F).a(this::af).a().d();
   public final cm__636d u = cI__6349.a(this, "RotationTick").a(1.0F).b(1.0F).c(5.0F).d(1.0F).a().d();
   public final cl__636c v = cI__6349.a(this, "Spoof Item").a(true).a().c();
   public final cl__636c w = cI__6349.a(this, "No Swing").a(false).a().c();
   public final cl__636c x = cI__6349.a(this, "Eagle").a(false).a().c();
   public final cl__636c y = cI__6349.a(this, "Snap").a(false).a().c();
   public final cl__636c z = cI__6349.a(this, "No Uptelly").a(true).a().c();
   public final cl__636c A = cI__6349.a(this, "Slow Initial Turn").a(true).a().c();
   public final cm__636d B = cI__6349.a(this, "Initial Turn Limit").a(11.0F).b(1.0F).c(90.0F).d(0.5F).a(this::ae).a().d();
   public final cm__636d C = cI__6349.a(this, "Rotation Limit").a(0.0F).b(0.0F).c(90.0F).d(0.5F).a().d();
   public final cm__636d D = cI__6349.a(this, "Rotation Speed").a(180.0F).b(1.0F).c(180.0F).d(1.0F).a().d();
   public final cl__636c E = cI__6349.a(this, "GodBridge").a(false).a(this::ad).a().c();
   public final cl__636c F = cI__6349.a(this, "Heypixel UpTelly").a(true).a(this::ac).a().c();
   public final cl__636c G = cI__6349.a(this, "Telly Sprint").a(false).a(this::ab).a().c();
   public final cl__636c H = cI__6349.a(this, "Safe Mode").a(false).a(this::aa).a().c();
   public final cl__636c I = cI__6349.a(this, "Test OnGround").a(false).a().c();
   public final cl__636c J = cI__6349.a(this, "Fix Rotation").a(true).a().c();
   public final cl__636c K = cI__6349.a(this, "SlowUpTelly").a(false).a().c();
   public final cl__636c L = cI__6349.a(this, "Block Fly").a(false).a().c();
   public final cl__636c M = cI__6349.a(this, "Abuse Rotation").a(true).a().c();
   public final ck__636b N = cI__6349.a(this, "Block Slot Mode").a("Farthest", "Most Blocks").a(0).a().f();
   public final ck__636b O = cI__6349.a(this, "Jump Mode").a("Parkour", "Normal", "None").a(1).a(this::Z).a().f();
   public final cm__636d P = cI__6349.a(this, "Clutch Safe Distance").a(4.5F).b(1.0F).c(5.0F).d(0.25F).a().d();
   public final cm__636d Q = cI__6349.a(this, "EagleTick").a(1.0F).b(1.0F).c(5.0F).d(1.0F).a(this::Y).a().d();
   public final cm__636d R = cI__6349.a(this, "KeepEagleTick").a(1.0F).b(1.0F).c(5.0F).d(1.0F).a(this::X).a().d();
   public final cl__636c S = cI__6349.a(this, "Debug").a(false).a().c();
   public final cl__636c T = cI__6349.a(this, "Keep FoV").a(true).a().c();
   public final cm__636d U = cI__6349.a(this, "Fov").a(1.1F).b(1.0F).c(2.1F).d(0.05F).a(this::W).a().d();
   public final cl__636c V = cI__6349.a(this, "Mark").a(true).a().c();
   public final cm__636d W = cI__6349.a(this, "Mark Line Color").a(1.6777215E7F).b(0.0F).c(1.6777215E7F).d(1.0F).a(this::V).a().d();
   public final cm__636d X = cI__6349.a(this, "Mark Side Color").a(1.6777215E7F).b(0.0F).c(1.6777215E7F).d(1.0F).a(this::U).a().d();
   public final cl__636c Y = cI__6349.a(this, "DuplicateRotPlace").a(true).a().c();
   public final cl__636c Z = cI__6349.a(this, "Interact Item Before Place").a(false).a().c();
   public final cl__636c aa = cI__6349.a(this, "BlockCount").a(true).a().c();
   public final ck__636b ab = cI__6349.a(this, "BlockCount Style").a("Retro", "Old").a(0).a(this::T).a().f();
   public final cm__636d ac = cI__6349.a(this, "BlockCount Y Offset").a(0.0F).b(0.0F).c(200.0F).d(1.0F).a(this::S).a().d();
   public final cl__636c ad = cI__6349.a(this, "Hide Snap Rotation").a(false).a(ScaffoldModule::R).a().c();
   public bh__6268 ae;
   public final cl__636c af = cI__6349.a(this, "ACA Bypass").a(true).a().c();
   public final cl__636c ag = cI__6349.a(this, "ACA Rotation").a(true).a(this::Q).a().c();
   public final cm__636d ah = cI__6349.a(this, "ACA Yaw Speed").a(12.0F).b(1.0F).c(18.0F).d(0.5F).a(this::P).a().d();
   public final cm__636d ai = cI__6349.a(this, "ACA Pitch Speed").a(8.0F).b(1.0F).c(18.0F).d(0.5F).a(this::O).a().d();
   public final cm__636d aj = cI__6349.a(this, "ACA Turn Speed").a(1.0F).b(0.1F).c(3.0F).d(0.05F).a(this::N).a().d();
   public final cl__636c ak = cI__6349.a(this, "ACA Head Angle").a(true).a(this::M).a().c();
   public final cm__636d al = cI__6349.a(this, "ACA Max Angle").a(89.0F).b(30.0F).c(89.0F).d(1.0F).a(this::L).a().d();
   public final cl__636c am = cI__6349.a(this, "ACA Face").a(true).a(this::K).a().c();
   public final cl__636c an = cI__6349.a(this, "ACA No Sprint").a(true).a(this::J).a().c();
   public final cl__636c ao = cI__6349.a(this, "ACA No Jump").a(false).a(this::I).a().c();
   public final cl__636c ap = cI__6349.a(this, "ACA Sneak").a(false).a(this::H).a().c();
   public final cl__636c aq = cI__6349.a(this, "ACA Jitter").a(true).a(this::G).a().c();
   public final cm__636d ar = cI__6349.a(this, "ACA Jitter Range").a(0.22F).b(0.02F).c(1.0F).d(0.02F).a(this::F).a().d();
   public final cl__636c as = cI__6349.a(this, "ACA Timing").a(true).a(this::E).a().c();
   public final cm__636d at = cI__6349.a(this, "ACA Place Delay").a(245.0F).b(120.0F).c(600.0F).d(5.0F).a(this::D).a().d();
   public final cl__636c au = cI__6349.a(this, "ACA Debug").a(false).a().c();
   private long av;
   private float aw;
   private float ax;
   private int ay;
   private d8 az;
   private d8 aA;
   private int aB;
   private int aC;
   private int aD = 1;
   private boolean aE;
   private d9 aF;
   private d9 aG;
   private int aH;
   private double aI;
   private BlockPos aJ;
   private int aK;
   private boolean aL;
   private cA__6341 aM;
   private cA__6341 aN;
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
   private bh__6268 a0;
   private long a1;

   public static boolean a(ItemStack var0) {
      BlockItem var1;
      Item var2;
      return var0 != null && !var0.isEmpty() && (var2 = var0.getItem()) instanceof BlockItem ? !m.contains((var1 = (BlockItem)var2).getBlock()) : false;
   }

   @Override
   public void e() {
      this.aQ = 0;
      this.aR = 0;
      if (b.player != null) {
         if (this.L.l()) {
            dp__6470.a(true);
         }

         this.aO = cc__6363.a(0.1, 0.2);
         this.aM = new cA__6341(b.player.getYRot(), b.player.getXRot());
         this.a0 = null;
         this.a1 = System.currentTimeMillis();
         this.az = new d8(b.player.getInventory().getSelectedSlot(), InteractionHand.MAIN_HAND);
         this.aP = b.player.getInventory().getSelectedSlot();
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
         this.aW = b.player.getYRot();
         this.aX = b.player.getXRot();
         this.aY = -1;
         this.p = new bh__6268(b.player.getYRot(), b.player.getXRot());
         this.q = new bh__6268(b.player.getYRot(), b.player.getXRot());
         this.av = 0L;
         this.aw = 0.0F;
         this.ax = 0.0F;
         this.ay = 0;
         aZ = false;
      }
   }

   @Override
   public void f() {
      if (b.player != null) {
         if (this.az != null) {
            dT__6454.b(b.player.getInventory(), this.az.b());
         }

         dT__6454.b(b.player.getInventory(), this.aP);
         b.options.keyShift.setDown(false);
         aZ = false;
         this.aF = null;
         this.aG = null;
         this.aE = false;
      }
   }

   @b
   public void a(cs__6373 var1) {
      if (this.T.l() && c1.a()) {
         var1.a(this.U.p() + (float)c1.b() * 0.13F);
      }
   }

   @b
   public void a(cf__6366 var1) {
      if (this.v.l() && var1.a() == InteractionHand.MAIN_HAND && b.player != null) {
         var1.a(b.player.getInventory().getItem(this.aP));
      }
   }

   @b
   public void a(bv__6276 var1) {
      if (this.aJ != null && this.V.l()) {
         PoseStack var2 = var1.b();
         Vec3 var3 = dK__644b.b();
         AABB var4 = new AABB(this.aJ).move(-var3.x, -var3.y, -var3.z);
         int var5 = (int)this.W.p();
         int var6 = (int)this.X.p();
         F__46.b(var2, var4, (float)(var5 >> 16 & 0xFF) / 255.0F, (float)(var5 >> 8 & 0xFF) / 255.0F, (float)(var5 & 0xFF) / 255.0F, 0.5882353F);
         F__46.a(var2, var4, (float)(var6 >> 16 & 0xFF) / 255.0F, (float)(var6 >> 8 & 0xFF) / 255.0F, (float)(var6 & 0xFF) / 255.0F, 0.27450982F);
      }
   }

   @b
   public void a(dz__647a var1) {
      if (this.m() && b.player != null && this.aa.l()) {
         int var2 = Math.max(0, this.x());
         if (var2 > this.aD) {
            this.aD = var2;
         }

         float var3 = Mth.clamp((float)var2 / (float)this.aD, 0.0F, 1.0F);
         float var4 = (float)b.getWindow().getGuiScaledWidth() / 2.0F;
         float var5 = (float)b.getWindow().getGuiScaledHeight() / 2.0F;
         float var6 = var5 + 15.0F + this.ac.p();
         GuiGraphics var7 = var1.b();
         if (this.ab.b("Old")) {
            String var8 = var2 + " Blocks";
            int var9 = Math.round(var4 - (float)b.font.width(var8) / 2.0F);
            var7.drawString(b.font, var8, var9, Math.round(var6), this.c(var2), true);
            this.aC = var2;
            this.aB = var2;
         } else {
            if (this.ab.b("Retro") && bl__626c.a != null) {
               ItemStack var36 = this.v();
               float var10 = 1.0F;
               float var11 = 26.0F * var10;
               float var12 = 5.0F * var10;
               float var13 = 5.0F * var10;
               float var14 = 18.0F * var10;
               float var15 = 4.0F * var10;
               float var16 = 10.0F * var10;
               float var17 = 10.0F * var10;
               float var18 = var17 / 32.0F;
               float var19 = var16 / 32.0F;
               String var20 = "Blocks";
               String var21 = String.valueOf(var2);
               float var22 = 3.0F * var10;
               float var23 = bl__626c.a.a(var20, (double)var18);
               float var24 = bl__626c.a.a(var21, (double)var19);
               float var25 = var23 + var22 + var24;
               float var26 = var15 + var14 + var13 + var25 + var13;
               float var27 = var4 - var26 / 2.0F;
               int var28 = new Color(0, 0, 0, 90).getRGB();
               int var29 = new Color(255, 255, 255, 90).getRGB();
               float var30 = var27 + var15 + var14 + var13;
               float var31 = var27 + var26 - var13;
               float var32 = Math.max(0.0F, var31 - var30);
               float var33 = var30 + Math.max(0.0F, (var32 - var25) / 2.0F);
               float var34 = var6 + (var11 - var16) / 2.0F;
               dK__644b.b(var7, var27, var6, var26, var11, var12, var28);
               bl__626c.a.a(var7, var20, (double)var33, (double)var34, new Color(220, 220, 220), false, (double)var18);
               bl__626c.a.a(var7, var21, (double)(var33 + var23 + var22), (double)var34, new Color(this.c(var2), true), false, (double)var19);
               int var35;
               if (var3 > 0.0F && (var35 = (int)(var27 + var26 * var3)) > (int)var27) {
                  var7.enableScissor((int)var27, (int)var6, var35, (int)(var6 + var11));
                  dK__644b.b(var7, var27, var6, var26, var11, var12, var29);
                  bl__626c.a.a(var7, var20, (double)var33, (double)var34, new Color(0, 0, 0, 204), false, (double)var18);
                  bl__626c.a.a(var7, var21, (double)(var33 + var23 + var22), (double)var34, new Color(this.e(var2), true), false, (double)var19);
                  var7.disableScissor();
               }

               if (!var36.isEmpty()) {
                  var7.renderItem(var36, (int)(var27 + var15), (int)(var6 + (var11 - 16.0F) / 2.0F));
               }
            }

            this.aC = var2;
            this.aB = var2;
         }
      }
   }

   @b
   public void a(dQ__6451 var1) {
      if (var1.a() == n__6e.POST) {
         if (this.L.l() && dp__6470.b > 16) {
            dp__6470.b(true);
         }
      } else if (b.player != null && b.level != null && b.screen == null) {
         this.a(this.r.a());
         c3.a();
         if (this.r.b("Telly") && !this.G.l()) {
            if (b.options.keySprint.isDown()) {
               b.options.keySprint.setDown(false);
            }

            if (b.player.isSprinting()) {
               b.player.setSprinting(false);
            }
         }

         aZ = false;
         if (b.player.onGround()) {
            this.aS++;
            this.aT = 0;
         } else {
            this.aT++;
            this.aS = 0;
         }

         this.aA = null;
         if (c(b.player.getOffhandItem()) && this.a(b.player.getOffhandItem().getItem())) {
            this.aA = new d8(40, InteractionHand.OFF_HAND);
         }

         if (this.aA == null && !this.N.b("Most Blocks") && c(b.player.getMainHandItem()) && this.a(b.player.getMainHandItem().getItem())) {
            this.aA = new d8(b.player.getInventory().getSelectedSlot(), InteractionHand.MAIN_HAND);
         }

         int var2;
         if (this.aA == null && (var2 = this.t()) != -1) {
            this.aA = new d8(var2, InteractionHand.MAIN_HAND);
         }

         if (this.aA != null && !this.aA.a()) {
            if (b.player.onGround()) {
               this.aI = Math.floor(b.player.getY() - 1.0);
            }

            if (b.options.keyJump.isDown()) {
               this.aI = (double)(b.player.getBlockY() - 1);
            }

            d9 var3 = c3.a(
                  b.level
                     .getBlockState(
                        BlockPos.containing((double)Mth.floor(b.player.getX()), (double)Mth.floor(b.player.getY()), (double)Mth.floor(b.player.getZ()))
                     )
               )
               ? this.b(BlockPos.containing((double)Mth.floor(b.player.getX()), this.aI, (double)Mth.floor(b.player.getZ())))
               : null;
            if (var3 != null) {
               this.aF = var3;
            }

            this.aG = var3;
            if (this.r.b("Normal")) {
               this.aE = true;
            } else if (this.r.b("Snap")) {
               this.aE = this.g(1);
            } else {
               boolean var5 = this.aE = this.aT >= (int)this.t.p();
               if (this.H.l() && this.I.l() && !this.aE && b.options.keyJump.isDown()) {
                  boolean var6 = this.aE = this.aS == 1;
               }
            }

            if (this.aA.c() == InteractionHand.MAIN_HAND) {
               dT__6454.b(b.player.getInventory(), this.aA.b());
            }

            cB__6342 var12 = new cB__6342(b.player);
            boolean var13 = true;
            var12.a(1);
            Vec3 var7 = var12.g();
            var12.a(1);
            d9 var8 = this.b(BlockPos.containing((double)Mth.floor(b.player.getX()), (double)(b.player.getBlockY() - 1), (double)Mth.floor(b.player.getZ())));
            boolean var9 = false;
            if (var8 != null) {
               if (this.H.l() && this.I.l() && this.aS == 1 && b.options.keyJump.isDown()) {
                  var9 = true;
               }

               if (var7.distanceTo(Vec3.atCenterOf(var8.j())) >= (double)this.P.p() || (double)var8.j().getY() > var12.b) {
                  this.aE = true;
                  var13 = false;
                  this.aF = var8;
                  this.aG = var8;
               }
            }

            if (this.aF != null) {
               AABB var10 = new AABB(this.aF.j()).setMinY((double)this.aF.j().getY() - 1.0).setMaxY((double)this.aF.j().getY() + 1.0);
               if ((double)this.aF.j().getY() > var12.b && !var10.contains(b.player.position())) {
                  this.aE = true;
                  var13 = false;
                  this.aI = (double)(b.player.getBlockY() - 1);
                  this.aG = this.aF = this.b(BlockPos.containing((double)Mth.floor(b.player.getX()), Math.floor(this.aI), (double)Mth.floor(b.player.getZ())));
               }
            }

            if (!var13 && this.aH < 8) {
               if (this.S.l() && this.aH == 1) {
                  bU__6255.a("working");
               }

               aZ = true;
               this.aH++;
            } else {
               this.aH = 0;
            }

            if (this.z()) {
               if (this.an.l() && b.player.isSprinting()) {
                  b.player.setSprinting(false);
               }

               if (this.ap.l() && !b.options.keyShift.isDown()) {
                  b.options.keyShift.setDown(true);
               }
            }

            this.aN = this.b(var9);
            if (this.aN != null) {
               if (this.Y.l()) {
                  this.aN.b(this.aN.e() - e(0.001F, 0.003F));
                  this.aN.a(this.aN.d() - e(1.0E-4F, 3.0E-4F));

                  do {
                     this.aN.b(this.aN.e() - e(0.001F, 0.003F));
                  } while (this.aN.e() > 90.0F);

                  if (this.aN.e() < -90.0F) {
                     this.aN.b(-90.0F);
                  }
               }

               if (this.J.l() && this.aN != null) {
                  this.aN.a(Float.valueOf(((Double)b.options.sensitivity().get()).floatValue()));
               }

               if (this.A()) {
                  this.aN = this.a(this.aN, this.aW, this.aX);
               }

               this.aN = this.a(this.aN);
               if (a(this.aF, this.aN)) {
                  aZ = false;
                  this.aH = 0;
               }

               bh__6268 var14 = this.a(new bh__6268(this.aN.d(), this.aN.e()));
               if (this.p == null) {
                  this.p = new bh__6268(var14.a, var14.b);
               } else {
                  this.p.a(var14.a, var14.b);
               }

               this.q.a(var14.a, var14.b);
               cP__6350.a(new bh__6268(var14.a, var14.b));
               cP__6350.g = true;
               if (this.aF != null) {
                  if (b.player.isSpectator()) {
                     this.a(false);
                  }

                  if (!this.r.b("Telly") && this.aL) {
                     this.aK++;
                     if (this.aK == (int)this.Q.p() && !b.options.keyShift.isDown()) {
                        b.options.keyShift.setDown(true);
                     }

                     if (this.aK == (int)this.Q.p() + (int)this.R.p()) {
                        b.options.keyShift.setDown(false);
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

   @b
   public void a(Z__5a var1) {
      if (var1.c() == n__6e.POST && b.player != null) {
         this.aU = (double)Math.abs(var1.i() - this.aX);
         this.aW = var1.h();
         this.aX = var1.i();
         if (this.M.l() && this.aN != null && !this.A()) {
            this.a(30.0F, this.aN.d());
         }

         this.q();
      }
   }

   @b
   public void a(X__58 var1) {
      if (b.player != null && b.level != null && b.screen == null && !b.player.isUsingItem() && this.aF != null && this.aA != null && !this.aA.a() && this.aE) {
         var1.a(true);
         this.q();
      }
   }

   @b
   public void a(cz__637a var1) {
      if (this.aA != null
         && !this.aA.a()
         && this.aS > (this.F.l() && this.H.l() && !this.I.l() ? 1 : 0)
         && !b.options.keyJump.isDown()
         && c1.a()
         && this.r.b("Telly")) {
         if (this.O.b("Normal")) {
            this.c();
         } else if (this.O.b("Parkour")) {
            double var2 = Math.toRadians((double)b.player.getYRot());
            double var4 = -Math.sin(var2);
            double var6 = Math.cos(var2);
            BlockPos var8 = BlockPos.containing((double)((int)(b.player.getX() + var4)), b.player.getY() - 0.1, (double)((int)(b.player.getZ() + var6)));
            BlockPos var9 = BlockPos.containing(
               (double)((int)(b.player.getX() + var4 * 2.0)), b.player.getY() - 0.1, (double)((int)(b.player.getZ() + var6 * 2.0))
            );
            if (b.level.getBlockState(var8).getBlock() instanceof AirBlock || b.level.getBlockState(var9).getBlock() instanceof AirBlock) {
               this.c();
            }
         }

         if (this.x.l() && this.r.b("Telly")) {
            this.aL = true;
            this.aK = 0;
         }
      }

      if (this.r.b("Telly") && this.x.l()) {
         var1.b(this.aQ % 4 == 0);
      }

      if (this.z() && this.ao.l() && this.aF != null && this.aE) {
         var1.a(false);
      }

      if (aZ) {
         boolean var10 = this.r.b("Telly") && (b.options.keySprint.isDown() || b.player.isSprinting());
         if (!var10) {
            var1.a(0.0F);
            var1.b(0.0F);
         }
      }

      if (this.aS == 1 && this.I.l() && this.F.l() && !this.z.l() && this.H.l() && b.options.keyJump.isDown()) {
         var1.a(var1.a() * 0.2F);
         var1.b(var1.b() * 0.2F);
      }
   }

   private void c() {
      if (b.player != null && b.player.onGround()) {
         Vec3 var1 = b.player.getDeltaMovement();
         double var2 = 0.42;
         b.player.setDeltaMovement(var1.x, Math.max(var2, var1.y), var1.z);
         if (b.player.isSprinting()) {
            float var4 = b.player.getYRot() * (float) (Math.PI / 180.0);
            b.player.setDeltaMovement(b.player.getDeltaMovement().add((double)(-Mth.sin(var4)) * 0.2, 0.0, (double)Mth.cos(var4) * 0.2));
         }
      }
   }

   private bh__6268 a(bh__6268 var1) {
      if (var1 == null) {
         return null;
      } else {
         float var2 = this.C.p();
         if (this.A.l() && System.currentTimeMillis() - this.a1 <= 2500L) {
            float var3 = this.B.p();
            var2 = var2 > 0.5F ? Math.min(var2, var3) : var3;
         }

         if (var2 <= 0.5F) {
            this.a0 = null;
            return new bh__6268(var1.a, var1.b);
         } else if (this.a0 == null) {
            this.a0 = new bh__6268(var1.a, var1.b);
            return new bh__6268(var1.a, var1.b);
         } else {
            float var8 = Mth.wrapDegrees(var1.a - this.a0.a);
            float var4 = var1.b - this.a0.b;
            double var5 = Math.hypot((double)var8, (double)var4);
            if (var5 < 1.0E-4) {
               this.a0 = new bh__6268(var1.a, var1.b);
               return new bh__6268(var1.a, var1.b);
            } else {
               float var7 = (float)Math.min((double)var2, var5);
               this.a0 = new bh__6268(Mth.wrapDegrees(this.a0.a + var8 / (float)var5 * var7), Mth.clamp(this.a0.b + var4 / (float)var5 * var7, -90.0F, 90.0F));
               return new bh__6268(this.a0.a, this.a0.b);
            }
         }
      }
   }

   private cA__6341 a(cA__6341 var1) {
      if (var1 == null) {
         return null;
      } else {
         float var2 = this.D.p();
         if (var2 >= 179.5F) {
            return var1;
         } else {
            float var3 = this.a0 != null ? this.a0.a : this.aW;
            float var4 = this.a0 != null ? this.a0.b : this.aX;
            float var5 = Mth.wrapDegrees(var1.d() - var3);
            float var6 = var1.e() - var4;
            double var7 = Math.hypot((double)var5, (double)var6);
            if (!(var7 <= (double)var2) && !(var7 < 1.0E-4)) {
               float var9 = Mth.wrapDegrees(var3 + (float)((double)var5 / var7 * (double)var2));
               float var10 = Mth.clamp(var4 + (float)((double)var6 / var7 * (double)var2), -90.0F, 90.0F);
               return new cA__6341(var9, var10);
            } else {
               return var1;
            }
         }
      }
   }

   private cA__6341 b(boolean var1) {
      cA__6341 var2 = this.aF != null ? a(this.aF.j(), this.aF.k(), this.aW, this.aX) : null;
      if (var2 == null) {
         var2 = this.r.b("Telly")
            ? new cA__6341(this.aW, this.aX)
            : (
               d(b.player.getYRot() + 100.0F, this.aW) < d(b.player.getYRot() - 100.0F, this.aW)
                  ? new cA__6341(b.player.getYRot() + 100.0F, this.aX)
                  : new cA__6341(b.player.getYRot() - 100.0F, this.aX)
            );
      }

      if (aZ && this.aF != null) {
         return a(this.aF.j(), this.aF.k(), this.aW, this.aX);
      } else {
         double var4 = (double)c(var2.d(), this.aW);
         if (this.r.b("Telly")) {
            if (b.options.keyJump.isDown() && this.z.l()) {
               return var2;
            }

            if (b.options.keyJump.isDown() && this.K.l()) {
               this.aR++;
               if (this.aR % 2 == 0) {
                  return var2;
               }
            }

            if (!this.F.l() || this.aT >= (int)this.u.p() && !this.H.l()) {
               if (this.y.l() && b.options.keyJump.isDown() ? this.aG == null || this.aT < (int)this.u.p() : this.aT < (int)this.u.p()) {
                  return new cA__6341(b.player.getYRot(), 85.0F + (float)Math.random());
               }
            } else if (this.aS > 0) {
               if (!this.H.l() || this.I.l() && !b.options.keyJump.isDown()) {
                  return new cA__6341(b.player.getYRot(), 75.5F);
               }

               switch (this.aS) {
                  case 1:
                     if (!var1) {
                        var2.a(this.aW + b((float)var4, (float)(var4 / 2.0)));
                        var2.b(75.5F);
                     } else if (this.aF != null) {
                        var2 = a(this.aF.j(), this.aF.k(), b.player.getYRot(), this.aX);
                     }
                     break;
                  case 2:
                     return new cA__6341(b.player.getYRot(), 75.5F);
               }
            } else {
               float var6 = this.aT == 1 ? 80.0F : 50.0F;
               var2.a(this.aW + b((float)var4, var6 - e(0.001F, 0.005F)));
            }
         }

         if (this.aM != null && this.aF != null && c3.a(b.player, this.aM.d(), this.aM.e(), this.aF.j(), this.aF.k(), true)) {
            return this.aM;
         } else if (this.aF != null && !this.s.l() && this.aT >= (int)this.u.p() && !a(this.aF, var2) && this.aT >= (int)this.u.p()) {
            this.aM.a(this.aM.d() + (float)Math.random());
            return this.aM;
         } else {
            this.aM = var2;
            return var2;
         }
      }
   }

   private void q() {
      if (!dT__6454.b()) {
         BlockHitResult var1;
         cA__6341 var2;
         if (this.aF != null
            && !this.r()
            && b.player != null
            && b.gameMode != null
            && !b.player.isUsingItem()
            && (var2 = this.s()) != null
            && this.aE
            && this.aA != null
            && !this.aA.a()
            && (var1 = c3.a(var2.d(), var2.e())) != null
            && c3.a(b.player, var2.d(), var2.e(), this.aF.j(), this.aF.k(), true)) {
            if (!this.C()) {
               return;
            }

            if (this.aY != b.player.tickCount) {
               if (this.aA.c() == InteractionHand.MAIN_HAND) {
                  dT__6454.b(b.player.getInventory(), this.aA.b());
               }

               if (this.Y.l() && this.aU > 2.0 && Math.abs(this.aU - this.aV) < 1.0E-4) {
                  return;
               }

               this.aY = b.player.tickCount;
               if (this.L.l()) {
                  if (!dp__6470.a) {
                     dp__6470.a();
                  }

                  if (this.aQ == 0) {
                     bk__626b.a(new ServerboundPlayerActionPacket(Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ZERO, Direction.DOWN));
                     dd__6464.a = true;
                  }
               }

               if (this.Z.l()) {
                  dT__6454.b(b.gameMode, b.player, InteractionHand.MAIN_HAND);
               }

               InteractionResult var5 = dT__6454.b(b.gameMode, b.player, this.aA.c(), var1);
               dd__6464.b = true;
               if (var5 == InteractionResult.SUCCESS) {
                  this.aQ++;
                  this.av = System.currentTimeMillis();
                  if (this.au.l()) {
                     this.d("ACA | dYaw " + String.format("%.3f", this.aw) + " dPitch " + String.format("%.3f", this.ax) + " blocked " + this.ay);
                  }

                  this.aJ = this.aF.j().relative(this.aF.k());
                  if (this.aU > 0.0) {
                     this.aV = this.aU;
                  }

                  if (this.w.l()) {
                     if (b.getConnection() != null) {
                        b.getConnection().send(new ServerboundSwingPacket(this.aA.c()));
                     }
                  } else {
                     b.player.swing(this.aA.c());
                  }
               }
            }
         }
      }
   }

   private boolean r() {
      try {
         return NavenClient.b().h().a(BlinkModule.class).m();
      } catch (Exception var2) {
         return false;
      }
   }

   private cA__6341 s() {
      return this.p == null ? null : new cA__6341(this.p.a, this.p.b);
   }

   private boolean a(Item var1) {
      BlockItem var2;
      return var1 instanceof BlockItem && !m.contains((var2 = (BlockItem)var1).getBlock());
   }

   private int t() {
      if (this.N.b("Most Blocks")) {
         return this.u();
      } else {
         int var1 = -1;

         for (int var2 = 0; var2 <= 8; var2++) {
            ItemStack var3 = b.player.getInventory().getItem(var2);
            if (c(var3) && this.a(var3.getItem())) {
               var1 = var2;
            }
         }

         return var1;
      }
   }

   private int u() {
      int var1 = b.player.getInventory().getSelectedSlot();
      int var2 = -1;
      int var3 = -1;
      ItemStack var4 = b.player.getInventory().getItem(var1);
      if (c(var4) && this.a(var4.getItem())) {
         var2 = var1;
         var3 = var4.getCount();
      }

      for (int var5 = 0; var5 <= 8; var5++) {
         ItemStack var6 = b.player.getInventory().getItem(var5);
         if (c(var6) && this.a(var6.getItem()) && var6.getCount() > var3) {
            var2 = var5;
            var3 = var6.getCount();
         }
      }

      return var2;
   }

   private ItemStack v() {
      if (b.player == null) {
         return ItemStack.EMPTY;
      } else {
         ItemStack var1 = b.player.getMainHandItem();
         if (this.b(var1)) {
            return var1;
         } else {
            ItemStack var2 = b.player.getOffhandItem();
            return this.b(var2) ? var2 : ItemStack.EMPTY;
         }
      }
   }

   private boolean b(ItemStack var1) {
      return var1 != null && !var1.isEmpty() ? this.a(var1.getItem()) : false;
   }

   private int c(int var1) {
      if (var1 < 16) {
         return new Color(255, 80, 80).getRGB();
      } else {
         return var1 < 32 ? new Color(255, 220, 80).getRGB() : Color.WHITE.getRGB();
      }
   }

   private int e(int var1) {
      if (var1 < 16) {
         return new Color(255, 80, 80).getRGB();
      } else {
         return var1 < 32 ? new Color(255, 220, 80).getRGB() : Color.BLACK.getRGB();
      }
   }

   public int w() {
      int var1 = 0;

      for (int var2 = 9; var2 < 45; var2++) {
         if (b.player == null) {
            return -1;
         }

         ItemStack var5 = b.player.getInventory().getItem(var2);
         BlockItem var3;
         Item var4;
         if (var5.isStackable() && (var4 = var5.getItem()) instanceof BlockItem && this.a(var3 = (BlockItem)var4)) {
            var1 += var5.getCount();
         }
      }

      return var1;
   }

   public int x() {
      if (b.player == null) {
         return 0;
      } else {
         int var3 = 0;

         for (int var4 = 0; var4 <= 8; var4++) {
            ItemStack var2 = b.player.getInventory().getItem(var4);
            BlockItem var1;
            Item var5;
            if (!var2.isEmpty() && (var5 = var2.getItem()) instanceof BlockItem && this.a(var1 = (BlockItem)var5)) {
               var3 += var2.getCount();
            }
         }

         ItemStack var7 = b.player.getOffhandItem();
         Item var6;
         if (!var7.isEmpty() && (var6 = var7.getItem()) instanceof BlockItem && this.a((BlockItem)var6)) {
            var3 += var7.getCount();
         }

         return var3;
      }
   }

   private d9 b(BlockPos var1) {
      d9 var2;
      if (this.f(var1) == null) {
         BlockPos var3 = this.y();
         if (var3 == null) {
            return null;
         }

         Direction var4 = this.c(var3);
         if (var4 == null) {
            return null;
         }

         var2 = new d9(var3, var4);
      } else {
         var2 = this.f(var1);
      }

      return c3.a(b.level.getBlockState(var2.j().relative(var2.k()))) ? var2 : null;
   }

   private Direction c(BlockPos var1) {
      ArrayList<d9> var2 = new ArrayList<>();
      BlockPos var3 = BlockPos.containing((double)Mth.floor(b.player.getX()), (double)Mth.floor(b.player.getY()), (double)Mth.floor(b.player.getZ()));
      if (this.d(var1.east()) && !var1.east().equals(var3)) {
         var2.add(new d9(var1.east(), Direction.EAST));
      }

      if (this.d(var1.north()) && !var1.north().equals(var3)) {
         var2.add(new d9(var1.north(), Direction.NORTH));
      }

      if (this.d(var1.south()) && !var1.south().equals(var3)) {
         var2.add(new d9(var1.south(), Direction.SOUTH));
      }

      if (this.d(var1.west()) && !var1.west().equals(var3)) {
         var2.add(new d9(var1.west(), Direction.WEST));
      }

      if (var2.isEmpty()) {
         return null;
      } else {
         Vec3 var4 = b.player.getDeltaMovement();
         double var5 = Math.hypot(var4.x, var4.z);
         if (var5 > 0.05) {
            var2.removeIf(candidate -> ScaffoldModule.a(var4, var5, candidate));
            if (var2.isEmpty()) {
               return null;
            }
         }

         if (this.B()) {
            var2.removeIf(this::b);
            if (var2.isEmpty()) {
               return null;
            }
         }

         var2.sort(Comparator.comparingDouble(candidate -> ScaffoldModule.a(var3, candidate)));
         var2.removeIf(ScaffoldModule::a);
         return ((d9)var2.getFirst()).k();
      }
   }

   private BlockPos y() {
      BlockPos var1 = BlockPos.containing((double)Mth.floor(b.player.getX()), (double)Mth.floor(b.player.getY()), (double)Mth.floor(b.player.getZ()));
      ArrayList<BlockPos> var2 = new ArrayList<>();
      Map var3 = this.f(5);

      for (Entry var5 : (Iterable<Entry>)var3.entrySet()) {
         if (this.g((BlockPos)var5.getKey())) {
            var2.add((BlockPos)var5.getKey());
         }
      }

      var2.removeIf(candidate -> ScaffoldModule.b(var1, candidate));
      if (var2.isEmpty()) {
         return null;
      } else {
         var2.sort(Comparator.comparingDouble(candidate -> ScaffoldModule.a(var1, candidate)));
         return (BlockPos)var2.getFirst();
      }
   }

   public boolean d(BlockPos var1) {
      return c3.a(b.level.getBlockState(var1));
   }

   public float a(Entity var1, BlockPos var2) {
      float var3 = (float)(var1.getX() - (double)var2.getX());
      float var4 = (float)(var1.getY() - (double)var2.getY());
      float var5 = (float)(var1.getZ() - (double)var2.getZ());
      return Mth.sqrt(var3 * var3 + var4 * var4 + var5 * var5);
   }

   public Block e(BlockPos var1) {
      return b.level.getBlockState(var1).getBlock();
   }

   public Map<BlockPos, Block> f(int var1) {
      HashMap var2 = new HashMap();
      LocalPlayer var3 = b.player;
      if (var3 == null) {
         return var2;
      } else {
         for (int var4 = var1; var4 >= -var1 + 1; var4--) {
            for (int var5 = var1; var5 >= -var1 + 1; var5--) {
               for (int var6 = var1; var6 >= -var1 + 1; var6--) {
                  BlockPos var7 = new BlockPos(var3.getBlockX() + var4, var3.getBlockY() + var5, var3.getBlockZ() + var6);
                  Block var8 = this.e(var7);
                  if (var8 != null) {
                     var2.put(var7, var8);
                  }
               }
            }
         }

         return var2;
      }
   }

   public d9 f(BlockPos var1) {
      if (this.g(var1.offset(-1, 0, 0))) {
         return new d9(var1.offset(-1, 0, 0), Direction.EAST);
      } else if (this.g(var1.offset(1, 0, 0))) {
         return new d9(var1.offset(1, 0, 0), Direction.WEST);
      } else if (this.g(var1.offset(0, 0, 1))) {
         return new d9(var1.offset(0, 0, 1), Direction.NORTH);
      } else if (this.g(var1.offset(0, 0, -1))) {
         return new d9(var1.offset(0, 0, -1), Direction.SOUTH);
      } else {
         return this.g(var1.offset(0, -1, 0)) ? new d9(var1.offset(0, -1, 0), Direction.UP) : null;
      }
   }

   public boolean g(BlockPos var1) {
      Block var2 = b.level.getBlockState(var1).getBlock();
      return !(var2 instanceof TrapDoorBlock) && !(var2 instanceof DoorBlock) && !(var2 instanceof FenceGateBlock)
         ? !o.contains(var2) && !c3.a(b.level.getBlockState(var1))
         : false;
   }

   public boolean g(int var1) {
      return b.level.getBlockState(BlockPos.containing(b.player.getX(), b.player.getY() - (double)var1, b.player.getZ())).isAir();
   }

   public static Vec3 a(BlockPos var0, Direction var1) {
      double var2 = (double)var0.getX() + 0.5;
      double var4 = (double)var0.getY() + 0.5;
      double var6 = (double)var0.getZ() + 0.5;
      if (var1 != Direction.UP && var1 != Direction.DOWN) {
         var4 += cc__6363.a(-0.3, 0.3);
      } else {
         var2 += cc__6363.a(-0.3, 0.3);
         var6 += cc__6363.a(-0.3, 0.3);
      }

      if (var1 == Direction.WEST || var1 == Direction.EAST) {
         var6 += cc__6363.a(-0.3, 0.3);
      }

      if (var1 == Direction.SOUTH || var1 == Direction.NORTH) {
         var2 += cc__6363.a(-0.3, 0.3);
      }

      return new Vec3(var2, var4, var6);
   }

   public static Vec3 b(BlockPos var0, Direction var1) {
      return new Vec3(
         (double)var0.getX() + 0.5 + (double)var1.getUnitVec3i().getX() * 0.5,
         (double)var0.getY() + 0.5 + (double)var1.getUnitVec3i().getY() * 0.5,
         (double)var0.getZ() + 0.5 + (double)var1.getUnitVec3i().getZ() * 0.5
      );
   }

   public static cA__6341 a(BlockPos var0, Direction var1, float var2, float var3) {
      if (b.player == null) {
         return null;
      } else {
         Vec3 var8 = c3.c != null ? c3.c : b.player.getEyePosition();
         Vec3 var9 = b(var0, var1);
         Vec3 var10 = Vec3.atLowerCornerOf(var1.getUnitVec3i());
         Vec3 var11 = dG__6447.b(var2, var3);
         Vec3 var12 = var9;
         double var13 = var11.dot(var10);
         double var6;
         if (Math.abs(var13) > 1.0E-6 && (var6 = var9.subtract(var8).dot(var10) / var13) > 0.0) {
            Vec3 var15 = var8.add(var11.scale(var6));
            Vec3 var5 = var15.subtract(var9);
            var12 = var9.add(Mth.clamp(var5.x, -0.3, 0.3), Mth.clamp(var5.y, -0.3, 0.3), Mth.clamp(var5.z, -0.3, 0.3));
         }

         cA__6341 var4;
         if (c3.a(b.player, (var4 = new cA__6341(var8, var12)).d(), var4.e(), var0, var1, true)) {
            return var4;
         } else {
            cA__6341 var19 = new cA__6341(var8, var9);
            if (c3.a(b.player, var19.d(), var19.e(), var0, var1, true)) {
               return var19;
            } else {
               for (int var16 = 0; var16 < 8; var16++) {
                  Vec3 var18 = var9.add(cc__6363.a(-0.3, 0.3), cc__6363.a(-0.3, 0.3), cc__6363.a(-0.3, 0.3));
                  cA__6341 var17 = new cA__6341(var8, var18);
                  if (c3.a(b.player, var17.d(), var17.e(), var0, var1, true)) {
                     return var17;
                  }
               }

               return var19;
            }
         }
      }
   }

   public void a(float var1, float var2) {
      if (b.player != null && b.gameMode != null && this.p != null) {
         float var3 = this.aM != null ? this.aM.d() : var2;
         double var4 = (double)c(var3, var2);
         int var6 = (int)(Math.abs(var4) / (double)var1);
         float var7 = var3;
         bh__6268 var8 = cP__6350.c;
         float var9 = this.p.b;

         for (int var10 = 0; var10 < var6; var10++) {
            float var11 = b((float)var4, var1);
            cP__6350.c = new bh__6268(var7 += var11, var9);
            cP__6350.g = true;
            dT__6454.b(b.gameMode, b.player, InteractionHand.MAIN_HAND);
            dd__6464.b = true;
         }

         cP__6350.c = var8 != null ? var8 : new bh__6268(var2, var9);
         cP__6350.g = true;
      }
   }

   private static boolean a(d9 var0, cA__6341 var1) {
      return var0 == null || var1 == null || !c3.a(b.player, var1.d(), var1.e(), var0.j(), var0.k(), true);
   }

   private static float b(float var0, float var1) {
      return Mth.clamp(var0, -Math.abs(var1), Math.abs(var1));
   }

   private static float c(float var0, float var1) {
      return Mth.wrapDegrees(var0 - var1);
   }

   private static float d(float var0, float var1) {
      return Math.abs(Mth.wrapDegrees(var0 - var1));
   }

   private static float e(float var0, float var1) {
      return (float)cc__6363.a((double)var0, (double)var1);
   }

   private static boolean c(ItemStack var0) {
      BlockItem var1;
      Item var2;
      return var0 != null && !var0.isEmpty() && (var2 = var0.getItem()) instanceof BlockItem
         ? !((var1 = (BlockItem)var2).getBlock() instanceof AirBlock)
         : false;
   }

   private boolean z() {
      return this.af.l();
   }

   private boolean A() {
      return this.z() && this.ag.l();
   }

   private boolean B() {
      return this.z() && this.am.l();
   }

   private float f(float var1, float var2) {
      return (float)cc__6363.a((double)var1, (double)var2);
   }

   private void d(String var1) {
      if (this.au.l()) {
         bU__6255.a(var1);
      }
   }

   private cA__6341 a(cA__6341 var1, float var2, float var3) {
      float var4 = this.ah.p() * this.aj.p();
      float var5 = this.ai.p() * this.aj.p();
      float var6 = Mth.wrapDegrees(var1.d() - var2);
      float var7 = Mth.clamp(var1.e(), -89.0F, 89.0F) - var3;
      float var8 = Mth.clamp(var6, -var4, var4);
      float var9 = Mth.clamp(var7, -var5, var5);
      if (Math.abs(var8) < 0.02F && Math.abs(var9) > 0.6F) {
         var8 = (var8 < 0.0F ? -1.0F : 1.0F) * this.f(0.05F, 0.2F);
      }

      if (Math.abs(var9) < 0.02F && Math.abs(var8) > 0.6F) {
         var9 = (var9 < 0.0F ? -1.0F : 1.0F) * this.f(0.04F, 0.12F);
      }

      float var10 = var2 + var8;
      float var11 = var3 + var9;
      if (this.aq.l()) {
         float var12 = this.ar.p();
         var10 += this.f(-var12, var12);
         var11 += this.f(-var12, var12) * 0.4F;
      }

      var11 = Mth.clamp(var11, -89.0F, 89.0F);
      if (Math.abs(Mth.wrapDegrees(var10 - var2)) < 0.008F) {
         var10 = var2 + 0.011F;
      }

      if (Math.abs(var11 - var3) < 0.004F) {
         var11 = Mth.clamp(var3 + (var11 >= 89.0F ? -0.006F : 0.006F), -89.0F, 89.0F);
      }

      this.aw = Mth.wrapDegrees(var10 - var2);
      this.ax = var11 - var3;
      return new cA__6341(Mth.wrapDegrees(var10), var11);
   }

   private boolean c(BlockPos var1, Direction var2) {
      if (var1 != null && var2 != null && b.player != null) {
         Vec3 var7 = new Vec3((double)var2.getStepX(), (double)var2.getStepY(), (double)var2.getStepZ());
         Vec3 var8 = b(var1, var2);
         Vec3 var9 = c3.c != null ? c3.c : b.player.getEyePosition();
         Vec3 var6 = var2.getStepY() == 0 ? new Vec3(var8.x - var9.x, 0.0, var8.z - var9.z) : var8.subtract(var9);
         double var3;
         Vec3 var5;
         return var6.lengthSqr() > 1.0E-6 && var6.normalize().dot(var7) <= 0.0
            ? false
            : !this.ak.l()
               || !((var5 = var8.subtract(var9)).lengthSqr() > 1.0E-6)
               || !((var3 = var5.normalize().dot(var7)) <= 0.0) && !(Math.toDegrees(Math.acos(var3)) > (double)this.al.p());
      } else {
         return true;
      }
   }

   private boolean C() {
      if (!this.z()) {
         return true;
      } else {
         if (this.as.l()) {
            long var1 = (long)this.at.p();
            if (this.ap.l() && b.player != null && b.player.isShiftKeyDown()) {
               var1 += 120L;
            }

            if (System.currentTimeMillis() - this.av < var1) {
               this.ay++;
               return false;
            }
         }

         return !this.B() || this.aF == null || this.c(this.aF.j(), this.aF.k());
      }
   }

   private static double a(BlockPos var0, BlockPos var1) {
      return var1.distSqr(var0);
   }

   private static boolean b(BlockPos var0, BlockPos var1) {
      return var1.getY() >= var0.getY();
   }

   private static boolean a(d9 var0) {
      return !c3.a(b.level.getBlockState(var0.j().relative(var0.k())));
   }

   private static double a(BlockPos var0, d9 var1) {
      return var1.j().distSqr(var0);
   }

   private boolean b(d9 var1) {
      return !this.c(var1.j().relative(var1.k().getOpposite()), var1.k());
   }

   private static boolean a(Vec3 var0, double var1, d9 var3) {
      Direction var4 = var3.k();
      return (var0.x * (double)var4.getStepX() + var0.z * (double)var4.getStepZ()) / var1 < 0.3;
   }

   private Boolean D() {
      return this.af.l() && this.as.l();
   }

   private Boolean E() {
      return this.af.l();
   }

   private Boolean F() {
      return this.af.l() && this.aq.l();
   }

   private Boolean G() {
      return this.af.l();
   }

   private Boolean H() {
      return this.af.l();
   }

   private Boolean I() {
      return this.af.l();
   }

   private Boolean J() {
      return this.af.l();
   }

   private Boolean K() {
      return this.af.l();
   }

   private Boolean L() {
      return this.af.l() && this.ak.l();
   }

   private Boolean M() {
      return this.af.l();
   }

   private Boolean N() {
      return this.af.l();
   }

   private Boolean O() {
      return this.af.l() && this.ag.l();
   }

   private Boolean P() {
      return this.af.l() && this.ag.l();
   }

   private Boolean Q() {
      return this.af.l();
   }

   private static Boolean R() {
      return false;
   }

   private Boolean S() {
      return this.aa.l();
   }

   private Boolean T() {
      return this.aa.l();
   }

   private Boolean U() {
      return this.V.l();
   }

   private Boolean V() {
      return this.V.l();
   }

   private Boolean W() {
      return this.T.l();
   }

   private Boolean X() {
      return this.x.l();
   }

   private Boolean Y() {
      return this.x.l();
   }

   private Boolean Z() {
      return this.r.b("Telly");
   }

   private Boolean aa() {
      return this.F.l();
   }

   private Boolean ab() {
      return this.r.b("Telly");
   }

   private Boolean ac() {
      return this.r.b("Telly");
   }

   private Boolean ad() {
      return this.r.b("Normal");
   }

   private Boolean ae() {
      return this.A.l();
   }

   private Boolean af() {
      return this.r.b("Telly");
   }

   static Minecraft ag() {
      return b;
   }

   static Minecraft ah() {
      return b;
   }

   static Minecraft ai() {
      return b;
   }
}


