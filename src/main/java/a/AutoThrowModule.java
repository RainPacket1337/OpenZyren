package a;

import java.util.Comparator;
import java.util.Optional;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "AutoThrow",
   description = "Automatically throw snowballs and eggs.",
   category = ModuleCategory.COMBAT
)
public class AutoThrowModule extends Module {
   private final FloatValue settingMinDistance = ValueBuilder.create(this, "Min Distance").defaultValue(3.0F).increment(1.0F).minimum(3.0F).maximum(10.0F).build().asFloat();
   private final FloatValue settingMaxDistance = ValueBuilder.create(this, "Max Distance").defaultValue(8.0F).increment(1.0F).minimum(3.0F).maximum(30.0F).build().asFloat();
   private final FloatValue settingDelay = ValueBuilder.create(this, "Delay").defaultValue(500.0F).increment(50.0F).minimum(50.0F).maximum(2000.0F).build().asFloat();
   private final FloatValue settingPredict = ValueBuilder.create(this, "Predict").defaultValue(0.8F).increment(0.1F).minimum(0.0F).maximum(2.0F).build().asFloat();
   private final MillisTimer timer = new MillisTimer();
   public ClientVector2 screenPosition;
   private int t;
   private boolean u = false;
   private InteractionHand v;

   @Subscribe
   public void onPlayerUpdate(PlayerUpdateEvent paramPlayerUpdateEvent) {
      if (this.isEnabled() && minecraft.player != null && minecraft.level != null) {
         if (minecraft.screen != null) {
            this.s();
         } else if (this.q()) {
            this.b(false);
         } else if (minecraft.player.isUsingItem()) {
            this.screenPosition = null;
            this.v = null;
         } else {
            ItemStack localItemStack = minecraft.player.getMainHandItem();
            if (localItemStack.is(Items.CROSSBOW)) {
               this.s();
            } else {
               ScaffoldModule localScaffoldModule = (ScaffoldModule)NavenClient.getInstance().getModuleManager().getModule(ScaffoldModule.class);
               StuckModule localStuckModule = (StuckModule)NavenClient.getInstance().getModuleManager().getModule(StuckModule.class);
               BlinkModule localBlinkModule = (BlinkModule)NavenClient.getInstance().getModuleManager().getModule(BlinkModule.class);
               AutoMLGModule localAutoMLGModule = (AutoMLGModule)NavenClient.getInstance().getModuleManager().getModule(AutoMLGModule.class);
               LongJumpModule localLongJumpModule = (LongJumpModule)NavenClient.getInstance().getModuleManager().getModule(LongJumpModule.class);
               CrystalAuraModule localCrystalAuraModule = (CrystalAuraModule)NavenClient.getInstance().getModuleManager().getModule(CrystalAuraModule.class);
               KillAuraModule localKillAuraModule = (KillAuraModule)NavenClient.getInstance().getModuleManager().getModule(KillAuraModule.class);
               HelperModule localHelperModule = (HelperModule)NavenClient.getInstance().getModuleManager().getModule(HelperModule.class);
               PearlPredictionModule localPearlPredictionModule = (PearlPredictionModule)NavenClient.getInstance().getModuleManager().getModule(PearlPredictionModule.class);
               if ((localScaffoldModule == null || !localScaffoldModule.isEnabled()) && (localStuckModule == null || !localStuckModule.isEnabled()) && (localBlinkModule == null || !localBlinkModule.isEnabled())) {
                  if ((localAutoMLGModule == null || !localAutoMLGModule.isEnabled() || !localAutoMLGModule.o)
                     && (localLongJumpModule == null || !localLongJumpModule.isEnabled() || LongJumpModule.rotation == null)
                     && (localCrystalAuraModule == null || !localCrystalAuraModule.isEnabled() || CrystalAuraModule.screenPosition == null)
                     && (localKillAuraModule == null || !localKillAuraModule.isEnabled() || KillAuraModule.r == null || KillAuraModule.screenPosition == null)
                     && (localHelperModule == null || !localHelperModule.isEnabled() || localHelperModule.screenPosition == null)
                     && (localPearlPredictionModule == null || !localPearlPredictionModule.isEnabled() || !PearlPredictionModule.o || PearlPredictionModule.screenPosition == null)) {
                     ItemStack localItemStack2 = minecraft.player.getOffhandItem();
                     if ((localItemStack2.is(Items.ENCHANTED_GOLDEN_APPLE) || localItemStack2.is(Items.GOLDEN_APPLE))
                        && minecraft.player.isUsingItem()
                        && minecraft.player.getUsedItemHand() == InteractionHand.OFF_HAND) {
                        this.b(false);
                     } else if (this.v == null) {
                        boolean localBoolean = a(localItemStack);
                        boolean localBoolean2 = a(localItemStack2);
                        boolean localBoolean3 = !localBoolean && localBoolean2;
                        byte localByte = -1;
                        if (!localBoolean3) {
                           localByte = (byte)(localBoolean ? minecraft.player.getInventory().getSelectedSlot() : this.c());
                           if (localByte == -1) {
                              this.b(false);
                              return;
                           }
                        } else if (this.u) {
                           InteractionUtils.b(minecraft.player.getInventory(), this.t);
                           this.u = false;
                        }

                        if (!this.timer.a((double)this.settingDelay.getValue())) {
                           this.b(false);
                        } else {
                           Optional localOptional = this.r();
                           if (localOptional.isEmpty()) {
                              this.b(false);
                           } else if (!localBoolean3 && !b(localItemStack)) {
                              this.b(false);
                           } else {
                              Entity localEntity = (Entity)localOptional.get();
                              ClientVector2 localClientVector2 = this.a(localEntity);
                              if (localClientVector2 == null) {
                                 this.b(false);
                              } else {
                                 localClientVector2.y = Math.max(-90.0F, Math.min(90.0F, localClientVector2.y));
                                 double localDouble = (double)minecraft.player.distanceTo(localEntity);
                                 if (this.a(localClientVector2, Math.min(3.0, localDouble))) {
                                    this.b(false);
                                 } else {
                                    this.screenPosition = localClientVector2;
                                    if (localBoolean3) {
                                       this.v = InteractionHand.OFF_HAND;
                                    } else if (!this.u) {
                                       if (minecraft.player.getInventory().getSelectedSlot() == localByte) {
                                          this.v = InteractionHand.MAIN_HAND;
                                       } else {
                                          this.t = minecraft.player.getInventory().getSelectedSlot();
                                          InteractionUtils.b(minecraft.player.getInventory(), localByte);
                                          this.u = true;
                                       }
                                    } else if (minecraft.player.getInventory().getSelectedSlot() != localByte) {
                                       this.b(false);
                                    } else {
                                       if (a(minecraft.player.getMainHandItem())) {
                                          InteractionUtils.b(minecraft.gameMode, minecraft.player, InteractionHand.MAIN_HAND);
                                          this.a(InteractionHand.MAIN_HAND);
                                          this.timer.a();
                                       }

                                       InteractionUtils.b(minecraft.player.getInventory(), this.t);
                                       this.u = false;
                                    }
                                 }
                              }
                           }
                        }
                     } else if (!this.timer.a((double)this.settingDelay.getValue())) {
                        this.b(false);
                     } else {
                        Optional localOptional2 = this.r();
                        if (!localOptional2.isEmpty() && this.screenPosition != null) {
                           Entity localEntity2 = (Entity)localOptional2.get();
                           double localDouble2 = (double)minecraft.player.distanceTo(localEntity2);
                           if (this.a(this.screenPosition, Math.min(3.0, localDouble2))) {
                              this.b(false);
                           } else if (this.v == InteractionHand.MAIN_HAND && !a(minecraft.player.getMainHandItem())) {
                              this.b(false);
                           } else if (this.v == InteractionHand.OFF_HAND && !a(localItemStack2)) {
                              this.b(false);
                           } else {
                              InteractionUtils.b(minecraft.gameMode, minecraft.player, this.v);
                              this.a(this.v);
                              this.timer.a();
                              this.screenPosition = null;
                              this.v = null;
                           }
                        } else {
                           this.b(false);
                        }
                     }
                  } else {
                     this.b(false);
                  }
               } else {
                  this.b(false);
               }
            }
         }
      }
   }

