package a;

final class AnimatedModuleEntry {
   final Module a;
   String b;
   String c;
   final AnimatedFloat animation = new AnimatedFloat(0.0F, 0.0F, 0.5F);

   AnimatedModuleEntry(Module paramModule) {
      this.a = paramModule;
   }
}
