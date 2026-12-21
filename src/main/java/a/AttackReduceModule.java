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
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "AttackReduce",
   description = "受击时 Choke 自身击退与 Ping，并在释放后按序反击",
   category = ModuleCategory.COMBAT
)
public class AttackReduceModule extends Module {
   private static final Logger logger = LogManager.getLogger("AttackReduce");
   private static final int o = 5;
   private static final int p = 1000;
   private static final String q = "PerTick";
   private static final int r = 512;
   private static final long s = 250L;
   public FloatValue settingAttackCount = ValueBuilder.create(this, "Attack Count").minimum(1.0F).maximum(12.0F).defaultValue(6.0F).increment(1.0F).build().asFloat();
   public FloatValue settingTargetRange = ValueBuilder.create(this, "Target Range").minimum(1.0F).maximum(6.0F).defaultValue(4.0F).increment(0.1F).build().asFloat();
   public BooleanValue settingRequireSprinting = ValueBuilder.create(this, "Require Sprinting").defaultValue(false).build().asBoolean();
   public BooleanValue settingNotDuringScaffold = ValueBuilder.create(this, "Not During Scaffold").defaultValue(true).build().asBoolean();
   public BooleanValue settingNotDuringEating = ValueBuilder.create(this, "Not During Eating").defaultValue(true).build().asBoolean();
   public BooleanValue settingPauseAura = ValueBuilder.create(this, "Pause Aura").defaultValue(false).build().asBoolean();
   public BooleanValue settingChokeVelocity = ValueBuilder.create(this, "Choke Velocity").defaultValue(true).build().asBoolean();
   public BooleanValue settingChokeBufferProtection = ValueBuilder.create(this, "Choke Buffer Protection").visibleWhen(this.settingChokeVelocity::getValue).defaultValue(true).build().asBoolean();
   public FloatValue settingChokeTimeout = ValueBuilder.create(this, "Choke Timeout").visibleWhen(this.settingChokeVelocity::getValue).minimum(1.0F).maximum(40.0F).defaultValue(10.0F).increment(1.0F).build().asFloat();
   public BooleanValue settingChokeIndicator = ValueBuilder.create(this, "Choke Indicator").visibleWhen(this.settingChokeVelocity::getValue).defaultValue(true).build().asBoolean();
   public BooleanValue settingRotateToTarget = ValueBuilder.create(this, "Rotate To Target").defaultValue(true).build().asBoolean();
   public BooleanValue settingRestoreRotation = ValueBuilder.create(this, "Restore Rotation").defaultValue(false).build().asBoolean();
   public BooleanValue settingDebug = ValueBuilder.create(this, "Debug").defaultValue(true).build().asBoolean();
   public BooleanValue settingMotionPacketDebug = ValueBuilder.create(this, "Motion Packet Debug").defaultValue(false).build().asBoolean();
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
   private ClientWorldContext Y;
   private boolean Z = false;
   private String aa = "";
   private String ab = "";
   private boolean ac = false;
   private boolean ad = false;
   private final Deque<Packet<?>> ae = new ArrayDeque<>();
   private boolean af = false;
   private ClientWorldContext ag;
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
   private AttackReductionState ar;
   private TimedAttackState as;

   @Override
   public void onEnable() {
      this.y();
      this.ar = null;
      this.al = false;
      this.an = false;
      this.ao = "";
      this.am = false;
      this.aq++;
   }

   @Override
   public void onDisable() {
      this.D();
      this.t();
      this.A();
   }

   @Subscribe
   public void onWorldChange(WorldChangeEvent paramWorldChangeEvent) {
      this.D();
      this.t();
   }

