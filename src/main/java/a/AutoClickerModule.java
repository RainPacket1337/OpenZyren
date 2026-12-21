package a;

import net.minecraft.client.KeyMapping;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.phys.HitResult.Type;
import tech.mixin.accessors.MinecraftAccessor;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "AutoClicker",
   description = "Automatically clicks for you",
   category = ModuleCategory.COMBAT
)
public class AutoClickerModule extends Module {
   private final FloatValue settingCPS = ValueBuilder.create(this, "CPS").defaultValue(10.0F).increment(1.0F).minimum(5.0F).maximum(20.0F).build().asFloat();
   private final BooleanValue settingItemCheck = ValueBuilder.create(this, "Item Check").defaultValue(true).build().asBoolean();
   private float p = 0.0F;

   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (paramMovementPacketEvent.getPhase() == EventPhase.PRE) {
         MinecraftAccessor localMinecraftAccessor = (MinecraftAccessor)minecraft;
         Item localItem = minecraft.player.getMainHandItem().getItem();
         if (minecraft.options.keyAttack.isDown()
            && (minecraft.player.getMainHandItem().is(ItemTags.SWORDS) || localItem instanceof AxeItem || !this.settingItemCheck.getValue())
            && minecraft.hitResult.getType() != Type.BLOCK) {
            this.p = this.p + this.settingCPS.getValue() / 20.0F;
            if (this.p >= 1.0F / this.settingCPS.getValue()) {
               localMinecraftAccessor.setMissTime(0);
               KeyMapping.click(minecraft.options.keyAttack.getKey());
               this.p--;
            }
         } else {
            this.p = 0.0F;
         }
      }
   }
}
