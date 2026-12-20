package navenlib.a.b.a;
import navenlib.a.b.O__4f;
import navenlib.a.b.y;

import navenlib.a.b.D__44;
import navenlib.a.b.c__63;
import navenlib.a.b.g__67;
import java.io.IOException;
import java.util.Arrays;

public class d extends c implements D__44 {
   public d(byte[] var1) {
      super(var1);
   }

   @Override
   public c__63 e() {
      return c__63.BINARY;
   }

   public D__44 au() {
      return this;
   }

   @Override
   public D__44 R() {
      return this;
   }

   @Override
   public void b(navenlib.a.a.j var1) throws IOException {
      var1.h(this.b.length);
      var1.b(this.b);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 instanceof g__67 var2) {
         if (!var2.m()) {
            return false;
         } else {
            return var2 instanceof d var3 ? Arrays.equals(this.b, var3.b) : Arrays.equals(this.b, var2.y().ar());
         }
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode(this.b);
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public y y() {
      return this.R();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public O__4f f() {
      return this.au();
   }
}


