package a;

import net.minecraft.client.KeyMapping;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.phys.HitResult.Type;
import tech.mixin.accessors.MinecraftAccessor;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "AutoClicker",
   c = "Automatically clicks for you",
   d = ModuleCategory.COMBAT
)
public class AutoClickerModule extends Module {
   private final cm__636d m = cI__6349.a(this, "CPS").a(10.0F).d(1.0F).b(5.0F).c(20.0F).a().d();
   private final cl__636c o = cI__6349.a(this, "Item Check").a(true).a().c();
   private float p = 0.0F;

   @b
   public void a(Z__5a var1) {
      if (var1.c() == n__6e.PRE) {
         MinecraftAccessor var2 = (MinecraftAccessor)b;
         Item var3 = b.player.getMainHandItem().getItem();
         if (b.options.keyAttack.isDown()
            && (b.player.getMainHandItem().is(ItemTags.SWORDS) || var3 instanceof AxeItem || !this.o.l())
            && b.hitResult.getType() != Type.BLOCK) {
            this.p = this.p + this.m.p() / 20.0F;
            if (this.p >= 1.0F / this.m.p()) {
               var2.setMissTime(0);
               KeyMapping.click(b.options.keyAttack.getKey());
               this.p--;
            }
         } else {
            this.p = 0.0F;
         }
      }
   }
}
