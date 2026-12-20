package navenlib.a.b;

import java.math.BigDecimal;
import java.math.BigInteger;

abstract class l__6c extends k__6b implements S__53 {
   final j__6a a;

   l__6c(j__6a var1) {
      super(var1);
      this.a = var1;
   }

   @Override
   public S__53 u() {
      return this;
   }

   @Override
   public byte ak() {
      return this.a.l == d__64.BIG_INTEGER ? ((BigInteger)this.a.o).byteValue() : (byte)((int)this.a.m);
   }

   @Override
   public short al() {
      return this.a.l == d__64.BIG_INTEGER ? ((BigInteger)this.a.o).shortValue() : (short)((int)this.a.m);
   }

   @Override
   public int am() {
      return this.a.l == d__64.BIG_INTEGER ? ((BigInteger)this.a.o).intValue() : (int)this.a.m;
   }

   @Override
   public long an() {
      return this.a.l == d__64.BIG_INTEGER ? ((BigInteger)this.a.o).longValue() : this.a.m;
   }

   @Override
   public BigInteger ao() {
      if (this.a.l == d__64.BIG_INTEGER) {
         return (BigInteger)this.a.o;
      } else {
         return this.a.l == d__64.DOUBLE ? new BigDecimal(this.a.n).toBigInteger() : BigInteger.valueOf(this.a.m);
      }
   }

   @Override
   public float ap() {
      if (this.a.l == d__64.BIG_INTEGER) {
         return ((BigInteger)this.a.o).floatValue();
      } else {
         return this.a.l == d__64.DOUBLE ? (float)this.a.n : (float)this.a.m;
      }
   }

   @Override
   public double aq() {
      if (this.a.l == d__64.BIG_INTEGER) {
         return ((BigInteger)this.a.o).doubleValue();
      } else {
         return this.a.l == d__64.DOUBLE ? this.a.n : (double)this.a.m;
      }
   }
}



