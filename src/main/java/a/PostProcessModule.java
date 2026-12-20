package a;

import com.mojang.blaze3d.vertex.PoseStack;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "PostProcess",
   c = "Post process effects",
   d = ModuleCategory.RENDER
)
public class PostProcessModule extends Module {
   private static final boolean m = false;
   private final cl__636c o = cI__6349.a(this, "Blur").a(true).a().c();
   private final cm__636d p = cI__6349.a(this, "Blur FPS").a(this.o::l).d(1.0F).a(90.0F).b(15.0F).c(120.0F).a().d();
   private final cm__636d q = cI__6349.a(this, "Blur Strength").a(this.o::l).a(2.0F).b(0.0F).c(19.0F).d(1.0F).a().d();
   private final cl__636c r = cI__6349.a(this, "Bloom").a(true).a().c();
   private final cm__636d s = cI__6349.a(this, "Bloom FPS").a(this.r::l).d(1.0F).a(90.0F).b(15.0F).c(120.0F).a().d();

   public void a(PoseStack var1) {
      if (c()) {
         if (this.o.l()) {
            bZ__625a.a(var1, this.p.p(), (int)this.q.p());
         }

         if (this.r.l()) {
         }
      }
   }

   private static boolean c() {
      ModuleManager var0 = NavenClient.b().h();
      return a(var0, HUDModule.class)
         || a(var0, ItemTagsModule.class)
         || a(var0, NameTagsModule.class)
         || a(var0, EffectDisplayModule.class)
         || a(var0, KillAuraModule.class);
   }

   private static boolean a(ModuleManager var0, Class<? extends Module> var1) {
      Module var2 = var0.a(var1);
      return var2 != null && var2.m();
   }
}
