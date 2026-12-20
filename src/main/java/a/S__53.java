package a;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class S__53 extends N__4e {
   private BlockState b;
   private Vec3 c;

   public BlockState c() {
      return this.b;
   }

   public Vec3 e() {
      return this.c;
   }

   public void a(BlockState var1) {
      this.b = var1;
   }

   public void a(Vec3 var1) {
      this.c = var1;
   }

   @Override
   public String toString() {
      return "EventStuckInBlock(state=" + this.c() + ", stuckSpeedMultiplier=" + this.e() + ")";
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof S__53 var2) {
         if (!var2.a(this)) {
            return false;
         } else {
            BlockState var3 = this.c();
            BlockState var4 = var2.c();
            if (var3 == null ? var4 == null : var3.equals(var4)) {
               Vec3 var5 = this.e();
               Vec3 var6 = var2.e();
               return var5 == null ? var6 == null : var5.equals(var6);
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   protected boolean a(Object var1) {
      return var1 instanceof S__53;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      BlockState var3 = this.c();
      var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
      Vec3 var4 = this.e();
      return var2 * 59 + (var4 == null ? 43 : var4.hashCode());
   }

   public S__53(BlockState var1, Vec3 var2) {
      this.b = var1;
      this.c = var2;
   }
}
