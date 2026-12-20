package a;

import java.util.Set;
import net.minecraft.client.player.AbstractClientPlayer;

class cN__634e {
   AbstractClientPlayer a;
   bh__6268 b;
   Set<String> c;

   public AbstractClientPlayer a() {
      return this.a;
   }

   public bh__6268 b() {
      return this.b;
   }

   public Set<String> c() {
      return this.c;
   }

   public void a(AbstractClientPlayer var1) {
      this.a = var1;
   }

   public void a(bh__6268 var1) {
      this.b = var1;
   }

   public void a(Set<String> var1) {
      this.c = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof cN__634e var2) {
         if (!var2.a(this)) {
            return false;
         } else {
            AbstractClientPlayer var3 = this.a();
            AbstractClientPlayer var4 = var2.a();
            if (var3 == null ? var4 == null : var3.equals(var4)) {
               bh__6268 var5 = this.b();
               bh__6268 var6 = var2.b();
               if (var5 == null ? var6 == null : var5.equals(var6)) {
                  Set var7 = this.c();
                  Set var8 = var2.c();
                  return var7 == null ? var8 == null : var7.equals(var8);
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

   protected boolean a(Object var1) {
      return var1 instanceof cN__634e;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      AbstractClientPlayer var3 = this.a();
      var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
      bh__6268 var4 = this.b();
      var2 = var2 * 59 + (var4 == null ? 43 : var4.hashCode());
      Set var5 = this.c();
      return var2 * 59 + (var5 == null ? 43 : var5.hashCode());
   }

   @Override
   public String toString() {
      return "ItemTracker.TargetInfo(player=" + this.a() + ", position=" + this.b() + ", description=" + this.c() + ")";
   }

   public cN__634e(AbstractClientPlayer var1, bh__6268 var2, Set<String> var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
   }
}
