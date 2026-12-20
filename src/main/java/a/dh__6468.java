package a;

import java.util.Random;

public final class dh__6468 {
   public final int a;
   public final int b;

   public dh__6468(int var1, int var2) {
      this.a = var1;
      this.b = var2;
   }

   public boolean a(int var1) {
      return var1 >= this.a && var1 <= this.b;
   }

   public int a(Random var1) {
      return this.b < this.a ? this.a : this.a + var1.nextInt(this.b - this.a + 1);
   }
}
