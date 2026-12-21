package a;

import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ambient.AmbientCreature;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.npc.Npc;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.scores.PlayerTeam;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "Velocity",
   description = "OpenRise GrimVelocity / GrimReduceVelocity port",
   category = ModuleCategory.COMBAT
)
public class VelocityModule extends Module {
   public ModeValue settingMode = ValueBuilder.create(this, "Mode").modes("Grim", "Grim Reduce").defaultValue(0).build().asMode();
   public BooleanValue o = this.a("On Swing", false, this::B);
   public BooleanValue p = this.a("Target Players", true, this::A);
   public BooleanValue q = this.a("Target Invisibles", false, this::z);
   public BooleanValue r = this.a("Target Animals", false, this::y);
   public BooleanValue s = this.a("Target Mobs", false, this::x);
   public BooleanValue t = this.a("Target Teammates", true, this::w);
   public BooleanValue u = this.a("Debug", false, null);
   static final Minecraft client = Minecraft.getInstance();
   private static volatile boolean w;
   private static volatile boolean x;
   private static volatile int y;
   private static volatile int z;
   private static volatile int A;
   static volatile long B = -1L;
   private static volatile Entity C;
   static volatile boolean D;
   static volatile boolean E;
   static volatile boolean F;
   static volatile boolean G;
   static volatile boolean H;
   private static volatile String I = "";
   private static final VelocityPacketListener J = new VelocityPacketListener();

   @Override
   public void onEnable() {
      s();
   }

   @Override
   public void onDisable() {
      s();
   }

   @Subscribe
   public void onIncomingPacket(IncomingPacketEvent paramIncomingPacketEvent) {
      if (client.player != null && client.level != null) {
         if (this.settingMode.isMode("Grim")) {
            try {
               Packet localPacket = paramIncomingPacketEvent.getPacket();
               if (localPacket instanceof ClientboundDamageEventPacket localClientboundDamageEventPacket) {
                  if (localClientboundDamageEventPacket.entityId() == client.player.getId()) {
                     this.d("DamageEvent");
                  }

                  return;
               }

               if (localPacket instanceof ClientboundEntityEventPacket localClientboundEntityEventPacket) {
                  if (localClientboundEntityEventPacket.getEventId() == 2 && b(localClientboundEntityEventPacket.getEntity(client.level))) {
                     this.d("EntityEvent 2");
                  }

                  return;
               }

               if (!(localPacket instanceof ClientboundSetEntityMotionPacket localClientboundSetEntityMotionPacket)) {
                  return;
               }

               if (localClientboundSetEntityMotionPacket.getId() != client.player.getId()) {
                  return;
               }

               if (!w) {
                  return;
               }

               w = false;
               x = true;
               y++;
               if (this.u.getValue()) {
                  String localString = "unknown";

                  try {
                     localString = String.valueOf(client.player.getDeltaMovement());
                  } catch (Throwable caughtThrowable) {
                  }

                  this.f("cancelled local S12 (#" + y + ", delta=" + localString + ")");
               }

               paramIncomingPacketEvent.setCancelled(true);
            } catch (Throwable caughtThrowable2) {
               this.a(caughtThrowable2);
            }
         }
      }
   }

   @Subscribe
   public void onMoveInput(MoveInputEvent paramMoveInputEvent) {
      if (client.player == null || client.level == null) {
         s();
      } else if (this.settingMode.isMode("Grim Reduce")) {
         s();

         try {
            v();
            this.c();
         } catch (Throwable caughtThrowable) {
            this.b(caughtThrowable);
         }
      } else if (!this.settingMode.isMode("Grim")) {
         s();
      } else if (x) {
         try {
            this.r();
            x = false;
         } catch (Throwable caughtThrowable2) {
            this.c(caughtThrowable2);
         }
      }
   }

