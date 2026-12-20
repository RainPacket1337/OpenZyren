package a;

import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundDisconnectPacket;
import net.minecraft.network.protocol.common.ClientboundPingPacket;
import net.minecraft.network.protocol.common.ClientboundTransferPacket;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundHurtAnimationPacket;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ClientboundStartConfigurationPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "AttackReduce",
   c = "受击时 Choke 自身击退与 Ping，并在释放后按序反击",
   d = ModuleCategory.COMBAT
)
public class AttackReduceModule extends Module {
   private static final Logger m = LogManager.getLogger("AttackReduce");
   private static final int o = 5;
   private static final int p = 1000;
   private static final String q = "PerTick";
   private static final int r = 512;
   private static final long s = 250L;
   public cm__636d t = cI__6349.a(this, "Attack Count").b(1.0F).c(12.0F).a(6.0F).d(1.0F).a().d();
   public cm__636d u = cI__6349.a(this, "Target Range").b(1.0F).c(6.0F).a(4.0F).d(0.1F).a().d();
   public cl__636c v = cI__6349.a(this, "Require Sprinting").a(false).a().c();
   public cl__636c w = cI__6349.a(this, "Not During Scaffold").a(true).a().c();
   public cl__636c x = cI__6349.a(this, "Not During Eating").a(true).a().c();
   public cl__636c y = cI__6349.a(this, "Pause Aura").a(false).a().c();
   public cl__636c z = cI__6349.a(this, "Choke Velocity").a(true).a().c();
   public cl__636c A = cI__6349.a(this, "Choke Buffer Protection").a(this.z::l).a(true).a().c();
   public cm__636d B = cI__6349.a(this, "Choke Timeout").a(this.z::l).b(1.0F).c(40.0F).a(10.0F).d(1.0F).a().d();
   public cl__636c C = cI__6349.a(this, "Choke Indicator").a(this.z::l).a(true).a().c();
   public cl__636c D = cI__6349.a(this, "Rotate To Target").a(true).a().c();
   public cl__636c E = cI__6349.a(this, "Restore Rotation").a(false).a().c();
   public cl__636c F = cI__6349.a(this, "Debug").a(true).a().c();
   public cl__636c G = cI__6349.a(this, "Motion Packet Debug").a(false).a().c();
   private Entity H;
   private int I = -1;
   private int J = 0;
   private int K = -1;
   private int L = 0;
   private int M = -999;
   private int N = -999;
   private double O = 0.0;
   private double P = 0.0;
   private double Q = 0.0;
   private double R = 0.0;
   private Entity S;
   private int T = 0;
   private int U = -1;
   private float V = 0.0F;
   private float W = 0.0F;
   private boolean X = false;
   private J__4a Y;
   private boolean Z = false;
   private String aa = "";
   private String ab = "";
   private boolean ac = false;
   private boolean ad = false;
   private final Deque<Packet<?>> ae = new ArrayDeque<>();
   private boolean af = false;
   private J__4a ag;
   private int ah = -999;
   private long ai = 0L;
   private int aj = 10;
   private int ak = -1;
   private boolean al = false;
   private boolean am = false;
   private boolean an = false;
   private String ao = "";
   private long ap = 0L;
   private int aq = 0;
   private I__49 ar;
   private K__4b as;

   @Override
   public void e() {
      this.y();
      this.ar = null;
      this.al = false;
      this.an = false;
      this.ao = "";
      this.am = false;
      this.aq++;
   }

   @Override
   public void f() {
      this.D();
      this.t();
      this.A();
   }

   @b
   public void a(df__6466 var1) {
      this.D();
      this.t();
   }

   @b
   public void a(dQ__6451 var1) {
      if (var1.a() == n__6e.PRE) {
         this.L++;
         if (!this.I()) {
            this.b(false);
         } else if (!this.H()) {
            this.H = null;
            this.I = -1;
            this.b(false);
         } else {
            this.F();
            this.b(false);
            this.w();
            this.x();
         }
      }
   }

   @b
   public void a(R__52 var1) {
      if (this.a(var1.c())) {
         var1.a(true);
      }
   }

   @b
   public void a(dz__647a var1) {
      this.b(var1);
   }

