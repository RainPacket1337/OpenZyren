package a;

import com.mojang.blaze3d.platform.InputConstants;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "Scaffold Speed Limiter",
   description = "Limits horizontal speed while scaffolding",
   category = ModuleCategory.MOVEMENT
)
public class ScaffoldSpeedLimiterModule extends Module {
   public FloatValue settingStopSpeed = ValueBuilder.create(this, "Stop Speed").defaultValue(4.0F).increment(0.1F).minimum(0.1F).maximum(20.0F).build().asFloat();
   public FloatValue settingResumeSpeed = ValueBuilder.create(this, "Resume Speed").defaultValue(3.0F).increment(0.1F).minimum(0.0F).maximum(20.0F).build().asFloat();
   public BooleanValue settingAutoSneak = ValueBuilder.create(this, "AutoSneak").defaultValue(false).build().asBoolean();
   public FloatValue settingBlocks = ValueBuilder.create(this, "Blocks").defaultValue(4.0F).increment(1.0F).minimum(1.0F).maximum(64.0F).build().asFloat();
   public FloatValue settingSneakTicks = ValueBuilder.create(this, "Sneak Ticks").defaultValue(3.0F).increment(1.0F).minimum(1.0F).maximum(20.0F).build().asFloat();
   public BooleanValue settingNotWhileSpace = ValueBuilder.create(this, "Not While Space").defaultValue(false).build().asBoolean();
   public BooleanValue settingDebug = ValueBuilder.create(this, "Debug").defaultValue(false).build().asBoolean();
   private boolean u;
   private Player v;
   private Level w;
   private Integer x;
   private double y;
   private double z;
   private double A;
   private String B = "";
   private boolean C;
   private int D;
   private boolean E;
   private Integer F;
   private final List<String> G = new ArrayList<>();
   private final Item[] H = new Item[10];

   @Subscribe
   public void onMoveInput(MoveInputEvent paramMoveInputEvent) {
      try {
         this.q();
         if (!this.c()) {
            this.d("模块/Scaffold 关闭或玩家环境不可用");
            return;
         }

         this.r();
         this.s();
         Double localDouble = this.t();
         this.b(paramMoveInputEvent);
         if (localDouble == null) {
            return;
         }

         float localFloat = a(this.settingStopSpeed.getValue(), 0.1F, 20.0F);
         float localFloat2 = Math.min(a(this.settingResumeSpeed.getValue(), 0.0F, 20.0F), Math.max(0.0F, localFloat - 0.1F));
         if (this.u) {
            if (localDouble <= (double)localFloat2) {
               this.u = false;
               this.f("恢复移动输入：" + String.format("%.2f", localDouble) + " BPS <= " + String.format("%.2f", localFloat2));
            }
         } else if (localDouble > (double)localFloat) {
            this.u = true;
            this.f("暂停移动输入：" + String.format("%.2f", localDouble) + " BPS > " + String.format("%.2f", localFloat));
         }

         if (this.u) {
            paramMoveInputEvent.setForward(0.0F);
            paramMoveInputEvent.setStrafe(0.0F);
         }

         this.B = "";
      } catch (Throwable caughtThrowable) {
         this.a(caughtThrowable);
      }
   }