   private void c() {
      if ((!this.o.getValue() || client.player.swinging) && client.player.tickCount > 20) {
         if (B >= 0L) {
            long localLong = (long)client.player.tickCount - B;
            if (localLong >= 0L && localLong <= 14L && !D && !E && !F && !G && !H) {
               Entity localEntity = this.q();
               if (localEntity != null && client.gameMode != null) {
                  ClientPacketListener localClientPacketListener = client.getConnection();
                  if (localClientPacketListener != null) {
                     if (this.a(localEntity)) {
                        localClientPacketListener.send(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
                        client.gameMode.attack(client.player, localEntity);
                        A++;
                        if (this.u.getValue()) {
                           ChatMessages.a(false, "[Velocity/Grim Reduce] attack #" + A + ", age=" + localLong + ", target=" + localEntity.getName().getString());
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private Entity q() {
      boolean localBoolean = this.p.getValue();
      boolean localBoolean2 = this.q.getValue();
      boolean localBoolean3 = this.r.getValue();
      boolean localBoolean4 = this.s.getValue();
      boolean localBoolean5 = this.t.getValue();
      Entity localEntity = client.getCameraEntity();

      for (Entity localEntity2 : client.level.entitiesForRendering()) {
         if (localEntity2 instanceof LivingEntity
            && localEntity2 != localEntity
            && !(localEntity2 instanceof ArmorStand)
            && !FriendList.a(localEntity2.getName().getString())
            && (!(localEntity2 instanceof Player) || localBoolean)
            && (!(localEntity2 instanceof Enemy) && !(localEntity2 instanceof Npc) || localBoolean4)
            && (!(localEntity2 instanceof Animal) && !(localEntity2 instanceof AmbientCreature) && !(localEntity2 instanceof WaterAnimal) || localBoolean3)
            && (localBoolean2 || !localEntity2.isInvisible())) {
            if (!localBoolean5 && localEntity2 instanceof Player) {
               Player localPlayer = (Player)localEntity2;
               PlayerTeam localPlayerTeam = localPlayer.getTeam();
               PlayerTeam localPlayerTeam2 = client.player.getTeam();
               if (localPlayerTeam != null && localPlayerTeam2 != null && localPlayerTeam.getColor() == localPlayerTeam2.getColor()) {
                  continue;
               }
            }

            if (client.player.distanceTo(localEntity2) <= 7.0F) {
               return localEntity2;
            }
         }
      }

      return null;
   }

   private boolean a(Entity paramEntity) {
      try {
         if (client.hitResult instanceof EntityHitResult localEntityHitResult && localEntityHitResult.getEntity() == paramEntity) {
            return true;
         }

         return false;
      } catch (Throwable caughtThrowable) {
         this.b(caughtThrowable);
         return false;
      }
   }

   private void r() {
      ClientPacketListener localClientPacketListener = client.getConnection();
      if (localClientPacketListener != null) {
         HitResult localHitResult = client.hitResult;
         boolean localBoolean = false;

         try {
            localBoolean = localHitResult != null && localHitResult.getType() == Type.BLOCK;
         } catch (Throwable caughtThrowable) {
         }

         Action localAction = client.player.swinging && localBoolean ? Action.START_DESTROY_BLOCK : Action.STOP_DESTROY_BLOCK;
         localClientPacketListener.send(new ServerboundPlayerActionPacket(localAction, client.player.blockPosition(), Direction.UP));
         z++;
         this.f("sent " + localAction + " (#" + z + ")");
      }
   }

   private void d(String paramString) {
      w = true;
      this.f("hurt marker: " + paramString);
   }

   private void f(String paramString) {
      if (this.u.getValue()) {
         ChatMessages.a(false, "[Velocity/Grim] " + paramString);
      }
   }

   private void a(Throwable paramThrowable) {
      this.a("[Velocity/Grim] packet error: ", paramThrowable);
   }

   private void b(Throwable paramThrowable) {
      this.a("[Velocity/Grim Reduce] ", paramThrowable);
   }

   private void c(Throwable paramThrowable) {
      this.a("[Velocity/Grim] action error: ", paramThrowable);
   }

   private void a(String paramString, Throwable paramThrowable) {
      String localString = String.valueOf(paramThrowable);
      if (!localString.equals(I)) {
         I = localString;
         ChatMessages.a(false, paramString + localString);
      }
   }

   private BooleanValue a(String paramString, boolean paramBoolean, Supplier<Boolean> paramSupplier) {
      ValueBuilder localValueBuilder = ValueBuilder.create(this, paramString).defaultValue(paramBoolean);
      if (paramSupplier != null) {
         localValueBuilder.visibleWhen(paramSupplier);
      }

      return localValueBuilder.build().asBoolean();
   }

   private static boolean b(Entity paramEntity) {
      return client.player != null && paramEntity != null && paramEntity == client.player;
   }

   static void s() {
      w = false;
      x = false;
   }

   static void t() {
      D = false;
      E = false;
      F = false;
      G = false;
      H = false;
   }

   static void u() {
      B = -1L;
      C = client.player;
      t();
   }

   static void v() {
      if (client.player != C) {
         u();
      }
   }

   static void d(Throwable paramThrowable) {
      String localString = String.valueOf(paramThrowable);
      if (!localString.equals(I)) {
         I = localString;
         System.err.println("[Velocity/Grim Reduce] " + localString);
      }
   }

   private Boolean w() {
      return this.settingMode.isMode("Grim Reduce");
   }

   private Boolean x() {
      return this.settingMode.isMode("Grim Reduce");
   }

   private Boolean y() {
      return this.settingMode.isMode("Grim Reduce");
   }

   private Boolean z() {
      return this.settingMode.isMode("Grim Reduce");
   }

   private Boolean A() {
      return this.settingMode.isMode("Grim Reduce");
   }

   private Boolean B() {
      return this.settingMode.isMode("Grim Reduce");
   }

   static {
      NavenClient localNavenClient = NavenClient.getInstance();
      if (localNavenClient != null && localNavenClient.getEventBus() != null) {
         localNavenClient.getEventBus().register(J);
      }
   }
}
