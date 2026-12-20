package navenlib.a.a.b;

public class c implements n {
   private k b;
   private boolean c;

   public c(k var1) {
      this.b = var1;
      if (var1 == null) {
         this.c = true;
      } else {
         this.c = false;
      }
   }

   public c(byte[] var1) {
      this(var1, 0, var1.length);
   }

   public c(byte[] var1, int var2, int var3) {
      this(k.b(navenlib.a.a.n.b(var1, "input array is null"), var2, var3));
   }

   public k b(k var1) {
      k var2 = this.b;
      this.b = var1;
      if (var1 == null) {
         this.c = true;
      } else {
         this.c = false;
      }

      return var2;
   }

   public void b(byte[] var1) {
      this.b(k.b(navenlib.a.a.n.b(var1, "input array is null")));
   }

   public void b(byte[] var1, int var2, int var3) {
      this.b(k.b(navenlib.a.a.n.b(var1, "input array is null"), var2, var3));
   }

   @Override
   public k b() {
      if (this.c) {
         return null;
      } else {
         this.c = true;
         return this.b;
      }
   }

   @Override
   public void close() {
      this.b = null;
      this.c = true;
   }
}


