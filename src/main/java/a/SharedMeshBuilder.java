package a;

import com.mojang.blaze3d.vertex.PoseStack;

public class SharedMeshBuilder {
   private static MeshBuilder a;

   public static void a() {
      if (a == null) {
         MeshBuilder localMeshBuilder = new MeshBuilder(MeshPrimitive.Triangles, MeshAttribute.Vec2);
         localMeshBuilder.a();
         localMeshBuilder.a(localMeshBuilder.a(-1.0, -1.0).b(), localMeshBuilder.a(-1.0, 1.0).b(), localMeshBuilder.a(1.0, 1.0).b(), localMeshBuilder.a(1.0, -1.0).b());
         localMeshBuilder.d();
         a = localMeshBuilder;
      }
   }

   public static boolean b() {
      return a != null;
   }

   public static void a(PoseStack paramPoseStack) {
      a();
      a.a(paramPoseStack);
   }

   public static void b(PoseStack paramPoseStack) {
      a();
      a.b(paramPoseStack);
   }

   public static void c() {
      if (a != null) {
         a.e();
      }
   }
}
