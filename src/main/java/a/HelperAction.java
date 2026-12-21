package a;

enum HelperAction {
   NONE,
   PLACE_WATER,
   PICKUP_WATER,
   PLACE_BLOCK,
   BREAK_FIRE;

   private static final HelperAction[] b = a();

   private static HelperAction[] a() {
      return new HelperAction[]{NONE, PLACE_WATER, PICKUP_WATER, PLACE_BLOCK, BREAK_FIRE};
   }
}
