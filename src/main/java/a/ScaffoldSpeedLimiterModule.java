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
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "Scaffold Speed Limiter",
   c = "Limits horizontal speed while scaffolding",
   d = ModuleCategory.MOVEMENT
)
public class ScaffoldSpeedLimiterModule extends Module {
   public cm__636d m = cI__6349.a(this, "Stop Speed").a(4.0F).d(0.1F).b(0.1F).c(20.0F).a().d();
   public cm__636d o = cI__6349.a(this, "Resume Speed").a(3.0F).d(0.1F).b(0.0F).c(20.0F).a().d();
   public cl__636c p = cI__6349.a(this, "AutoSneak").a(false).a().c();
   public cm__636d q = cI__6349.a(this, "Blocks").a(4.0F).d(1.0F).b(1.0F).c(64.0F).a().d();
   public cm__636d r = cI__6349.a(this, "Sneak Ticks").a(3.0F).d(1.0F).b(1.0F).c(20.0F).a().d();
   public cl__636c s = cI__6349.a(this, "Not While Space").a(false).a().c();
   public cl__636c t = cI__6349.a(this, "Debug").a(false).a().c();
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

   @b
   public void a(cz__637a var1) {
      try {
         this.q();
         if (!this.c()) {
            this.d("模块/Scaffold 关闭或玩家环境不可用");
            return;
         }

         this.r();
         this.s();
         Double var2 = this.t();
         this.b(var1);
         if (var2 == null) {
            return;
         }

         float var3 = a(this.m.p(), 0.1F, 20.0F);
         float var4 = Math.min(a(this.o.p(), 0.0F, 20.0F), Math.max(0.0F, var3 - 0.1F));
         if (this.u) {
            if (var2 <= (double)var4) {
               this.u = false;
               this.f("恢复移动输入：" + String.format("%.2f", var2) + " BPS <= " + String.format("%.2f", var4));
            }
         } else if (var2 > (double)var3) {
            this.u = true;
            this.f("暂停移动输入：" + String.format("%.2f", var2) + " BPS > " + String.format("%.2f", var3));
         }

         if (this.u) {
            var1.a(0.0F);
            var1.b(0.0F);
         }

         this.B = "";
      } catch (Throwable var5) {
         this.a(var5);
      }
   }

   @b
   public void a(dQ__6451 var1) {
      if (var1.a() == n__6e.PRE) {
         try {
            this.q();
            if (!this.c()) {
               this.d("模块/Scaffold 关闭或玩家环境不可用");
            } else {
               this.r();
               if (!this.p.l()) {
                  this.u();
               }
            }
         } catch (Throwable var3) {
            this.a(var3);
         }
      }
   }

   @b
   public void a(O__4f var1) {
      if (var1.c() == 32) {
         this.C = var1.e();
         if (this.C && this.s.l()) {
            this.d("按住空格");
         }
      }
   }

   @b
   public void a(V__56 var1) {
      Packet var2;
      if (var1.c() == n__6e.SEND && (var2 = var1.e()) instanceof ServerboundUseItemOnPacket) {
         ServerboundUseItemOnPacket var3 = (ServerboundUseItemOnPacket)var2;

         try {
            if (!this.c()) {
               this.d("放置计数暂停");
               return;
            }

            if (!this.p.l()) {
               this.u();
               return;
            }

            this.r();
            boolean var4 = var3.getHand() == InteractionHand.OFF_HAND;
            int var5 = var4 ? 9 : b.player.getInventory().getSelectedSlot();
            if (var5 < 0 || var5 > 9 || !var4 && var5 > 8) {
               return;
            }

            ItemStack var7 = var4 ? b.player.getOffhandItem() : b.player.getInventory().getItem(var5);
            Item var8 = var7.isEmpty() ? this.H[var5] : var7.getItem();
            this.H[var5] = var7.getItem();
            if (var8 == null || !(var8 instanceof BlockItem)) {
               return;
            }

            BlockHitResult var9 = var3.getHitResult();
            BlockPos var10 = var9.getBlockPos();
            String var11 = var3.getHand() + ":" + var10.getX() + "," + var10.getY() + "," + var10.getZ() + ":" + var9.getDirection() + ":" + var3.getSequence();
            if (this.G.contains(var11)) {
               return;
            }

            this.G.add(var11);
            if (this.G.size() > 128) {
               this.G.remove(0);
            }

            this.D++;
            int var12 = (int)a(this.q.p(), 1.0F, 64.0F);
            if (this.D >= var12) {
               this.D %= var12;
               this.E = true;
            }
         } catch (Throwable var13) {
            this.a(var13);
         }
      }
   }

   @b
   public void a(df__6466 var1) {
      this.d("切换世界");
   }

   private boolean c() {
      if (!this.m()) {
         return false;
      } else {
         ScaffoldModule var1 = (ScaffoldModule)NavenClient.b().h().a(ScaffoldModule.class);
         return var1 != null && var1.m() ? b.player != null && b.level != null && b.screen == null && b.player.isAlive() && (!this.s.l() || !this.C) : false;
      }
   }

   private void q() {
      this.C = this.s.l() && b.getWindow() != null && InputConstants.isKeyDown(b.getWindow(), 32);
   }

   private void r() {
      int var1 = b.player.tickCount;
      if (this.v != b.player || this.w != b.level || this.x != null && var1 < this.x) {
         this.d("重新建立速度采样");
         this.v = b.player;
         this.w = b.level;
      }
   }

   private void s() {
      if (!this.p.l()) {
         this.u();
      } else {
         for (int var1 = 0; var1 < 9; var1++) {
            this.H[var1] = b.player.getInventory().getItem(var1).getItem();
         }

         this.H[9] = b.player.getOffhandItem().getItem();
      }
   }

   private void b(cz__637a var1) {
      if (!this.p.l()) {
         this.u();
      } else {
         int var2 = b.player.tickCount;
         if (this.E) {
            this.F = var2 + (int)a(this.r.p(), 1.0F, 20.0F);
            this.E = false;
            this.f("AutoSneak：开始潜行");
         }

         if (this.F != null) {
            if (var2 < this.F) {
               var1.b(true);
            } else {
               this.F = null;
               this.f("AutoSneak：结束潜行");
            }
         }
      }
   }

   private Double t() {
      int var1 = b.player.tickCount;
      double var2 = b.player.getX();
      double var4 = b.player.getZ();
      if (this.x == null) {
         this.x = var1;
         this.y = var2;
         this.z = var4;
         return null;
      } else if (var1 == this.x) {
         return this.A;
      } else {
         double var6 = var2 - this.y;
         double var8 = var4 - this.z;
         double var10 = Math.sqrt(var6 * var6 + var8 * var8) * 20.0 / (double)(var1 - this.x);
         this.x = var1;
         this.y = var2;
         this.z = var4;
         this.A = var10;
         return var10;
      }
   }

   private void a(Throwable var1) {
      this.d("读取失败，停止干预");
      String var2 = String.valueOf(var1);
      if (!var2.equals(this.B)) {
         this.f("读取失败：" + var2);
      }

      this.B = var2;
   }

   private void d(String var1) {
      if (this.u) {
         this.f("恢复移动输入：" + var1);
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

      for (int var1 = 1; var1 < 10; var1++) {
         this.H[var1] = null;
      }
   }

   private void f(String var1) {
      if (this.t.l()) {
         bU__6255.a("[Scaffold Speed Limiter] " + var1);
      }
   }

   private static float a(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   @Override
   public void e() {
      this.d("重新启用");
   }

   @Override
   public void f() {
      this.d("已关闭");
   }
}
