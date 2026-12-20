package navenlib.a.b.a;
import navenlib.a.b.O__4f;
import navenlib.a.b.e__65;

import navenlib.a.b.M__4d;
import navenlib.a.b.c__63;
import navenlib.a.b.g__67;
import java.io.IOException;
import java.util.Arrays;

public class e extends c implements M__4d {
   public e(byte[] var1) {
      super(var1);
   }

   public e(String var1) {
      super(var1);
   }

   @Override
   public c__63 e() {
      return c__63.STRING;
   }

   public M__4d au() {
      return this;
   }

   @Override
   public M__4d S() {
      return this;
   }

   @Override
   public void b(navenlib.a.a.j var1) throws IOException {
      var1.i(this.b.length);
      var1.b(this.b);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 instanceof g__67 var2) {
         if (!var2.n()) {
            return false;
         } else {
            return var2 instanceof e var3 ? Arrays.equals(this.b, var3.b) : Arrays.equals(this.b, var2.z().ar());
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
   public e__65 z() {
      return this.S();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public O__4f f() {
      return this.au();
   }
}


