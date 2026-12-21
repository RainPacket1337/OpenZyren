package a;

final class PostProcessEffectState {
   final MillisTimer timer = new MillisTimer();
   final FramebufferHandle b = new FramebufferHandle();
   final FramebufferHandle c = new FramebufferHandle();
   final PostProcessMask d = new PostProcessMask();
   private int e;
   private int f;

   boolean a(int paramInt, int paramInt2) {
      int localInt = Math.max(1, paramInt);
      int localInt2 = Math.max(1, paramInt2);
      if (this.e == localInt && this.f == localInt2) {
         return false;
      } else {
         this.e = localInt;
         this.f = localInt2;
         this.d.a(localInt, localInt2);
         this.b.a(localInt, localInt2);
         this.c.a(localInt, localInt2);
         return true;
      }
   }
}
