package navenlib.a.a;

import java.io.IOException;
import java.util.List;

public class k extends j {
   protected k(h var1) {
      this(new navenlib.a.a.b.d(var1.f()), var1);
   }

   protected k(navenlib.a.a.b.d var1, h var2) {
      super(var1, var2);
   }

   @Override
   public navenlib.a.a.b.o b(navenlib.a.a.b.o var1) throws IOException {
      if (!(var1 instanceof navenlib.a.a.b.d)) {
         throw new IllegalArgumentException("MessageBufferPacker accepts only ArrayBufferOutput");
      } else {
         return super.b(var1);
      }
   }

   private navenlib.a.a.b.d a() {
      return (navenlib.a.a.b.d)this.f;
   }

   @Override
   public void c() {
      super.c();
      this.a().f();
   }

   public byte[] h() {
      try {
         this.flush();
      } catch (IOException var2) {
         throw new RuntimeException(var2);
      }

      return this.a().c();
   }

   public navenlib.a.a.b.k i() {
      try {
         this.flush();
      } catch (IOException var2) {
         throw new RuntimeException(var2);
      }

      return this.a().d();
   }

   public List<navenlib.a.a.b.k> j() {
      try {
         this.flush();
      } catch (IOException var2) {
         throw new RuntimeException(var2);
      }

      return this.a().e();
   }

   public int k() {
      return this.a().b();
   }
}