   @Subscribe
   public void onHeldItemUpdate(HeldItemUpdateEvent paramHeldItemUpdateEvent) {
      if (this.u && paramHeldItemUpdateEvent.getHand() == InteractionHand.MAIN_HAND && minecraft.player != null) {
         paramHeldItemUpdateEvent.setItemStack(minecraft.player.getInventory().getItem(this.t));
      }
   }

   private ClientVector2 a(Entity paramEntity) {
      if (this.b(paramEntity)) {
         return null;
      } else {
         double localDouble = (double)minecraft.player.distanceTo(paramEntity);
         double localDouble2 = localDouble * (double)this.settingPredict.getValue();
         double localDouble3 = paramEntity.getX() + (paramEntity.getX() - paramEntity.xOld) * localDouble2;
         double localDouble4 = paramEntity.getY() + (paramEntity.getY() - paramEntity.yOld) * localDouble2;
         double localDouble5 = paramEntity.getZ() + (paramEntity.getZ() - paramEntity.zOld) * localDouble2;
         double localDouble6 = localDouble3 - minecraft.player.getX();
         double localDouble7 = localDouble4 + 1.2 - (minecraft.player.getY() + (double)minecraft.player.getEyeHeight());
         double localDouble8 = localDouble5 - minecraft.player.getZ();
         double localDouble9 = Math.sqrt(localDouble6 * localDouble6 + localDouble8 * localDouble8);
         float localFloat = (float)(Math.atan2(localDouble8, localDouble6) * 180.0 / Math.PI) - 90.0F;
         float localFloat2 = -this.a((float)localDouble9, (float)localDouble7, 0.6F, 0.006F);
         return new ClientVector2(localFloat, localFloat2);
      }
   }

