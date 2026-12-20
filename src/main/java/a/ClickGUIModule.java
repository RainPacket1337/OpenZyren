package a;

import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "ClickGUI",
   d = ModuleCategory.RENDER,
   c = "The ClickGUI"
)
public class ClickGUIModule extends Module {
   el m = null;

   @Override
   protected void d() {
      super.d();
      this.b(344);
   }

   @Override
   public void e() {
      if (this.m == null) {
         this.m = new el();
      }

      b.setScreen(this.m);
      this.g();
   }
}
