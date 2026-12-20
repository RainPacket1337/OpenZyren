package a;

import net.minecraft.client.CameraType;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "ViewClip",
   c = "Allows you to see through blocks",
   d = ModuleCategory.RENDER
)
public class ViewClipModule extends Module {
   public cm__636d m = cI__6349.a(this, "Scale").b(0.5F).c(2.0F).a(1.0F).d(0.01F).a().d();
   public cl__636c o = cI__6349.a(this, "Animation").a(true).a().c();
   public cm__636d p = cI__6349.a(this, "Animation Speed").b(0.01F).c(0.5F).a(0.3F).d(0.01F).a(this::c).a().d();
   public bJ__624a q = new bJ__624a(100.0F);
   CameraType r;

   @b
   public void a(dz__647a var1) {
      if (this.r != b.options.getCameraType()) {
         this.r = b.options.getCameraType();
         if (this.r == CameraType.FIRST_PERSON || this.r == CameraType.THIRD_PERSON_BACK) {
            this.q.c = 0.0F;
         }
      }

      this.q.b = this.p.p();
      this.q.a(true);
   }

   private Boolean c() {
      return this.o.l();
   }
}
