package a;

import java.awt.Color;
import java.util.Collections;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.Snowball;
import net.minecraft.world.entity.projectile.ThrownEgg;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "Blink",
   category = ModuleCategory.MOVEMENT,
   description = "Suspends all movement packets for teleporting!"
)
public class BlinkModule extends Module {
   private final ArrowTrajectoryProfile m = new ArrowTrajectoryProfile();
   private final BaseProjectileProfile o = new BaseProjectileProfile(Collections.singleton(ThrownEgg.class), new Color(255, 238, 154));
   private final BaseProjectileProfile p = new BaseProjectileProfile(Collections.singleton(Snowball.class), new Color(255, 255, 255));
   private static final int q = new Color(150, 45, 45, 255).getRGB();
   public static final Set<Class<?>> r = new ConnectionPacketTypes();
   private final Queue<Packet<?>> s = new ConcurrentLinkedQueue<>();
   private final AnimatedFloat animation = new AnimatedFloat(0.0F, 0.2F);
   public FloatValue settingReleaseTicksOnDamage = ValueBuilder.create(this, "Release Ticks on Damage").minimum(0.0F).maximum(50.0F).defaultValue(20.0F).increment(1.0F).build().asFloat();
   public FloatValue settingReleaseSpeedTick = ValueBuilder.create(this, "Release Speed (Tick)").minimum(3.0F).maximum(20.0F).defaultValue(10.0F).increment(1.0F).build().asFloat();
   public FloatValue settingMaxTicks = ValueBuilder.create(this, "Max Ticks").minimum(10.0F).maximum(500.0F).defaultValue(200.0F).increment(1.0F).build().asFloat();
   public FloatValue settingPlayerDistance = ValueBuilder.create(this, "Player Distance").minimum(3.0F).maximum(10.0F).defaultValue(4.0F).increment(0.1F).build().asFloat();
   public FloatValue settingTNTDistance = ValueBuilder.create(this, "TNT Distance").minimum(3.0F).maximum(10.0F).defaultValue(5.0F).increment(0.1F).build().asFloat();
   public FloatValue settingFakePlayerHitBoxes = ValueBuilder.create(this, "Fake Player HitBoxes").minimum(0.0F).maximum(3.0F).defaultValue(0.2F).increment(0.01F).build().asFloat();
   private boolean A = false;
   private RemotePlayer B;
   private int C = 0;
   private int D = 0;

   private long c() {
      return this.s.stream().filter(BlinkModule::a).count();
   }

   private void a(ServerboundMovePlayerPacket paramServerboundMovePlayerPacket) {
      this.B
         .moveOrInterpolateTo(
            new Vec3(paramServerboundMovePlayerPacket.getX(this.B.getX()), paramServerboundMovePlayerPacket.getY(this.B.getY()), paramServerboundMovePlayerPacket.getZ(this.B.getZ())),
            paramServerboundMovePlayerPacket.getYRot(this.B.getYRot()),
            paramServerboundMovePlayerPacket.getXRot(this.B.getXRot())
         );
      if (paramServerboundMovePlayerPacket.hasRotation()) {
         this.B.setYRot(paramServerboundMovePlayerPacket.getYRot(this.B.getYRot()));
         this.B.setYHeadRot(paramServerboundMovePlayerPacket.getYRot(this.B.getYRot()));
         this.B.setXRot(paramServerboundMovePlayerPacket.getXRot(this.B.getXRot()));
      }
   }

   private void q() {
      while (!this.s.isEmpty()) {
         Packet localPacket = this.s.poll();
         PacketMonitor.a(localPacket);
         if (localPacket instanceof ServerboundMovePlayerPacket) {
            this.D++;
            this.a((ServerboundMovePlayerPacket)localPacket);
            break;
         }
      }
   }