   private float a(float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4) {
      float localFloat = paramFloat3 * paramFloat3 * paramFloat3 * paramFloat3 - paramFloat4 * (paramFloat4 * paramFloat * paramFloat + 2.0F * paramFloat2 * paramFloat3 * paramFloat3);
      return localFloat < 0.0F ? 0.0F : (float)Math.toDegrees(Math.atan(((double)(paramFloat3 * paramFloat3) - Math.sqrt((double)localFloat)) / (double)(paramFloat4 * paramFloat)));
   }

   public static boolean a(ItemStack paramItemStack) {
      return paramItemStack.is(Items.EGG) || paramItemStack.is(Items.SNOWBALL);
   }

   private static boolean b(ItemStack paramItemStack) {
      return paramItemStack.isEmpty() || !paramItemStack.is(Items.ENDER_PEARL) && !paramItemStack.is(Items.BOW) && !paramItemStack.has(DataComponents.FOOD) && !c(paramItemStack);
   }

   private static boolean c(ItemStack paramItemStack) {
      return paramItemStack.is(Items.POTION) || paramItemStack.is(Items.SPLASH_POTION) || paramItemStack.is(Items.LINGERING_POTION);
   }

   private int c() {
      int localInt = InventoryItemUtils.a(Items.EGG);
      if (localInt != -1 && localInt < 9) {
         return localInt;
      } else {
         int localInt2 = InventoryItemUtils.a(Items.SNOWBALL);
         return localInt2 != -1 && localInt2 < 9 ? localInt2 : -1;
      }
   }

