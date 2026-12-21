package a;

import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "Island",
   description = "Zyren style dynamic island",
   category = ModuleCategory.RENDER
)
public class IslandModule extends Module {
   public FloatValue settingXOffset = ValueBuilder.create(this, "X Offset").defaultValue(0.0F).increment(1.0F).minimum(-10000.0F).maximum(10000.0F).build().asFloat();
   public FloatValue settingYOffset = ValueBuilder.create(this, "Y Offset").defaultValue(0.0F).increment(1.0F).minimum(-10000.0F).maximum(10000.0F).build().asFloat();
   private final IslandHud p = new IslandHud();

   public IslandModule() {
      this.p.b(new ModuleToggleWidget());
      this.p.b(new ScaffoldWidget());
      this.p.b(new TextNotificationWidget());
      this.p.b(new ChestStealerWidget());
      this.p.b(new PlayerListWidget());
   }

   @Subscribe
   public void onRenderHud(RenderHudEvent paramRenderHudEvent) {
      this.p.b(paramRenderHudEvent.getGuiGraphics());
   }

   @Subscribe
   public void onPostProcessMask(PostProcessMaskEvent paramPostProcessMaskEvent) {
      if (paramPostProcessMaskEvent.getPhase() == EventPhase.BLUR) {
         this.p.b(paramPostProcessMaskEvent.getPoseStack());
      }
   }

   @Override
   public void onEnable() {
      this.p.b();
   }

   @Override
   public void onDisable() {
      this.p.b();
   }

   public static IslandModule c() {
      try {
         return (IslandModule)NavenClient.getInstance().getModuleManager().getModule(IslandModule.class);
      } catch (Throwable caughtThrowable) {
         return null;
      }
   }
}
