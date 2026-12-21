package a;

public final class ScaffoldPlacementState {
   public static boolean a;
   public static int b;

   private ScaffoldPlacementState() {
   }

   public static void a() {
      a = true;
      b = 0;
   }

   public static void a(boolean paramBoolean) {
      a = false;
      b = 0;
   }

   public static void b() {
      a(false);
   }

   public static void b(boolean paramBoolean) {
      a = false;
      b = 0;
   }
}