   @Subscribe
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
      if (paramClientTickEvent.getPhase() == EventPhase.PRE) {
         try {
            this.q();
            if (!this.c()) {
               this.d("模块/Scaffold 关闭或玩家环境不可用");
            } else {
               this.r();
               if (!this.settingAutoSneak.getValue()) {
                  this.u();
               }
            }
         } catch (Throwable caughtThrowable) {
            this.a(caughtThrowable);
         }
      }
   }

   @Subscribe
   public void onClientKey(ClientKeyEvent paramClientKeyEvent) {
      if (paramClientKeyEvent.getKeyCode() == 32) {
         this.C = paramClientKeyEvent.isPressed();
         if (this.C && this.settingNotWhileSpace.getValue()) {
            this.d("按住空格");
         }
      }
   }

   @Subscribe
   public void onMonitoredPacket(MonitoredPacketEvent paramMonitoredPacketEvent) {
      Packet localPacket;
      if (paramMonitoredPacketEvent.getPhase() == EventPhase.SEND && (localPacket = paramMonitoredPacketEvent.getPacket()) instanceof ServerboundUseItemOnPacket) {
         ServerboundUseItemOnPacket localServerboundUseItemOnPacket = (ServerboundUseItemOnPacket)localPacket;

         try {
            if (!this.c()) {
               this.d("放置计数暂停");
               return;
            }

            if (!this.settingAutoSneak.getValue()) {
               this.u();
               return;
            }

            this.r();
            boolean localBoolean = localServerboundUseItemOnPacket.getHand() == InteractionHand.OFF_HAND;
            int localInt = localBoolean ? 9 : minecraft.player.getInventory().getSelectedSlot();
            if (localInt < 0 || localInt > 9 || !localBoolean && localInt > 8) {
               return;
            }

            ItemStack localItemStack = localBoolean ? minecraft.player.getOffhandItem() : minecraft.player.getInventory().getItem(localInt);
            Item localItem = localItemStack.isEmpty() ? this.H[localInt] : localItemStack.getItem();
            this.H[localInt] = localItemStack.getItem();
            if (localItem == null || !(localItem instanceof BlockItem)) {
               return;
            }

            BlockHitResult localBlockHitResult = localServerboundUseItemOnPacket.getHitResult();
            BlockPos localBlockPos = localBlockHitResult.getBlockPos();
            String localString = localServerboundUseItemOnPacket.getHand() + ":" + localBlockPos.getX() + "," + localBlockPos.getY() + "," + localBlockPos.getZ() + ":" + localBlockHitResult.getDirection() + ":" + localServerboundUseItemOnPacket.getSequence();
            if (this.G.contains(localString)) {
               return;
            }

            this.G.add(localString);
            if (this.G.size() > 128) {
               this.G.remove(0);
            }

            this.D++;
            int localInt2 = (int)a(this.settingBlocks.getValue(), 1.0F, 64.0F);
            if (this.D >= localInt2) {
               this.D %= localInt2;
               this.E = true;
            }
         } catch (Throwable caughtThrowable) {
            this.a(caughtThrowable);
         }
      }
   }

   @Subscribe
   public void onWorldChange(WorldChangeEvent paramWorldChangeEvent) {
      this.d("切换世界");
   }

   private boolean c() {
      if (!this.isEnabled()) {
         return false;
      } else {
         ScaffoldModule localScaffoldModule = (ScaffoldModule)NavenClient.getInstance().getModuleManager().getModule(ScaffoldModule.class);
         return localScaffoldModule != null && localScaffoldModule.isEnabled() ? minecraft.player != null && minecraft.level != null && minecraft.screen == null && minecraft.player.isAlive() && (!this.settingNotWhileSpace.getValue() || !this.C) : false;
      }
   }

   private void q() {
      this.C = this.settingNotWhileSpace.getValue() && minecraft.getWindow() != null && InputConstants.isKeyDown(minecraft.getWindow(), 32);
   }

   private void r() {
      int localInt = minecraft.player.tickCount;
      if (this.v != minecraft.player || this.w != minecraft.level || this.x != null && localInt < this.x) {
         this.d("重新建立速度采样");
         this.v = minecraft.player;
         this.w = minecraft.level;
      }
   }

   private void s() {
      if (!this.settingAutoSneak.getValue()) {
         this.u();
      } else {
         for (int index = 0; index < 9; index++) {
            this.H[index] = minecraft.player.getInventory().getItem(index).getItem();
         }

         this.H[9] = minecraft.player.getOffhandItem().getItem();
      }
   }

   private void b(MoveInputEvent paramMoveInputEvent) {
      if (!this.settingAutoSneak.getValue()) {
         this.u();
      } else {
         int localInt = minecraft.player.tickCount;
         if (this.E) {
            this.F = localInt + (int)a(this.settingSneakTicks.getValue(), 1.0F, 20.0F);
            this.E = false;
            this.f("AutoSneak：开始潜行");
         }

         if (this.F != null) {
            if (localInt < this.F) {
               paramMoveInputEvent.setSneaking(true);
            } else {
               this.F = null;
               this.f("AutoSneak：结束潜行");
            }
         }
      }
   }

   private Double t() {
      int localInt = minecraft.player.tickCount;
      double localDouble = minecraft.player.getX();
      double localDouble2 = minecraft.player.getZ();
      if (this.x == null) {
         this.x = localInt;
         this.y = localDouble;
         this.z = localDouble2;
         return null;
      } else if (localInt == this.x) {
         return this.A;
      } else {
         double localDouble3 = localDouble - this.y;
         double localDouble4 = localDouble2 - this.z;
         double localDouble5 = Math.sqrt(localDouble3 * localDouble3 + localDouble4 * localDouble4) * 20.0 / (double)(localInt - this.x);
         this.x = localInt;
         this.y = localDouble;
         this.z = localDouble2;
         this.A = localDouble5;
         return localDouble5;
      }
   }

   private void a(Throwable paramThrowable) {
      this.d("读取失败，停止干预");
      String localString = String.valueOf(paramThrowable);
      if (!localString.equals(this.B)) {
         this.f("读取失败：" + localString);
      }

      this.B = localString;
   }

   private void d(String paramString) {
      if (this.u) {
         this.f("恢复移动输入：" + paramString);
      }

      this.u = false;
      this.v = null;
      this.w = null;
      this.x = null;
      this.A = 0.0;
      this.u();
   }

   private void u() {
      this.D = 0;
      this.E = false;
      this.F = null;
      this.G.clear();
      this.H[0] = null;

      for (int index = 1; index < 10; index++) {
         this.H[index] = null;
      }
   }

   private void f(String paramString) {
      if (this.settingDebug.getValue()) {
         ChatMessages.a("[Scaffold Speed Limiter] " + paramString);
      }
   }

   private static float a(float paramFloat, float paramFloat2, float paramFloat3) {
      return Math.max(paramFloat2, Math.min(paramFloat3, paramFloat));
   }

   @Override
   public void onEnable() {
      this.d("重新启用");
   }

   @Override
   public void onDisable() {
      this.d("已关闭");
   }
}