   @Subscribe
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
      if (paramClientTickEvent.getPhase() == EventPhase.PRE) {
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

   @Subscribe
   public void onIncomingPacket(IncomingPacketEvent paramIncomingPacketEvent) {
      if (this.a(paramIncomingPacketEvent.getPacket())) {
         paramIncomingPacketEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void onRenderHud(RenderHudEvent paramRenderHudEvent) {
      this.b(paramRenderHudEvent);
   }

   private boolean a(Packet<?> paramPacket) {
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
            if (this.ac && paramPacket instanceof ClientboundPingPacket) {
               this.ae.add(paramPacket);
               this.a("世界切换同步清理", false, true);
               return true;
            } else {
               return false;
            }
         } else if (!this.I() && !this.ac) {
            return false;
         } else if (this.b(paramPacket)) {
            return true;
         } else if (!this.I()) {
            return false;
         } else {
            this.f(paramPacket);
            this.g(paramPacket);
            this.h(paramPacket);
            return false;
         }
      }
   }

   private boolean b(Packet<?> paramPacket) {
      if (this.ad) {
         return false;
      } else if (this.c(paramPacket)) {
         if (this.ac) {
            this.f("世界/连接边界");
         } else {
            this.t();
         }

         this.D();
         return false;
      } else if (paramPacket instanceof ClientboundPlayerPositionPacket) {
         this.f("服务端位置校正");
         return false;
      } else if (this.ac) {
         boolean localBoolean = paramPacket instanceof ClientboundPingPacket;
         if (localBoolean || !this.af && this.d(paramPacket)) {
            this.ae.add(paramPacket);
            if (this.settingChokeBufferProtection.getValue() && this.ae.size() >= 512) {
               this.a("缓存上限保护", true, true);
            } else if (System.currentTimeMillis() - this.ai >= (long)this.aj * 50L) {
               this.a("设定延迟到期", true, true);
            }

            return true;
         } else {
            return false;
         }
      } else if (this.c() && this.I() && !this.J() && !this.q() && minecraft.player.isAlive() && System.currentTimeMillis() >= this.ap && this.d(paramPacket)) {
         Vec3 localVec3 = this.e(paramPacket);
         if (localVec3 != null && !(localVec3.y <= 0.0) && (localVec3.x != 0.0 || localVec3.z != 0.0)) {
            ClientPacketListener localClientPacketListener = minecraft.getConnection();
            if (localClientPacketListener == null) {
               return false;
            } else {
               if (this.K == this.J || this.L - this.M > 5) {
                  this.J++;
               }

               this.M = this.L;
               this.R = 0.0;
               this.h(paramPacket);
               this.y();
               ClientWorldContext localClientWorldContext = new ClientWorldContext(localClientPacketListener, minecraft.level, minecraft.player);
               this.ae.clear();
               this.ae.add(paramPacket);
               this.af = false;
               this.ac = true;
               this.ah = this.L;
               this.ai = System.currentTimeMillis();
               this.aj = a(Math.round(this.settingChokeTimeout.getValue()), 1, 40);
               this.as = new TimedAttackState(this.ai, this.aj * 50);
               this.ak = this.J;
               this.ag = localClientWorldContext;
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

   private boolean c(Packet<?> paramPacket) {
      return paramPacket instanceof ClientboundRespawnPacket
         || paramPacket instanceof ClientboundLoginPacket
         || paramPacket instanceof ClientboundDisconnectPacket
         || paramPacket instanceof ClientboundTransferPacket
         || paramPacket instanceof ClientboundStartConfigurationPacket;
   }

   private boolean d(Packet<?> paramPacket) {
      if (this.H() && paramPacket instanceof ClientboundSetEntityMotionPacket localClientboundSetEntityMotionPacket && localClientboundSetEntityMotionPacket.getId() == minecraft.player.getId()) {
         return true;
      }

      return false;
   }

   private Vec3 e(Packet<?> paramPacket) {
      if (!this.d(paramPacket)) {
         return null;
      } else {
         ClientboundSetEntityMotionPacket localClientboundSetEntityMotionPacket = (ClientboundSetEntityMotionPacket)paramPacket;
         Vec3 localVec3 = localClientboundSetEntityMotionPacket.getMovement();
         return new Vec3(localVec3.x * 8000.0, localVec3.y * 8000.0, localVec3.z * 8000.0);
      }
   }

   private boolean c() {
      return this.settingChokeVelocity.getValue();
   }

   private boolean q() {
      BlinkModule localBlinkModule = (BlinkModule)NavenClient.getInstance().getModuleManager().getModule(BlinkModule.class);
      return localBlinkModule != null && localBlinkModule.isEnabled();
   }

   private boolean a(ClientWorldContext paramClientWorldContext) {
      return paramClientWorldContext != null && this.H() && this.a(paramClientWorldContext.clientLevel, minecraft.level) && this.a(paramClientWorldContext.localPlayer, minecraft.player) && this.a(paramClientWorldContext.a, minecraft.getConnection());
   }

   private boolean r() {
      return this.ag != null && this.a(this.ag.a, minecraft.getConnection());
   }

   private boolean a(Object paramObject, Object paramObject2) {
      return paramObject == paramObject2 || paramObject != null && paramObject.equals(paramObject2);
   }

   private void a(String paramString, boolean paramBoolean, boolean paramBoolean2) {
      if (this.ac) {
         if (!this.al || !this.an || paramBoolean && this.an && "缓存上限保护".equals(paramString)) {
            this.ao = paramString;
         }

         this.al = true;
         if (!paramBoolean) {
            this.an = false;
         }

         if (paramBoolean2) {
            this.s();
         }
      }
   }

   private void s() {
      if (!this.am) {
         this.am = true;
         int localInt = ++this.aq;
         this.a(this::c);
      }
   }

   private void b(boolean paramBoolean) {
      if (!this.ad) {
         if (this.ac && !this.a(this.ag)) {
            if (!this.r()) {
               this.t();
               this.D();
               return;
            }

            this.f("玩家/世界上下文变化");
         }

         boolean localBoolean = this.H() && this.I() && this.c() && !this.J() && !this.q() && minecraft.player.isAlive();
         if (!localBoolean) {
            this.d("模块关闭/暂停/玩家无效");
         }

         if (this.ar != null && this.ar.c && !this.a(this.ar.d)) {
            this.d("释放后的上下文失效");
         }

         if (this.ac) {
            if (localBoolean && minecraft.isSameThread()) {
               if (paramBoolean) {
                  this.F();
               }

               if (!this.al && this.G() != null) {
                  this.a("发现有效目标", true, false);
               }

               if (this.settingChokeBufferProtection.getValue() && this.ae.size() >= 512) {
                  this.a("缓存上限保护", true, false);
               }
            }

            if (System.currentTimeMillis() - this.ai >= (long)this.aj * 50L) {
               this.a("设定延迟到期", true, false);
            }

            if (this.al) {
               if (paramBoolean && minecraft.isSameThread()) {
                  this.c(localBoolean);
               } else {
                  this.a(this.ao, this.an, true);
               }
            }
         }
      }
   }

   private void a(Packet<?> paramPacket, ClientGamePacketListener paramClientGamePacketListener) {
      ((Packet<ClientGamePacketListener>)(Packet<?>)paramPacket).handle(paramClientGamePacketListener);
   }

   private void c(boolean paramBoolean) {
      if (this.ac && !this.ad) {
         int localInt = this.ae.size();
         int localInt2 = 0;
         int localInt3 = this.ak;
         ClientWorldContext localClientWorldContext = this.ag;
         String localString = this.ao;
         long localLong = System.currentTimeMillis() - this.ai;
         long localLong2 = (long)this.aj * 50L;
         boolean localBoolean = this.an && paramBoolean;
         this.ad = true;
         this.af = true;

         try {
            for (Packet localPacket : this.ae) {
               if (!this.a(localClientWorldContext.a, minecraft.getConnection())) {
                  localBoolean = false;
                  break;
               }

               if (this.af && !(localPacket instanceof ClientboundPingPacket)) {
                  localInt2++;
               } else {
                  try {
                     this.a(localPacket, localClientWorldContext.a);
                  } catch (Exception caughtException) {
                     localBoolean = false;
                     this.j("choke 回放学包异常 " + caughtException);
                  }
               }
            }

            localBoolean = localBoolean && this.an && this.a(localClientWorldContext) && minecraft.player.isAlive();
         } finally {
            this.ad = false;
            this.t();
         }

         localBoolean = localBoolean && localInt3 == this.J;
         if (localBoolean) {
            this.ar = new AttackReductionState(localInt3, this.L, true, localClientWorldContext);
         } else {
            this.K = this.J;
            this.y();
         }

         this.h("choke 已释放 " + (localInt - localInt2) + " 个包" + (localInt2 > 0 ? "，丢弃击退 " + localInt2 : "") + "，原因 " + localString + "，耗时 " + localLong + "ms（计划 " + localLong2 + "ms），攻击=" + localBoolean);
         if (localBoolean) {
            this.F();
            this.w();
            this.x();
         }
      }
   }

   private void d(String paramString) {
      boolean localBoolean = this.ac || this.ar != null;
      this.ar = null;
      this.ap = System.currentTimeMillis() + 250L;
      if (localBoolean) {
         this.K = this.J;
         this.y();
      }

      this.a(paramString, false, true);
   }

   private void f(String paramString) {
      if (this.ac) {
         this.af = true;
      }

      this.d(paramString);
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

   private boolean f(Packet<?> paramPacket) {
      if (!(paramPacket instanceof ClientboundDamageEventPacket localClientboundDamageEventPacket)) {
         return false;
      } else if (!this.H() || localClientboundDamageEventPacket.entityId() != minecraft.player.getId()) {
         return true;
      } else if (!this.ac && (this.ar == null || this.ar.a != this.J || this.K == this.J)) {
         this.u();
         return true;
      } else {
         return true;
      }
   }

   private boolean g(Packet<?> paramPacket) {
      if (!(paramPacket instanceof ClientboundHurtAnimationPacket localClientboundHurtAnimationPacket)) {
         return false;
      } else if (!this.H() || localClientboundHurtAnimationPacket.id() != minecraft.player.getId()) {
         return true;
      } else if (!this.ac && (this.ar == null || !this.ar.c || this.ar.a != this.J)) {
         this.u();
         return true;
      } else {
         return true;
      }
   }

   private void h(Packet<?> paramPacket) {
      if (paramPacket instanceof ClientboundSetEntityMotionPacket localClientboundSetEntityMotionPacket && this.H()) {
         Vec3 localVec3 = localClientboundSetEntityMotionPacket.getMovement();
         this.O = localVec3.x * 8000.0;
         this.P = localVec3.y * 8000.0;
         this.Q = localVec3.z * 8000.0;
         double localDouble = Math.max(Math.abs(this.O), Math.max(Math.abs(this.P), Math.abs(this.Q)));
         this.R = Math.max(this.R, localDouble);
         this.N = this.L;
         if (this.settingMotionPacketDebug.getValue()) {
            this.h("S27 entity=" + localClientboundSetEntityMotionPacket.getId() + " tick=" + this.L + " x=" + this.O + " y=" + this.P + " z=" + this.Q + " max=" + this.R);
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
      return Math.max(1, (int)Math.floor((double)this.settingAttackCount.getValue()));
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
            int localInt = this.ar != null && this.ar.a == this.J ? this.ar.b : this.M;
            if (this.L - localInt > 5) {
               this.K = this.J;
               this.R = 0.0;
            } else if (this.R < 1000.0) {
               this.h("跳过触发：协议击退过小 " + this.R + " lastMotionTick=" + this.N);
               this.K = this.J;
            } else if (this.settingRequireSprinting.getValue() && !minecraft.player.isSprinting()) {
               this.h("跳过触发：未疾跑");
               this.K = this.J;
            } else {
               Entity localEntity = this.G();
               if (localEntity == null) {
                  this.h("等待有效目标，不消耗攻击队列");
               } else {
                  int localInt2 = this.v();
                  this.K = this.J;
                  if (this.settingPauseAura.getValue()) {
                     KillAuraModule localKillAuraModule = (KillAuraModule)NavenClient.getInstance().getModuleManager().getModule(KillAuraModule.class);
                     if (localKillAuraModule != null && localKillAuraModule.isEnabled()) {
                        this.Z = true;
                        localKillAuraModule.setEnabled(false);
                     }
                  }

                  this.S = localEntity;
                  this.T = localInt2;
                  this.g(
                     "触发 AttackReduce：target="
                        + this.g(localEntity)
                        + " distance="
                        + String.format("%.2f", this.e(localEntity))
                        + " maxVelocity="
                        + String.format("%.0f", this.R)
                        + " count="
                        + localInt2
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
            Entity localEntity = this.S;
            if (!this.d(localEntity)) {
               this.h("攻击队列取消：目标已失效");
               this.y();
            } else if (this.e(localEntity) > (double)this.settingTargetRange.getValue()) {
               this.h("攻击队列取消：目标超过当前范围");
               this.y();
            } else if (!this.f(localEntity)) {
               this.h("攻击队列取消：目标被方块遮挡");
               this.y();
            } else if (!"PerTick".equals("OneTime")) {
               int localInt = minecraft.player.tickCount;
               if (localInt != this.U) {
                  if (!this.a(localEntity)) {
                     this.h("攻击队列取消：单次攻击失败");
                     this.y();
                  } else {
                     this.U = localInt;
                     this.T--;
                     if (this.T <= 0) {
                        this.g("PerTick 攻击完成：" + this.g(localEntity) + " ×" + this.v());
                        this.y();
                     }
                  }
               }
            } else {
               int localInt2 = this.T;
               int localInt3 = 0;

               while (localInt3 < localInt2 && this.a(localEntity)) {
                  localInt3++;
               }

               this.g("OneTime 攻击完成：" + localInt3 + "/" + localInt2);
               this.y();
            }
         }
      }
   }

   private boolean a(Entity paramEntity) {
      if (this.d(paramEntity) && this.H() && minecraft.gameMode != null) {
         this.z();
         boolean localBoolean = this.Z;

         boolean localBoolean2;
         try {
            this.b(paramEntity);
            minecraft.gameMode.attack(minecraft.player, paramEntity);
            minecraft.player.swing(InteractionHand.MAIN_HAND);
            localBoolean2 = true;
         } finally {
            if (localBoolean) {
               this.A();
            }
         }

         return localBoolean2;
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
      if (this.settingPauseAura.getValue()) {
         KillAuraModule localKillAuraModule = (KillAuraModule)NavenClient.getInstance().getModuleManager().getModule(KillAuraModule.class);
         if (localKillAuraModule != null && localKillAuraModule.isEnabled()) {
            this.Z = true;
            localKillAuraModule.setEnabled(false);
         }
      }
   }

   private void A() {
      if (this.Z) {
         this.Z = false;
         KillAuraModule localKillAuraModule = (KillAuraModule)NavenClient.getInstance().getModuleManager().getModule(KillAuraModule.class);
         if (localKillAuraModule != null && !localKillAuraModule.isEnabled()) {
            localKillAuraModule.setEnabled(true);
         }
      }
   }

   private boolean b(Entity paramEntity) {
      if (!this.settingRotateToTarget.getValue()) {
         return true;
      } else {
         double[] localDoubleArray = this.c(paramEntity);
         if (localDoubleArray == null) {
            return false;
         } else {
            this.B();
            this.a((float)localDoubleArray[0], (float)localDoubleArray[1]);
            return true;
         }
      }
   }

   private double[] c(Entity paramEntity) {
      if (!this.H()) {
         return null;
      } else {
         double localDouble = paramEntity.getX() + (paramEntity.getX() - paramEntity.xOld) * 0.5 - minecraft.player.getX();
         double localDouble2 = paramEntity.getY() + (double)paramEntity.getEyeHeight() - (minecraft.player.getY() + (double)minecraft.player.getEyeHeight());
         double localDouble3 = paramEntity.getZ() + (paramEntity.getZ() - paramEntity.zOld) * 0.5 - minecraft.player.getZ();
         double localDouble4 = Math.sqrt(localDouble * localDouble + localDouble3 * localDouble3);
         double localDouble5 = Math.toDegrees(Math.atan2(localDouble3, localDouble)) - 90.0;
         double localDouble6 = -Math.toDegrees(Math.atan2(localDouble2, localDouble4));
         return Double.isFinite(localDouble5) && Double.isFinite(localDouble6) ? new double[]{a(localDouble5, -180.0, 180.0), a(localDouble6, -90.0, 90.0)} : null;
      }
   }

   private void B() {
      if (this.settingRestoreRotation.getValue() && !this.X && this.H()) {
         this.V = minecraft.player.getYRot();
         this.W = minecraft.player.getXRot();
         this.Y = new ClientWorldContext(minecraft.getConnection(), minecraft.level, minecraft.player);
         this.X = true;
      }
   }

   private void C() {
      if (this.X) {
         float localFloat = this.V;
         float localFloat2 = this.W;
         ClientWorldContext localClientWorldContext = this.Y;
         this.X = false;
         this.Y = null;
         this.b(() -> this.a(localClientWorldContext, localFloat, localFloat2));
      }
   }

   private void a(float paramFloat, float paramFloat2) {
      if (minecraft.getConnection() != null) {
         minecraft.getConnection().send(new Rot(paramFloat, paramFloat2, minecraft.player.onGround(), false));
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

   private void a(Runnable paramRunnable) {
      try {
         minecraft.schedule(paramRunnable);
      } catch (Exception caughtException) {
         this.j("无法调度到客户端主线程 " + caughtException);
      }
   }

   private void b(Runnable paramRunnable) {
      if (minecraft.isSameThread()) {
         paramRunnable.run();
      } else {
         this.a(paramRunnable);
      }
   }

   private void b(RenderHudEvent paramRenderHudEvent) {
      if (this.settingChokeIndicator.getValue() && paramRenderHudEvent != null && paramRenderHudEvent.getGuiGraphics() != null) {
         TimedAttackState localTimedAttackState = this.as;
         if (localTimedAttackState != null && minecraft.screen == null) {
            short localShort = 140;
            byte localByte = 14;
            float localFloat = (float)Math.round((double)(minecraft.getWindow().getGuiScaledWidth() - localShort) / 2.0);
            float localFloat2 = 55.0F;
            long localLong = System.currentTimeMillis();
            float localFloat3 = (float)a((double)(localLong - localTimedAttackState.a) / Math.max(1.0, (double)localTimedAttackState.b), 0.0, 1.0);
            double localDouble = (1.0 - (double)localFloat3) * (double)localTimedAttackState.b / 1000.0;
            String localString = String.format("%.2fs", localDouble);
            int localInt = this.ac && this.al ? -5031366 : -6935251;
            RenderUtils.b(paramRenderHudEvent.getGuiGraphics(), localFloat, localFloat2, (float)localShort, (float)localByte, 3.0F, 1076110372);
            RenderUtils.b(paramRenderHudEvent.getGuiGraphics(), localFloat, localFloat2, (float)localShort, (float)localByte, 3.0F, -870046684);
            if (localFloat3 > 0.0F) {
               RenderUtils.b(paramRenderHudEvent.getGuiGraphics(), localFloat, localFloat2, (float)localShort * localFloat3, (float)localByte, 3.0F, localInt);
            }

            paramRenderHudEvent.getGuiGraphics()
               .drawString(minecraft.font, localString, (int)(localFloat + (float)(localShort - minecraft.font.width(localString)) / 2.0F), (int)(localFloat2 + (float)(localByte - 9) / 2.0F + 1.0F), -1, true);
         }
      }
   }

   private boolean a(Player paramPlayer) {
      return paramPlayer != null && this.H() && paramPlayer != minecraft.player && paramPlayer.isAlive() && !paramPlayer.isRemoved() ? !paramPlayer.isSpectator() : false;
   }

   private boolean d(Entity paramEntity) {
      if (paramEntity instanceof Player localPlayer && this.a(localPlayer)) {
         return true;
      }

      return false;
   }

   private double e(Entity paramEntity) {
      return paramEntity != null && this.H() ? (double)minecraft.player.distanceTo(paramEntity) : 999999.0;
   }

   private boolean f(Entity paramEntity) {
      return paramEntity != null && this.H() && minecraft.player.hasLineOfSight(paramEntity);
   }

   private Player E() {
      if (!this.H()) {
         return null;
      } else {
         float localFloat = this.settingTargetRange.getValue();
         Player localPlayer = null;
         double localDouble = (double)localFloat;

         for (Player localPlayer2 : minecraft.level.players()) {
            if (this.a(localPlayer2)) {
               double localDouble2 = this.e(localPlayer2);
               if (!(localDouble2 > (double)localFloat) && !(localDouble2 >= localDouble) && this.f(localPlayer2)) {
                  localPlayer = localPlayer2;
                  localDouble = localDouble2;
               }
            }
         }

         return localPlayer;
      }
   }

   private void F() {
      if (!this.H()) {
         this.H = null;
         this.I = -1;
      } else {
         Player localPlayer = this.E();
         int localInt = localPlayer == null ? -1 : localPlayer.getId();
         if (localInt == this.I) {
            this.H = localPlayer;
         } else {
            this.H = localPlayer;
            this.I = localInt;
            if (localPlayer == null) {
               this.h("目标已清空");
            } else {
               this.h("锁定目标：" + this.g(localPlayer) + "，距离=" + String.format("%.2f", this.e(localPlayer)));
            }
         }
      }
   }

   private Entity G() {
      Entity localEntity = this.H;
      if (this.d(localEntity) && !(this.e(localEntity) > (double)this.settingTargetRange.getValue())) {
         return this.f(localEntity) ? localEntity : null;
      } else {
         return null;
      }
   }

   private String g(Entity paramEntity) {
      return paramEntity == null ? "null" : paramEntity.getName().getString();
   }

   private boolean H() {
      return minecraft.player != null && minecraft.level != null && minecraft.gameMode != null;
   }

   private boolean I() {
      return this.isEnabled();
   }

   private boolean J() {
      if (this.settingNotDuringScaffold.getValue()) {
         ScaffoldModule localScaffoldModule = (ScaffoldModule)NavenClient.getInstance().getModuleManager().getModule(ScaffoldModule.class);
         if (localScaffoldModule != null && localScaffoldModule.isEnabled()) {
            return true;
         }
      }

      return this.settingNotDuringEating.getValue() && minecraft.player != null && minecraft.player.isUsingItem();
   }

   private void g(String paramString) {
      if (this.I()) {
         ChatMessages.a("[AttackReduce] " + paramString);
      }
   }

   private void h(String paramString) {
      if (this.settingDebug.getValue()) {
         if (!paramString.equals(this.aa)) {
            this.aa = paramString;
            this.g(paramString);
         }
      }
   }

   private void i(String paramString) {
      logger.info("[AttackReduce] {}", paramString);
   }

   private void j(String paramString) {
      if (!paramString.equals(this.ab)) {
         this.ab = paramString;
         this.i(paramString);
         this.g(paramString);
      }
   }

   private static double a(double paramDouble, double paramDouble2, double paramDouble3) {
      return Math.max(paramDouble2, Math.min(paramDouble3, paramDouble));
   }

   private static int a(int paramInt, int paramInt2, int paramInt3) {
      return Math.max(paramInt2, Math.min(paramInt3, paramInt));
   }

   private void a(ClientWorldContext paramClientWorldContext, float paramFloat, float paramFloat2) {
      if (this.T == 0 && this.a(paramClientWorldContext)) {
         this.a(paramFloat, paramFloat2);
      }
   }

   private void c(int paramInt) {
      if (paramInt == this.aq) {
         this.am = false;

         try {
            this.b(true);
         } catch (Exception caughtException) {
            this.j("choke 调度异常 " + caughtException);
         }
      }
   }
}

