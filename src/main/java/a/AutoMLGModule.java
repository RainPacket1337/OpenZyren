package a;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult.Type;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "AutoMLG",
   description = "Automatically places water when falling",
   category = ModuleCategory.MOVEMENT
)
public class AutoMLGModule extends Module {
   FloatValue settingFallDistance = ValueBuilder.create(this, "Fall Distance").defaultValue(3.0F).increment(0.1F).minimum(3.0F).maximum(15.0F).build().asFloat();
   public boolean o = false;
   private BlockPos p;
   private boolean q = false;
   private int r;
   private int s;

   public static boolean a(double paramDouble) {
      Iterable localIterable = minecraft.level.getBlockCollisions(minecraft.player, minecraft.player.getBoundingBox().move(0.0, paramDouble, 0.0));
      return localIterable.iterator().hasNext();
   }

   @Subscribe
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
      if (paramClientTickEvent.getPhase() == EventPhase.PRE && minecraft.player != null) {
         if (minecraft.player.isUsingItem()) {
            this.q = false;
            return;
         }

         if (minecraft.player.fallDistance > (double)this.settingFallDistance.getValue()) {
            if (this.o && a(minecraft.player.getDeltaMovement().y)) {
               this.q = true;
            } else if (a(minecraft.player.getDeltaMovement().y * 2.0)) {
               for (int index = 0; index < 9; index++) {
                  ItemStack localItemStack = minecraft.player.getInventory().getItem(index);
                  if (!localItemStack.isEmpty() && localItemStack.getItem() == Items.WATER_BUCKET) {
                     this.r = minecraft.player.getInventory().getSelectedSlot();
                     InteractionUtils.b(minecraft.player.getInventory(), index);
                     this.o = true;
                     this.s = 5;
                  }
               }
            }
         }

         if (--this.s == 0 && this.o) {
            this.o = false;
            Notification localNotification = new Notification(NotificationLevel.WARNING, "Failed to place water!", 3000L);
            NavenClient.getInstance().getNotificationManager().a(localNotification);
         }
      }
   }

   @Subscribe
   public void onClick(ClickEvent paramClickEvent) {
      if (minecraft.player != null && minecraft.player.isUsingItem()) {
         this.q = false;
      } else {
         if (this.q) {
            this.q = false;
            if (minecraft.hitResult.getType() == Type.BLOCK && ((BlockHitResult)minecraft.hitResult).getDirection() == Direction.UP) {
               this.p = ((BlockHitResult)minecraft.hitResult).getBlockPos().above();
               this.a(minecraft.player, minecraft.level, InteractionHand.MAIN_HAND);
            } else {
               Notification localNotification = new Notification(NotificationLevel.WARNING, "Failed to place water!", 3000L);
               NavenClient.getInstance().getNotificationManager().a(localNotification);
               this.o = false;
            }
         } else if (this.p != null) {
            this.o = false;
            BlockPos localBlockPos = ((BlockHitResult)minecraft.hitResult).getBlockPos().above();
            if (localBlockPos.equals(this.p)) {
               this.a(minecraft.player, minecraft.level, InteractionHand.MAIN_HAND);
            } else {
               Notification localNotification2 = new Notification(NotificationLevel.WARNING, "Failed to recycle the water dues to moving!", 3000L);
               NavenClient.getInstance().getNotificationManager().a(localNotification2);
            }

            InteractionUtils.b(minecraft.player.getInventory(), this.r);
            this.p = null;
         }
      }
   }

   public InteractionResult a(Player paramPlayer, Level paramLevel, InteractionHand paramInteractionHand) {
      return InteractionUtils.b(minecraft.gameMode, paramPlayer, paramInteractionHand);
   }
}
