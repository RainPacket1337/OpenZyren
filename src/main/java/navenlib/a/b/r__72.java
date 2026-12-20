package navenlib.a.b;

import navenlib.a.a.j;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

class r__72 extends k__6b implements x {
   final j__6a a;

   r__72(j__6a var1) {
      super(var1);
      this.a = var1;
   }

   @Override
   public c__63 e() {
      return c__63.ARRAY;
   }

   @Override
   public x A() {
      return this;
   }

   public C__43 a() {
      return h__68.b(this.H());
   }

   @Override
   public int F() {
      return this.H().length;
   }

   @Override
   public g__67 b(int var1) {
      return this.H()[var1];
   }

   @Override
   public g__67 c(int var1) {
      g__67[] var2 = this.H();
      return (g__67)(var2.length < var1 && var1 >= 0 ? h__68.b() : var2[var1]);
   }

   @Override
   public Iterator<g__67> iterator() {
      return this.G().iterator();
   }

   @Override
   public List<g__67> G() {
      return Arrays.asList(this.H());
   }

   public g__67[] H() {
      return (g__67[])this.a.o;
   }

   @Override
   public void b(j var1) throws IOException {
      this.a().b(var1);
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public O__4f f() {
      return this.a();
   }
}