   @Override
   public void onEnable() {
      this.s.clear();
      this.C = 0;
      this.A = false;
      this.B = new FakeRemotePlayer(minecraft.player);
      this.B.setSprinting(minecraft.player.isSprinting());
      minecraft.level.addEntity(this.B);
   }

   @Override
   public void onDisable() {
      if (this.B != null) {
         minecraft.level.removeEntity(this.B.getId(), RemovalReason.DISCARDED);
         this.B = null;
      }
   }

   @Subscribe
   public void onRenderHud(RenderHudEvent paramRenderHudEvent) {
      int localInt = minecraft.getWindow().getGuiScaledWidth() / 2 - 50;
      int localInt2 = minecraft.getWindow().getGuiScaledHeight() / 2 + 15;
      this.animation.a(true);
      RenderUtils.b(paramRenderHudEvent.getGuiGraphics(), (float)localInt, (float)localInt2, 100.0F, 5.0F, 2.0F, Integer.MIN_VALUE);
      RenderUtils.b(paramRenderHudEvent.getGuiGraphics(), (float)localInt, (float)localInt2, this.animation.c, 5.0F, 2.0F, q);
   }

   private boolean a(double paramDouble) {
      long localLong = minecraft.level.players().stream().filter(candidate -> this.a(paramDouble, candidate)).count();
      return localLong > 0L;
   }

   private boolean b(double paramDouble) {
      Stream<Entity> localStream = StreamSupport.stream(minecraft.level.entitiesForRendering().spliterator(), true);
      long localLong = localStream.filter(candidate -> this.a(paramDouble, candidate)).count();
      return localLong > 0L;
   }

   private boolean c(double paramDouble) {
      for (Entity localEntity : minecraft.level.entitiesForRendering()) {
         Object localObject;
         if (localEntity instanceof Arrow) {
            localObject = this.m;
         } else if (localEntity instanceof ThrownEgg) {
            localObject = this.o;
         } else {
            if (!(localEntity instanceof Snowball)) {
               continue;
            }

            localObject = this.p;
         }

         if (localObject != null && this.a(localEntity, (ProjectileProfile)localObject, paramDouble)) {
            return true;
         }
      }

      return false;
   }

   private boolean a(Entity paramEntity, ProjectileProfile paramProjectileProfile, double paramDouble) {
      LocalPlayer localLocalPlayer = minecraft.player;
      ClientLevel localClientLevel = minecraft.level;
      double localDouble = paramEntity.getX();
      double localDouble2 = paramEntity.getY();
      double localDouble3 = paramEntity.getZ();
      double localDouble4 = paramEntity.getDeltaMovement().x;
      double localDouble5 = paramEntity.getDeltaMovement().y;
      double localDouble6 = paramEntity.getDeltaMovement().z;

      while (true) {
         float localFloat = paramProjectileProfile.a();
         float localFloat2 = paramProjectileProfile.b();
         AABB localAABB = new AABB(localDouble - (double)localFloat, localDouble2, localDouble3 - (double)localFloat, localDouble + (double)localFloat, localDouble2 + (double)localFloat2, localDouble3 + (double)localFloat);
         Vec3 localVec3 = new Vec3(localDouble, localDouble2, localDouble3);
         Vec3 localVec32 = new Vec3(localDouble + localDouble4, localDouble2 + localDouble5, localDouble3 + localDouble6);
         HitResult localHitResult = ProjectileRaycastUtils.a(localVec3, localVec32, false, paramEntity instanceof Arrow, false, paramEntity);
         List localList = localClientLevel.getEntities(localLocalPlayer, localAABB.contract(localDouble4, localDouble5, localDouble6).expandTowards(1.0, 1.0, 1.0).inflate(paramDouble, paramDouble, paramDouble));
         if (localList.contains(this.B)) {
            return true;
         }

         localDouble += localDouble4;
         localDouble2 += localDouble5;
         localDouble3 += localDouble6;
         if (!localHitResult.getType().equals(Type.MISS) || localDouble2 < -128.0) {
            return false;
         }

         localDouble4 *= paramEntity.isInWater() ? 0.8 : 0.99;
         double localDouble7 = localDouble5 * (paramEntity.isInWater() ? 0.8 : 0.99);
         localDouble6 *= paramEntity.isInWater() ? 0.8 : 0.99;
         localDouble5 = localDouble7 - (double)paramProjectileProfile.c();
      }
   }

