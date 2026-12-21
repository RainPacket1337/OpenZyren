package a;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import tech.mixin.accessors.MultiPlayerGameModeAccessor;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "MidPearl",
   description = "Middle-click to throw an ender pearl",
   category = ModuleCategory.COMBAT
)
public class MidPearlModule extends Module {
   private final FloatValue settingMinSwitchDelay = ValueBuilder.create(this, "Min Switch Delay").defaultValue(0.0F).minimum(0.0F).maximum(1000.0F).increment(50.0F).build().asFloat();
   private final FloatValue settingMaxSwitchDelay = ValueBuilder.create(this, "Max Switch Delay").defaultValue(5.0F).minimum(0.0F).maximum(1000.0F).increment(50.0F).build().asFloat();
   private final MillisTimer timer = new MillisTimer();
   private boolean q;
   private boolean r;
   private int s = -1;

   @Override
   public void onEnable() {
      this.s = -1;
      this.q = false;
      this.r = false;
      this.timer.a();
   }

   @Override
   public void onDisable() {
      if (this.r && minecraft.player != null && this.s >= 0) {
         InteractionUtils.b(minecraft.player.getInventory(), this.s);
      }

      this.r = false;
      this.q = false;
      this.s = -1;
   }

   @Subscribe
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
      if (Module.minecraft == null || Module.minecraft.player == null || !Module.minecraft.player.isUsingItem()) {
         if (paramClientTickEvent.getPhase() == EventPhase.PRE) {
            if (minecraft.player != null && minecraft.level != null && minecraft.gameMode != null && minecraft.player.isAlive()) {
               if (minecraft.options.keyPickItem.isDown()) {
                  this.timer.a();
                  this.q = true;
                  this.r = false;
               }

               if (this.q && this.timer.a(this.c())) {
                  int localInt = this.q();
                  if (localInt != -1) {
                     this.s = minecraft.player.getInventory().getSelectedSlot();
                     InteractionUtils.b(minecraft.player.getInventory(), localInt);
                     ((MultiPlayerGameModeAccessor)minecraft.gameMode).invokeEnsureHasSentCarriedItem();
                     InteractionUtils.b(minecraft.gameMode, minecraft.player, InteractionHand.MAIN_HAND);
                     this.timer.a();
                     this.q = false;
                     this.r = true;
                  }
               }

               if (this.r && this.timer.a(this.c())) {
                  if (this.s >= 0) {
                     InteractionUtils.b(minecraft.player.getInventory(), this.s);
                  }

                  this.r = false;
               }
            }
         }
      }
   }

   private double c() {
      float localFloat = this.settingMinSwitchDelay.getValue();
      float localFloat2 = this.settingMaxSwitchDelay.getValue();
      if (localFloat2 < localFloat) {
         localFloat2 = localFloat;
      }

      return MathUtils.a((double)localFloat, (double)localFloat2);
   }

   private int q() {
      if (minecraft.player == null) {
         return -1;
      } else {
         for (int index = 0; index <= 8; index++) {
            ItemStack localItemStack = minecraft.player.getInventory().getItem(index);
            if (!localItemStack.isEmpty() && localItemStack.getItem() == Items.ENDER_PEARL) {
               return index;
            }
         }

         return -1;
      }
   }
}
