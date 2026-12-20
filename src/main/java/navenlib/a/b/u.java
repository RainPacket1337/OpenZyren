package navenlib.a.b;

import navenlib.a.a.j;
import java.io.IOException;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

class u extends k__6b implements Q__51 {
   final j__6a a;

   u(j__6a var1) {
      super(var1);
      this.a = var1;
   }

   @Override
   public c__63 e() {
      return c__63.MAP;
   }

   @Override
   public Q__51 B() {
      return this;
   }

   public I__49 J() {
      return h__68.c(this.aj());
   }

   @Override
   public int ae() {
      return this.aj().length / 2;
   }

   @Override
   public Set<g__67> af() {
      return this.J().af();
   }

   @Override
   public Set<Entry<g__67, g__67>> ag() {
      return this.J().ag();
   }

   @Override
   public Collection<g__67> ah() {
      return this.J().ah();
   }

   @Override
   public g__67[] aj() {
      return (g__67[])this.a.o;
   }

   @Override
   public Map<g__67, g__67> ai() {
      return this.J().ai();
   }

   @Override
   public void b(j var1) throws IOException {
      this.J().b(var1);
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public O__4f f() {
      return this.J();
   }
}

