package a;

import java.util.Random;

public final class IntRange {
   public final int minimum;
   public final int maximum;

   public IntRange(int paramInt, int paramInt2) {
      this.minimum = paramInt;
      this.maximum = paramInt2;
   }

   public boolean a(int paramInt) {
      return paramInt >= this.minimum && paramInt <= this.maximum;
   }

   public int a(Random paramRandom) {
      return this.maximum < this.minimum ? this.minimum : this.minimum + paramRandom.nextInt(this.maximum - this.minimum + 1);
   }
}
