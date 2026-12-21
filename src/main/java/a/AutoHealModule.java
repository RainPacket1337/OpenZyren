package a;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "AutoHeal",
   description = "Automatically heals you when you're low on health.",
   category = ModuleCategory.COMBAT
)
public class AutoHealModule extends Module {
   private final MillisTimer timer = new MillisTimer();
   private final BooleanValue settingSpeedCheck = ValueBuilder.create(this, "Speed Check").defaultValue(true).build().asBoolean();
   private final BooleanValue settingRegenCheck = ValueBuilder.create(this, "Regen Check").defaultValue(true).build().asBoolean();
   private final FloatValue settingDelay = ValueBuilder.create(this, "Delay").defaultValue(500.0F).increment(1.0F).minimum(300.0F).maximum(1000.0F).build().asFloat();
   private final FloatValue settingHealthPercent = ValueBuilder.create(this, "Health Percent").defaultValue(0.5F).increment(0.05F).minimum(0.0F).maximum(1.0F).build().asFloat();
   private final ModeValue settingMode = ValueBuilder.create(this, "Mode").modes("Soup", "Head").defaultValue(0).build().asMode();
   private boolean t = false;
   private boolean u = false;
   private boolean v = false;

   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (Module.minecraft == null || Module.minecraft.player == null || !Module.minecraft.player.isUsingItem()) {
         if (paramMovementPacketEvent.getPhase() == EventPhase.PRE) {
            if (this.u) {
               BlockPredictionUtils.a(AutoHealModule::c);
               this.u = false;
               return;
            }

            if (this.v) {
               minecraft.getConnection().send(new ServerboundPlayerActionPacket(Action.DROP_ITEM, BlockPos.ZERO, Direction.DOWN));
               this.v = false;
               return;
            }

            if (this.t) {
               minecraft.getConnection().send(new ServerboundSetCarriedItemPacket(minecraft.player.getInventory().getSelectedSlot()));
               this.t = false;
               return;
            }

            if (!this.timer.a((double)this.settingDelay.getValue())) {
               return;
            }

            if (minecraft.player.hasEffect(MobEffects.SPEED) && this.settingSpeedCheck.getValue()) {
               return;
            }

            if (minecraft.player.hasEffect(MobEffects.REGENERATION) && this.settingRegenCheck.getValue()) {
               return;
            }

            if (minecraft.player.getHealth() / minecraft.player.getMaxHealth() < this.settingHealthPercent.getValue()) {
               if (this.settingMode.isMode("Soup")) {
                  for (int index = 0; index < 9; index++) {
                     ItemStack localItemStack = minecraft.player.getInventory().getItem(index);
                     if (localItemStack.getItem() == Items.MUSHROOM_STEW) {
                        this.a(index, true);
                        this.t = true;
                        break;
                     }
                  }
               } else if (this.settingMode.isMode("Head")) {
                  for (int index2 = 0; index2 < 9; index2++) {
                     ItemStack localItemStack2 = minecraft.player.getInventory().getItem(index2);
                     if (InventoryItemUtils.i(localItemStack2)) {
                        this.a(index2, false);
                        this.t = true;
                        break;
                     }
                  }
               }
            }
         }
      }
   }

   private void a(int paramInt, boolean paramBoolean) {
      minecraft.getConnection().send(new ServerboundSetCarriedItemPacket(paramInt));
      this.v = paramBoolean;
      this.u = true;
   }

   private static Packet c(int paramInt) {
      return new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, paramInt, minecraft.player.getYRot(), minecraft.player.getXRot());
   }
}
