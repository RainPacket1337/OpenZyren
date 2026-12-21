package a;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.entity.animal.AbstractGolem;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Squid;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "AimAssist",
   description = "Automatically aims at the nearest entity",
   category = ModuleCategory.COMBAT
)
public class AimAssistModule extends Module {
   BooleanValue settingAttackPlayer = ValueBuilder.create(this, "Attack Player").defaultValue(true).build().asBoolean();
   BooleanValue settingAttackInvisible = ValueBuilder.create(this, "Attack Invisible").defaultValue(false).build().asBoolean();
   BooleanValue settingAttackAnimals = ValueBuilder.create(this, "Attack Animals").defaultValue(false).build().asBoolean();
   BooleanValue settingAttackMobs = ValueBuilder.create(this, "Attack Mobs").defaultValue(false).build().asBoolean();
   BooleanValue settingClickOnly = ValueBuilder.create(this, "Click Only").defaultValue(true).build().asBoolean();
   BooleanValue settingSlientAim = ValueBuilder.create(this, "Slient Aim").defaultValue(true).build().asBoolean();
   FloatValue settingRotationSpeed = ValueBuilder.create(this, "Rotation Speed").defaultValue(10.0F).increment(1.0F).minimum(1.0F).maximum(90.0F).build().asFloat();
   FloatValue settingAimRange = ValueBuilder.create(this, "Aim Range").defaultValue(5.0F).increment(0.1F).minimum(1.0F).maximum(6.0F).build().asFloat();
   FloatValue settingFoV = ValueBuilder.create(this, "FoV").defaultValue(360.0F).increment(1.0F).minimum(10.0F).maximum(360.0F).build().asFloat();
   ModeValue settingPriority = ValueBuilder.create(this, "Priority").modes("Health", "FoV", "Range", "None").build().asMode();
   public ClientVector2 screenPosition = new ClientVector2();
   public boolean y = false;
   public boolean z = this.settingSlientAim.value;

   @Subscribe
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
      if (paramClientTickEvent.getPhase() == EventPhase.PRE && minecraft.player != null) {
         if (this.settingClickOnly.value && !minecraft.options.keyAttack.isDown()) {
            this.y = false;
            return;
         }

         Entity localEntity = this.c();
         float localFloat;
         float localFloat2;
         if (localEntity != null) {
            ClientVector2 localClientVector2 = RotationUtils.c(localEntity);
            localFloat = minecraft.player.getYRot() + RotationUtils.a(localClientVector2.getX(), minecraft.player.getYRot());
            localFloat2 = localClientVector2.getY();
            this.y = true;
         } else {
            localFloat = minecraft.player.getYRot();
            localFloat2 = minecraft.player.getXRot();
            if (this.screenPosition.getX() % 360.0F == localFloat % 360.0F) {
               this.y = false;
            }
         }

         if (this.y) {
            this.screenPosition.setX(RotationUtils.a(this.settingRotationSpeed.getValue(), this.screenPosition.getX(), localFloat));
            this.screenPosition.setY(localFloat2);
         } else {
            this.screenPosition.setX(localFloat);
            this.screenPosition.setY(localFloat2);
         }
      }
   }

   public boolean a(Entity paramEntity) {
      if (paramEntity == minecraft.player) {
         return false;
      } else if (paramEntity instanceof LivingEntity localLivingEntity) {
         if (localLivingEntity instanceof FakeRemotePlayer) {
            return false;
         } else {
            AntiBotsModule localAntiBotsModule = (AntiBotsModule)NavenClient.getInstance().getModuleManager().getModule(AntiBotsModule.class);
            if (localAntiBotsModule == null || !localAntiBotsModule.isEnabled() || !AntiBotsModule.b(paramEntity) && !AntiBotsModule.a(paramEntity)) {
               if (TeamsModule.a(localLivingEntity)) {
                  return false;
               } else if (FriendList.a(localLivingEntity)) {
                  return false;
               } else if (localLivingEntity.isDeadOrDying() || localLivingEntity.getHealth() <= 0.0F) {
                  return false;
               } else if (paramEntity instanceof ArmorStand) {
                  return false;
               } else if (paramEntity.isInvisible() && !this.settingAttackInvisible.getValue()) {
                  return false;
               } else if (paramEntity instanceof Player && !this.settingAttackPlayer.getValue()) {
                  return false;
               } else if (!(paramEntity instanceof Player) || !((double)paramEntity.getBbWidth() < 0.5) && !localLivingEntity.isSleeping()) {
                  if ((paramEntity instanceof Mob || paramEntity instanceof Slime || paramEntity instanceof Bat || paramEntity instanceof AbstractGolem) && !this.settingAttackMobs.getValue()) {
                     return false;
                  } else if ((paramEntity instanceof Animal || paramEntity instanceof Squid) && !this.settingAttackAnimals.getValue()) {
                     return false;
                  } else {
                     return paramEntity instanceof Villager && !this.settingAttackAnimals.getValue() ? false : !(paramEntity instanceof Player) || !paramEntity.isSpectator();
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public boolean b(Entity paramEntity) {
      if (!this.a(paramEntity)) {
         return false;
      } else {
         Vec3 localVec3 = RotationUtils.a(minecraft.player.getEyePosition(), paramEntity.getBoundingBox());
         if (localVec3.distanceTo(minecraft.player.getEyePosition()) > (double)this.settingAimRange.getValue()) {
            return false;
         } else {
            boolean localBoolean = RotationUtils.a(paramEntity, this.settingFoV.getValue() / 2.0F);
            if (paramEntity.getName().getString().equals("Standing")) {
               System.out.println(localBoolean);
            }

            return localBoolean;
         }
      }
   }

   private Entity c() {
      Stream<Entity> localStream = StreamSupport.<Entity>stream(minecraft.level.entitiesForRendering().spliterator(), true).filter(AimAssistModule::f).filter(this::b);
      List<Entity> localList = localStream.collect(Collectors.toList());
      if (this.settingPriority.isMode("Range")) {
         localList.sort(Comparator.comparingDouble(AimAssistModule::e));
      } else if (this.settingPriority.isMode("FoV")) {
         localList.sort(Comparator.comparingDouble(AimAssistModule::d));
      } else if (this.settingPriority.isMode("Health")) {
         localList.sort(Comparator.comparingDouble(AimAssistModule::c));
      }

      return localList.isEmpty() ? null : (Entity)localList.get(0);
   }

   private static double c(Entity paramEntity) {
      return paramEntity instanceof LivingEntity localLivingEntity ? (double)localLivingEntity.getHealth() : 0.0;
   }

   private static double d(Entity paramEntity) {
      return (double)RotationUtils.c(RotationManager.c.x, RotationUtils.c(paramEntity).x);
   }

   private static double e(Entity paramEntity) {
      return (double)paramEntity.distanceTo(minecraft.player);
   }

   private static boolean f(Entity paramEntity) {
      return paramEntity instanceof Entity;
   }
}

