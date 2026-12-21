package a;

import java.util.Optional;
import java.util.stream.StreamSupport;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "CrystalAura",
   category = ModuleCategory.COMBAT,
   description = "Automatically attacks end crystals"
)
public class CrystalAuraModule extends Module {
   public static ClientVector2 screenPosition;
   private Entity o;
   BooleanValue settingAttackOnPacketDanger = ValueBuilder.create(this, "Attack on Packet (Danger)").defaultValue(false).build().asBoolean();

   @Subscribe
   public void onMonitoredPacket(MonitoredPacketEvent paramMonitoredPacketEvent) {
      if (paramMonitoredPacketEvent.getPhase() == EventPhase.RECEIVE && paramMonitoredPacketEvent.getPacket() instanceof ClientboundAddEntityPacket && this.settingAttackOnPacketDanger.getValue()) {
         ClientboundAddEntityPacket localClientboundAddEntityPacket = (ClientboundAddEntityPacket)paramMonitoredPacketEvent.getPacket();
         if (localClientboundAddEntityPacket.getType() == EntityType.END_CRYSTAL) {
            EndCrystal localEndCrystal = new EndCrystal(minecraft.level, localClientboundAddEntityPacket.getX(), localClientboundAddEntityPacket.getY(), localClientboundAddEntityPacket.getZ());
            localEndCrystal.setId(localClientboundAddEntityPacket.getId());
            if (minecraft.player.distanceTo(localEndCrystal) <= 4.0F) {
               ClientVector2 localClientVector2 = RotationUtils.c(localEndCrystal);
               minecraft.getConnection()
                  .send(new PosRot(minecraft.player.getX(), minecraft.player.getY(), minecraft.player.getZ(), localClientVector2.getX(), localClientVector2.getY(), minecraft.player.onGround(), minecraft.player.horizontalCollision));
               BlockPredictionUtils.a(CrystalAuraModule::c);
               float localFloat = minecraft.player.getYRot();
               float localFloat2 = minecraft.player.getXRot();
               minecraft.player.setYRot(RotationManager.c.x);
               minecraft.player.setXRot(RotationManager.c.y);
               minecraft.getConnection().send(ServerboundInteractPacket.createAttackPacket(localEndCrystal, false));
               minecraft.player.swing(InteractionHand.MAIN_HAND);
               minecraft.player.setYRot(localFloat);
               minecraft.player.setXRot(localFloat2);
            }
         }
      }
   }

   @Subscribe
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
      if (paramClientTickEvent.getPhase() == EventPhase.PRE && minecraft.player != null && minecraft.level != null) {
         Optional localOptional = StreamSupport.<Entity>stream(minecraft.level.entitiesForRendering().spliterator(), true).filter(CrystalAuraModule::a).findAny();
         screenPosition = null;
         if (localOptional.isPresent()) {
            Entity localEntity = (Entity)localOptional.get();
            ClientVector2 localClientVector2 = RotationUtils.c(localEntity);
            double localDouble = RotationUtils.a(localEntity, localClientVector2);
            if (localDouble <= 3.0) {
               screenPosition = localClientVector2;
               this.o = localEntity;
            }
         }
      }
   }

   @Subscribe
   public void onClick(ClickEvent paramClickEvent) {
      if (this.o != null) {
         float localFloat = minecraft.player.getYRot();
         float localFloat2 = minecraft.player.getXRot();
         minecraft.player.setYRot(screenPosition.x);
         minecraft.player.setXRot(screenPosition.y);
         minecraft.getConnection().send(ServerboundInteractPacket.createAttackPacket(this.o, false));
         minecraft.player.swing(InteractionHand.MAIN_HAND);
         minecraft.player.setYRot(localFloat);
         minecraft.player.setXRot(localFloat2);
         this.o = null;
      }
   }

   private static boolean a(Entity paramEntity) {
      return paramEntity instanceof EndCrystal;
   }

   private static Packet c(int paramInt) {
      return new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, paramInt, minecraft.player.getYRot(), minecraft.player.getXRot());
   }
}
