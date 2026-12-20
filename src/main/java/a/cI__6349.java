package a;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class cI__6349 {
   private final NamedComponent a;
   private final String b;
   private c__63 c;
   private Consumer<ci__6369> d;
   private Supplier<Boolean> e;
   private boolean f;
   private float g;
   private float h;
   private float i;
   private float j;
   private String[] k;
   private int l;
   private String m;

   private cI__6349(NamedComponent var1, String var2) {
      this.a = var1;
      this.b = var2;
   }

   public static cI__6349 a(NamedComponent var0, String var1) {
      return new cI__6349(var0, var1);
   }

   public cI__6349 a(c__63 var1) {
      this.c = var1;
      return this;
   }

   public cI__6349 a(boolean var1) {
      if (this.c == null) {
         this.a(c__63.BOOLEAN);
      }

      if (this.c != c__63.BOOLEAN) {
         throw new IllegalStateException("Value type is not boolean");
      } else {
         this.f = var1;
         return this;
      }
   }

   public cI__6349 a(float var1) {
      if (this.c == null) {
         this.a(c__63.FLOAT);
      }

      if (this.c != c__63.FLOAT) {
         throw new IllegalStateException("Value type is not float");
      } else {
         this.g = var1;
         return this;
      }
   }

   public cI__6349 b(float var1) {
      if (this.c == null) {
         this.a(c__63.FLOAT);
      }

      if (this.c != c__63.FLOAT) {
         throw new IllegalStateException("Value type is not float");
      } else {
         this.h = var1;
         return this;
      }
   }

   public cI__6349 c(float var1) {
      if (this.c == null) {
         this.a(c__63.FLOAT);
      }

      if (this.c != c__63.FLOAT) {
         throw new IllegalStateException("Value type is not float");
      } else {
         this.i = var1;
         return this;
      }
   }

   public cI__6349 d(float var1) {
      if (this.c == null) {
         this.a(c__63.FLOAT);
      }

      if (this.c != c__63.FLOAT) {
         throw new IllegalStateException("Value type is not float");
      } else {
         this.j = var1;
         return this;
      }
   }

   public cI__6349 a(String... var1) {
      if (this.c == null) {
         this.a(c__63.MODE);
      }

      if (this.c != c__63.MODE) {
         throw new IllegalStateException("Value type is not mode");
      } else {
         this.k = var1;
         return this;
      }
   }

   public cI__6349 a(int var1) {
      if (this.c == null) {
         this.a(c__63.MODE);
      }

      if (this.c != c__63.MODE) {
         throw new IllegalStateException("Value type is not mode");
      } else {
         this.l = var1;
         return this;
      }
   }

   public cI__6349 a(String var1) {
      if (this.c == null) {
         this.a(c__63.STRING);
      }

      if (this.c != c__63.STRING) {
         throw new IllegalStateException("Value type is not string");
      } else {
         this.m = var1;
         return this;
      }
   }

   public cI__6349 a(Consumer<ci__6369> var1) {
      this.d = var1;
      return this;
   }

   public cI__6349 a(Supplier<Boolean> var1) {
      this.e = var1;
      return this;
   }

   public ci__6369 a() {
      if (this.c == null) {
         throw new IllegalStateException("Value type is not set");
      } else {
         switch (cJ__634a.a[this.c.ordinal()]) {
            case 1:
               return new cl__636c(this.a, this.b, this.f, this.d, this.e);
            case 2:
               return new cm__636d(this.a, this.b, this.g, this.h, this.i, this.j, this.d, this.e);
            case 3:
               if (this.k == null) {
                  throw new IllegalStateException("Modes are not set");
               }

               return new ck__636b(this.a, this.b, this.k, this.l, this.d, this.e);
            case 4:
               if (this.m == null) {
                  throw new IllegalStateException("Default string value is not set");
               }

               return new cj__636a(this.a, this.b, this.m, this.d, this.e);
            default:
               throw new IllegalStateException("Unknown value type");
         }
      }
   }
}
