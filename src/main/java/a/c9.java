package a;

import com.mojang.blaze3d.vertex.PoseStack;

public class c9 {
   private static c7 a;

   public static void a() {
      if (a == null) {
         c7 var0 = new c7(k__6b.Triangles, l__6c.Vec2);
         var0.a();
         var0.a(var0.a(-1.0, -1.0).b(), var0.a(-1.0, 1.0).b(), var0.a(1.0, 1.0).b(), var0.a(1.0, -1.0).b());
         var0.d();
         a = var0;
      }
   }

   public static boolean b() {
      return a != null;
   }

   public static void a(PoseStack var0) {
      a();
      a.a(var0);
   }

   public static void b(PoseStack var0) {
      a();
      a.b(var0);
   }

   public static void c() {
      if (a != null) {
         a.e();
      }
   }
}