   private boolean a(ClientVector2 paramClientVector2, double paramDouble) {
      HitResult localHitResult = EntityRaycastUtils.a(new Rotation(paramClientVector2.getX(), paramClientVector2.getY()), paramDouble, 0.0F, minecraft.player, null, false);
      return localHitResult != null && localHitResult.getType() == Type.BLOCK;
   }

   private boolean q() {
      return minecraft.gameMode == null
         ? false
         : minecraft.gameMode.isDestroying() || minecraft.options.keyAttack.isDown() && minecraft.hitResult != null && minecraft.hitResult.getType() == Type.BLOCK;
   }

   private Optional<AbstractClientPlayer> r() {
      return minecraft.level
         .players()
         .stream()
         .filter(AutoThrowModule::i)
         .filter(AutoThrowModule::h)
         .filter(AutoThrowModule::g)
         .filter(this::f)
         .filter(this::e)
         .filter(this::d)
         .filter(AutoThrowModule::c)
         .filter(AutoThrowModule::b)
         .min(Comparator.comparingDouble(AutoThrowModule::a));
   }

   private boolean a(Player paramPlayer) {
      return AntiBotsModule.b(paramPlayer);
   }

   private boolean b(Entity paramEntity) {
      if (paramEntity instanceof FakeRemotePlayer) {
         return true;
      } else {
         return paramEntity instanceof RemotePlayer ? paramEntity.getId() < 0 : false;
      }
   }

   private void a(InteractionHand paramInteractionHand) {
      if (minecraft.getConnection() != null) {
         minecraft.getConnection().send(new ServerboundSwingPacket(paramInteractionHand));
      }
   }

   private void s() {
      this.screenPosition = null;
      if (this.u && minecraft.player != null && !minecraft.player.isUsingItem()) {
         InteractionUtils.b(minecraft.player.getInventory(), this.t);
         this.u = false;
      }

      this.v = null;
      this.timer.a();
   }

   private void b(boolean paramBoolean) {
      this.screenPosition = null;
      if (this.u && minecraft.player != null && !minecraft.player.isUsingItem()) {
         InteractionUtils.b(minecraft.player.getInventory(), this.t);
         this.u = false;
      }

      this.v = null;
      if (paramBoolean) {
         this.timer.a();
      }
   }

   @Override
   public void onEnable() {
      this.screenPosition = null;
      this.u = false;
      this.v = null;
      this.timer.a();
   }

   @Override
   public void onDisable() {
      this.s();
   }

   private static double a(AbstractClientPlayer paramAbstractClientPlayer) {
      return (double)minecraft.player.distanceTo(paramAbstractClientPlayer);
   }

   private static boolean b(AbstractClientPlayer paramAbstractClientPlayer) {
      return !paramAbstractClientPlayer.isInvisible();
   }

   private static boolean c(AbstractClientPlayer paramAbstractClientPlayer) {
      return minecraft.player.hasLineOfSight(paramAbstractClientPlayer);
   }

   private boolean d(AbstractClientPlayer paramAbstractClientPlayer) {
      double localDouble = (double)minecraft.player.distanceTo(paramAbstractClientPlayer);
      return localDouble <= (double)this.settingMaxDistance.getValue() && localDouble >= (double)this.settingMinDistance.getValue();
   }

   private boolean e(AbstractClientPlayer paramAbstractClientPlayer) {
      return !this.b((Entity)paramAbstractClientPlayer);
   }

   private boolean f(AbstractClientPlayer paramAbstractClientPlayer) {
      return !this.a((Player)paramAbstractClientPlayer);
   }

   private static boolean g(AbstractClientPlayer paramAbstractClientPlayer) {
      return !FriendList.a((Entity)paramAbstractClientPlayer);
   }

   private static boolean h(AbstractClientPlayer paramAbstractClientPlayer) {
      return !TeamsModule.a(paramAbstractClientPlayer);
   }

   private static boolean i(AbstractClientPlayer paramAbstractClientPlayer) {
      return paramAbstractClientPlayer != minecraft.player;
   }
}