   private boolean r() {
      return this.b((double)this.settingTNTDistance.getValue()) || this.a((double)this.settingPlayerDistance.getValue()) || this.c((double)this.settingFakePlayerHitBoxes.getValue());
   }

   @Override
   public void setEnabled(boolean paramBoolean) {
      if (minecraft.player != null) {
         if (paramBoolean) {
            super.setEnabled(true);
         } else if (!this.A) {
            this.A = true;
         } else if (this.s.isEmpty()) {
            super.setEnabled(false);
         }
      }
   }

   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (paramMovementPacketEvent.getPhase() == EventPhase.PRE && minecraft.player != null) {
         this.setSuffix(this.c() + " Ticks Behind");
         this.animation.a = Mth.clamp((float)this.c() / this.settingMaxTicks.getValue() * 100.0F, 0.0F, 100.0F);
         this.D = 0;
         if (minecraft.player.hurtTime == 10) {
            this.C = this.C + (int)this.settingReleaseTicksOnDamage.getValue();
         }

         while ((float)this.D < this.settingReleaseSpeedTick.getValue() && this.C > 0 && !this.s.isEmpty()) {
            this.q();
            this.C--;
         }

         while ((float)this.D < this.settingReleaseSpeedTick.getValue() && this.r() && !this.s.isEmpty()) {
            this.q();
         }

         while ((float)this.D < this.settingReleaseSpeedTick.getValue() && (float)this.c() >= this.settingMaxTicks.getValue() && !this.s.isEmpty()) {
            this.q();
         }

         if (this.A) {
            while ((float)this.D < this.settingReleaseSpeedTick.getValue() && !this.s.isEmpty()) {
               this.q();
            }

            if (this.s.isEmpty()) {
               this.setEnabled(false);
            }
         }
      }
   }

   @Subscribe(4)
   public void onMonitoredPacket(MonitoredPacketEvent paramMonitoredPacketEvent) {
      if (paramMonitoredPacketEvent.getPhase() == EventPhase.SEND && minecraft.player != null && !paramMonitoredPacketEvent.isCancelled()) {
         if (r.contains(paramMonitoredPacketEvent.getPacket().getClass())) {
            return;
         }

         paramMonitoredPacketEvent.setCancelled(true);
         this.s.offer(paramMonitoredPacketEvent.getPacket());
      }
   }

   private boolean a(double paramDouble, Entity paramEntity) {
      return paramEntity instanceof PrimedTnt && (double)this.B.distanceTo(paramEntity) <= paramDouble;
   }

   private boolean a(double paramDouble, AbstractClientPlayer paramAbstractClientPlayer) {
      if (paramAbstractClientPlayer == minecraft.player) {
         return false;
      } else if (paramAbstractClientPlayer instanceof FakeRemotePlayer) {
         return false;
      } else if (TeamsModule.a(paramAbstractClientPlayer)) {
         return false;
      } else if (FriendList.a((Entity)paramAbstractClientPlayer)) {
         return false;
      } else if (AntiBotsModule.b(paramAbstractClientPlayer)) {
         return false;
      } else {
         Vec3 localVec3 = paramAbstractClientPlayer.getEyePosition();
         Vec3 localVec32 = RotationUtils.a(localVec3, this.B.getBoundingBox());
         return localVec3.distanceTo(localVec32) < paramDouble;
      }
   }

   private static boolean a(Packet paramPacket) {
      return paramPacket instanceof ServerboundMovePlayerPacket;
   }
}

