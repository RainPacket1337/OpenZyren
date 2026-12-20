package navenlib.a.b;

import navenlib.a.a.j;
import java.io.IOException;
import java.time.Instant;

class w extends k__6b implements f__66 {
   final j__6a a;

   w(j__6a var1) {
      super(var1);
      this.a = var1;
   }

   @Override
   public boolean r() {
      return true;
   }

   @Override
   public c__63 e() {
      return c__63.EXTENSION;
   }

   @Override
   public f__66 D() {
      return this;
   }

   public N__4e M() {
      return (N__4e)this.a.o;
   }

   @Override
   public byte I() {
      return ((N__4e)this.a.o).I();
   }

   @Override
   public byte[] J() {
      return ((N__4e)this.a.o).J();
   }

   @Override
   public void b(j var1) throws IOException {
      ((N__4e)this.a.o).b(var1);
   }

   @Override
   public long a() {
      return ((N__4e)this.a.o).a();
   }

   @Override
   public int b() {
      return ((N__4e)this.a.o).b();
   }

   @Override
   public long c() {
      return ((N__4e)this.a.o).c();
   }

   @Override
   public Instant d() {
      return ((N__4e)this.a.o).d();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public O__4f f() {
      return this.M();
   }
}