   private boolean a(Packet<?> var1) {
      if (this.ad) {
         return false;
      } else {
         if (this.ac && !this.a(this.ag)) {
            if (!this.r()) {
               this.t();
               this.D();
            } else {
               this.f("世界切换同步清理");
            }
         }

         if (!this.H()) {
            if (this.ac && var1 instanceof ClientboundPingPacket) {
               this.ae.add(var1);
               this.a("世界切换同步清理", false, true);
               return true;
            } else {
               return false;
            }
         } else if (!this.I() && !this.ac) {
            return false;
         } else if (this.b(var1)) {
            return true;
         } else if (!this.I()) {
            return false;
         } else {
            this.f(var1);
            this.g(var1);
            this.h(var1);
            return false;
         }
      }
   }

   private boolean b(Packet<?> var1) {
      if (this.ad) {
         return false;
      } else if (this.c(var1)) {
         if (this.ac) {
            this.f("世界/连接边界");
         } else {
            this.t();
         }

         this.D();
         return false;
      } else if (var1 instanceof ClientboundPlayerPositionPacket) {
         this.f("服务端位置校正");
         return false;
      } else if (this.ac) {
         boolean var5 = var1 instanceof ClientboundPingPacket;
         if (var5 || !this.af && this.d(var1)) {
            this.ae.add(var1);
            if (this.A.l() && this.ae.size() >= 512) {
               this.a("缓存上限保护", true, true);
            } else if (System.currentTimeMillis() - this.ai >= (long)this.aj * 50L) {
               this.a("设定延迟到期", true, true);
            }

            return true;
         } else {
            return false;
         }
      } else if (this.c() && this.I() && !this.J() && !this.q() && b.player.isAlive() && System.currentTimeMillis() >= this.ap && this.d(var1)) {
         Vec3 var2 = this.e(var1);
         if (var2 != null && !(var2.y <= 0.0) && (var2.x != 0.0 || var2.z != 0.0)) {
            ClientPacketListener var3 = b.getConnection();
            if (var3 == null) {
               return false;
            } else {
               if (this.K == this.J || this.L - this.M > 5) {
                  this.J++;
               }

               this.M = this.L;
               this.R = 0.0;
               this.h(var1);
               this.y();
               J__4a var4 = new J__4a(var3, b.level, b.player);
               this.ae.clear();
               this.ae.add(var1);
               this.af = false;
               this.ac = true;
               this.ah = this.L;
               this.ai = System.currentTimeMillis();
               this.aj = a(Math.round(this.B.p()), 1, 40);
               this.as = new K__4b(this.ai, this.aj * 50);
               this.ak = this.J;
               this.ag = var4;
               this.an = true;
               this.al = false;
               this.ar = null;
               this.h("choke 开始 seq=" + this.ak + " timeout=" + this.aj + " ticks");
               this.s();
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean c(Packet<?> var1) {
      return var1 instanceof ClientboundRespawnPacket
         || var1 instanceof ClientboundLoginPacket
         || var1 instanceof ClientboundDisconnectPacket
         || var1 instanceof ClientboundTransferPacket
         || var1 instanceof ClientboundStartConfigurationPacket;
   }

   private boolean d(Packet<?> var1) {
      if (this.H() && var1 instanceof ClientboundSetEntityMotionPacket var2 && var2.getId() == b.player.getId()) {
         return true;
      }

      return false;
   }

   private Vec3 e(Packet<?> var1) {
      if (!this.d(var1)) {
         return null;
      } else {
         ClientboundSetEntityMotionPacket var2 = (ClientboundSetEntityMotionPacket)var1;
         Vec3 var3 = var2.getMovement();
         return new Vec3(var3.x * 8000.0, var3.y * 8000.0, var3.z * 8000.0);
      }
   }

   private boolean c() {
      return this.z.l();
   }

   private boolean q() {
      BlinkModule var1 = (BlinkModule)NavenClient.b().h().a(BlinkModule.class);
      return var1 != null && var1.m();
   }

   private boolean a(J__4a var1) {
      return var1 != null && this.H() && this.a(var1.b, b.level) && this.a(var1.c, b.player) && this.a(var1.a, b.getConnection());
   }

   private boolean r() {
      return this.ag != null && this.a(this.ag.a, b.getConnection());
   }

   private boolean a(Object var1, Object var2) {
      return var1 == var2 || var1 != null && var1.equals(var2);
   }

   private void a(String var1, boolean var2, boolean var3) {
      if (this.ac) {
         if (!this.al || !this.an || var2 && this.an && "缓存上限保护".equals(var1)) {
            this.ao = var1;
         }

         this.al = true;
         if (!var2) {
            this.an = false;
         }

         if (var3) {
            this.s();
         }
      }
   }

   private void s() {
      if (!this.am) {
         this.am = true;
         int var1 = ++this.aq;
         this.a(this::c);
      }
   }

   private void b(boolean var1) {
      if (!this.ad) {
         if (this.ac && !this.a(this.ag)) {
            if (!this.r()) {
               this.t();
               this.D();
               return;
            }

            this.f("玩家/世界上下文变化");
         }

         boolean var2 = this.H() && this.I() && this.c() && !this.J() && !this.q() && b.player.isAlive();
         if (!var2) {
            this.d("模块关闭/暂停/玩家无效");
         }

         if (this.ar != null && this.ar.c && !this.a(this.ar.d)) {
            this.d("释放后的上下文失效");
         }

         if (this.ac) {
            if (var2 && b.isSameThread()) {
               if (var1) {
                  this.F();
               }

               if (!this.al && this.G() != null) {
                  this.a("发现有效目标", true, false);
               }

               if (this.A.l() && this.ae.size() >= 512) {
                  this.a("缓存上限保护", true, false);
               }
            }

            if (System.currentTimeMillis() - this.ai >= (long)this.aj * 50L) {
               this.a("设定延迟到期", true, false);
            }

            if (this.al) {
               if (var1 && b.isSameThread()) {
                  this.c(var2);
               } else {
                  this.a(this.ao, this.an, true);
               }
            }
         }
      }
   }

   private void a(Packet<?> var1, ClientGamePacketListener var2) {
      ((Packet<ClientGamePacketListener>)(Packet<?>)var1).handle(var2);
   }

   private void c(boolean var1) {
      if (this.ac && !this.ad) {
         int var2 = this.ae.size();
         int var3 = 0;
         int var4 = this.ak;
         J__4a var5 = this.ag;
         String var6 = this.ao;
         long var7 = System.currentTimeMillis() - this.ai;
         long var9 = (long)this.aj * 50L;
         boolean var11 = this.an && var1;
         this.ad = true;
         this.af = true;

         try {
            for (Packet var13 : this.ae) {
               if (!this.a(var5.a, b.getConnection())) {
                  var11 = false;
                  break;
               }

               if (this.af && !(var13 instanceof ClientboundPingPacket)) {
                  var3++;
               } else {
                  try {
                     this.a(var13, var5.a);
                  } catch (Exception var18) {
                     var11 = false;
                     this.j("choke 回放学包异常 " + var18);
                  }
               }
            }

            var11 = var11 && this.an && this.a(var5) && b.player.isAlive();
         } finally {
            this.ad = false;
            this.t();
         }

         var11 = var11 && var4 == this.J;
         if (var11) {
            this.ar = new I__49(var4, this.L, true, var5);
         } else {
            this.K = this.J;
            this.y();
         }

         this.h("choke 已释放 " + (var2 - var3) + " 个包" + (var3 > 0 ? "，丢弃击退 " + var3 : "") + "，原因 " + var6 + "，耗时 " + var7 + "ms（计划 " + var9 + "ms），攻击=" + var11);
         if (var11) {
            this.F();
            this.w();
            this.x();
         }
      }
   }

   private void d(String var1) {
      boolean var2 = this.ac || this.ar != null;
      this.ar = null;
      this.ap = System.currentTimeMillis() + 250L;
      if (var2) {
         this.K = this.J;
         this.y();
      }

      this.a(var1, false, true);
   }

   private void f(String var1) {
      if (this.ac) {
         this.af = true;
      }

      this.d(var1);
   }

   private void t() {
      this.as = null;
      this.ac = false;
      this.af = false;
      this.ae.clear();
      this.ar = null;
      this.ag = null;
      this.al = false;
      this.an = false;
      this.ak = -1;
      this.am = false;
      this.aq++;
   }

   private boolean f(Packet<?> var1) {
      if (!(var1 instanceof ClientboundDamageEventPacket var2)) {
         return false;
      } else if (!this.H() || var2.entityId() != b.player.getId()) {
         return true;
      } else if (!this.ac && (this.ar == null || this.ar.a != this.J || this.K == this.J)) {
         this.u();
         return true;
      } else {
         return true;
      }
   }

   private boolean g(Packet<?> var1) {
      if (!(var1 instanceof ClientboundHurtAnimationPacket var2)) {
         return false;
      } else if (!this.H() || var2.id() != b.player.getId()) {
         return true;
      } else if (!this.ac && (this.ar == null || !this.ar.c || this.ar.a != this.J)) {
         this.u();
         return true;
      } else {
         return true;
      }
   }

   private void h(Packet<?> var1) {
      if (var1 instanceof ClientboundSetEntityMotionPacket var2 && this.H()) {
         Vec3 var3 = var2.getMovement();
         this.O = var3.x * 8000.0;
         this.P = var3.y * 8000.0;
         this.Q = var3.z * 8000.0;
         double var4 = Math.max(Math.abs(this.O), Math.max(Math.abs(this.P), Math.abs(this.Q)));
         this.R = Math.max(this.R, var4);
         this.N = this.L;
         if (this.G.l()) {
            this.h("S27 entity=" + var2.getId() + " tick=" + this.L + " x=" + this.O + " y=" + this.P + " z=" + this.Q + " max=" + this.R);
         }

         return;
      }
   }

   private void u() {
      if (this.K == this.J || this.L - this.M > 5) {
         this.J++;
      }

      this.M = this.L;
      this.R = 0.0;
      this.h("检测到受击 seq=" + this.J);
   }

   private int v() {
      return Math.max(1, (int)Math.floor((double)this.t.p()));
   }

   private void w() {
      if (!this.ac && !this.ad) {
         if (this.J()) {
            this.y();
            this.K = this.J;
            this.R = 0.0;
         } else if (this.K == this.J) {
            this.ar = null;
         } else {
            int var1 = this.ar != null && this.ar.a == this.J ? this.ar.b : this.M;
            if (this.L - var1 > 5) {
               this.K = this.J;
               this.R = 0.0;
            } else if (this.R < 1000.0) {
               this.h("跳过触发：协议击退过小 " + this.R + " lastMotionTick=" + this.N);
               this.K = this.J;
            } else if (this.v.l() && !b.player.isSprinting()) {
               this.h("跳过触发：未疾跑");
               this.K = this.J;
            } else {
               Entity var2 = this.G();
               if (var2 == null) {
                  this.h("等待有效目标，不消耗攻击队列");
               } else {
                  int var3 = this.v();
                  this.K = this.J;
                  if (this.y.l()) {
                     KillAuraModule var4 = (KillAuraModule)NavenClient.b().h().a(KillAuraModule.class);
                     if (var4 != null && var4.m()) {
                        this.Z = true;
                        var4.a(false);
                     }
                  }

                  this.S = var2;
                  this.T = var3;
                  this.g(
                     "触发 AttackReduce：target="
                        + this.g(var2)
                        + " distance="
                        + String.format("%.2f", this.e(var2))
                        + " maxVelocity="
                        + String.format("%.0f", this.R)
                        + " count="
                        + var3
                        + " mode=PerTick"
                  );
                  this.R = 0.0;
               }
            }
         }
      }
   }

   private void x() {
      if (!this.ac && !this.ad) {
         if (this.J()) {
            this.y();
         } else if (this.T > 0) {
            Entity var1 = this.S;
            if (!this.d(var1)) {
               this.h("攻击队列取消：目标已失效");
               this.y();
            } else if (this.e(var1) > (double)this.u.p()) {
               this.h("攻击队列取消：目标超过当前范围");
               this.y();
            } else if (!this.f(var1)) {
               this.h("攻击队列取消：目标被方块遮挡");
               this.y();
            } else if (!"PerTick".equals("OneTime")) {
               int var4 = b.player.tickCount;
               if (var4 != this.U) {
                  if (!this.a(var1)) {
                     this.h("攻击队列取消：单次攻击失败");
                     this.y();
                  } else {
                     this.U = var4;
                     this.T--;
                     if (this.T <= 0) {
                        this.g("PerTick 攻击完成：" + this.g(var1) + " ×" + this.v());
                        this.y();
                     }
                  }
               }
            } else {
               int var2 = this.T;
               int var3 = 0;

               while (var3 < var2 && this.a(var1)) {
                  var3++;
               }

               this.g("OneTime 攻击完成：" + var3 + "/" + var2);
               this.y();
            }
         }
      }
   }

   private boolean a(Entity var1) {
      if (this.d(var1) && this.H() && b.gameMode != null) {
         this.z();
         boolean var2 = this.Z;

         boolean var3;
         try {
            this.b(var1);
            b.gameMode.attack(b.player, var1);
            b.player.swing(InteractionHand.MAIN_HAND);
            var3 = true;
         } finally {
            if (var2) {
               this.A();
            }
         }

         return var3;
      } else {
         return false;
      }
   }

   private void y() {
      this.S = null;
      this.T = 0;
      this.C();
   }

   private void z() {
      if (this.y.l()) {
         KillAuraModule var1 = (KillAuraModule)NavenClient.b().h().a(KillAuraModule.class);
         if (var1 != null && var1.m()) {
            this.Z = true;
            var1.a(false);
         }
      }
   }

   private void A() {
      if (this.Z) {
         this.Z = false;
         KillAuraModule var1 = (KillAuraModule)NavenClient.b().h().a(KillAuraModule.class);
         if (var1 != null && !var1.m()) {
            var1.a(true);
         }
      }
   }

   private boolean b(Entity var1) {
      if (!this.D.l()) {
         return true;
      } else {
         double[] var2 = this.c(var1);
         if (var2 == null) {
            return false;
         } else {
            this.B();
            this.a((float)var2[0], (float)var2[1]);
            return true;
         }
      }
   }

   private double[] c(Entity var1) {
      if (!this.H()) {
         return null;
      } else {
         double var2 = var1.getX() + (var1.getX() - var1.xOld) * 0.5 - b.player.getX();
         double var4 = var1.getY() + (double)var1.getEyeHeight() - (b.player.getY() + (double)b.player.getEyeHeight());
         double var6 = var1.getZ() + (var1.getZ() - var1.zOld) * 0.5 - b.player.getZ();
         double var8 = Math.sqrt(var2 * var2 + var6 * var6);
         double var10 = Math.toDegrees(Math.atan2(var6, var2)) - 90.0;
         double var12 = -Math.toDegrees(Math.atan2(var4, var8));
         return Double.isFinite(var10) && Double.isFinite(var12) ? new double[]{a(var10, -180.0, 180.0), a(var12, -90.0, 90.0)} : null;
      }
   }

   private void B() {
      if (this.E.l() && !this.X && this.H()) {
         this.V = b.player.getYRot();
         this.W = b.player.getXRot();
         this.Y = new J__4a(b.getConnection(), b.level, b.player);
         this.X = true;
      }
   }

   private void C() {
      if (this.X) {
         float var1 = this.V;
         float var2 = this.W;
         J__4a var3 = this.Y;
         this.X = false;
         this.Y = null;
         this.b(() -> this.a(var3, var1, var2));
      }
   }

   private void a(float var1, float var2) {
      if (b.getConnection() != null) {
         b.getConnection().send(new Rot(var1, var2, b.player.onGround(), false));
      }
   }

   private void D() {
      this.H = null;
      this.I = -1;
      this.K = this.J;
      this.M = -999;
      this.N = -999;
      this.O = 0.0;
      this.P = 0.0;
      this.Q = 0.0;
      this.R = 0.0;
      this.S = null;
      this.T = 0;
      this.U = -1;
      this.X = false;
      this.Y = null;
      this.Z = false;
      this.aa = "";
      this.ab = "";
   }

   private void a(Runnable var1) {
      try {
         b.schedule(var1);
      } catch (Exception var3) {
         this.j("无法调度到客户端主线程 " + var3);
      }
   }

   private void b(Runnable var1) {
      if (b.isSameThread()) {
         var1.run();
      } else {
         this.a(var1);
      }
   }

   private void b(dz__647a var1) {
      if (this.C.l() && var1 != null && var1.b() != null) {
         K__4b var2 = this.as;
         if (var2 != null && b.screen == null) {
            short var3 = 140;
            byte var4 = 14;
            float var5 = (float)Math.round((double)(b.getWindow().getGuiScaledWidth() - var3) / 2.0);
            float var6 = 55.0F;
            long var7 = System.currentTimeMillis();
            float var9 = (float)a((double)(var7 - var2.a) / Math.max(1.0, (double)var2.b), 0.0, 1.0);
            double var10 = (1.0 - (double)var9) * (double)var2.b / 1000.0;
            String var12 = String.format("%.2fs", var10);
            int var13 = this.ac && this.al ? -5031366 : -6935251;
            dK__644b.b(var1.b(), var5, var6, (float)var3, (float)var4, 3.0F, 1076110372);
            dK__644b.b(var1.b(), var5, var6, (float)var3, (float)var4, 3.0F, -870046684);
            if (var9 > 0.0F) {
               dK__644b.b(var1.b(), var5, var6, (float)var3 * var9, (float)var4, 3.0F, var13);
            }

            var1.b()
               .drawString(b.font, var12, (int)(var5 + (float)(var3 - b.font.width(var12)) / 2.0F), (int)(var6 + (float)(var4 - 9) / 2.0F + 1.0F), -1, true);
         }
      }
   }

   private boolean a(Player var1) {
      return var1 != null && this.H() && var1 != b.player && var1.isAlive() && !var1.isRemoved() ? !var1.isSpectator() : false;
   }

   private boolean d(Entity var1) {
      if (var1 instanceof Player var2 && this.a(var2)) {
         return true;
      }

      return false;
   }

   private double e(Entity var1) {
      return var1 != null && this.H() ? (double)b.player.distanceTo(var1) : 999999.0;
   }

   private boolean f(Entity var1) {
      return var1 != null && this.H() && b.player.hasLineOfSight(var1);
   }

   private Player E() {
      if (!this.H()) {
         return null;
      } else {
         float var1 = this.u.p();
         Player var2 = null;
         double var3 = (double)var1;

         for (Player var6 : b.level.players()) {
            if (this.a(var6)) {
               double var7 = this.e(var6);
               if (!(var7 > (double)var1) && !(var7 >= var3) && this.f(var6)) {
                  var2 = var6;
                  var3 = var7;
               }
            }
         }

         return var2;
      }
   }

   private void F() {
      if (!this.H()) {
         this.H = null;
         this.I = -1;
      } else {
         Player var1 = this.E();
         int var2 = var1 == null ? -1 : var1.getId();
         if (var2 == this.I) {
            this.H = var1;
         } else {
            this.H = var1;
            this.I = var2;
            if (var1 == null) {
               this.h("目标已清空");
            } else {
               this.h("锁定目标：" + this.g(var1) + "，距离=" + String.format("%.2f", this.e(var1)));
            }
         }
      }
   }

   private Entity G() {
      Entity var1 = this.H;
      if (this.d(var1) && !(this.e(var1) > (double)this.u.p())) {
         return this.f(var1) ? var1 : null;
      } else {
         return null;
      }
   }

   private String g(Entity var1) {
      return var1 == null ? "null" : var1.getName().getString();
   }

   private boolean H() {
      return b.player != null && b.level != null && b.gameMode != null;
   }

   private boolean I() {
      return this.m();
   }

   private boolean J() {
      if (this.w.l()) {
         ScaffoldModule var1 = (ScaffoldModule)NavenClient.b().h().a(ScaffoldModule.class);
         if (var1 != null && var1.m()) {
            return true;
         }
      }

      return this.x.l() && b.player != null && b.player.isUsingItem();
   }

   private void g(String var1) {
      if (this.I()) {
         bU__6255.a("[AttackReduce] " + var1);
      }
   }

   private void h(String var1) {
      if (this.F.l()) {
         if (!var1.equals(this.aa)) {
            this.aa = var1;
            this.g(var1);
         }
      }
   }

   private void i(String var1) {
      m.info("[AttackReduce] {}", var1);
   }

   private void j(String var1) {
      if (!var1.equals(this.ab)) {
         this.ab = var1;
         this.i(var1);
         this.g(var1);
      }
   }

   private static double a(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }

   private static int a(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   private void a(J__4a var1, float var2, float var3) {
      if (this.T == 0 && this.a(var1)) {
         this.a(var2, var3);
      }
   }

   private void c(int var1) {
      if (var1 == this.aq) {
         this.am = false;

         try {
            this.b(true);
         } catch (Exception var3) {
            this.j("choke 调度异常 " + var3);
         }
      }
   }
}

