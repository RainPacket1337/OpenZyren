package a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import tech.naven.c.a.b;

public class ModuleManager {
   private static final Logger a = LogManager.getLogger(ModuleManager.class);
   private final List<Module> b = new ArrayList<>();
   private final Map<Class<? extends Module>, Module> c = new HashMap<>();
   private final Map<String, Module> d = new HashMap<>();

   public ModuleManager() {
      try {
         this.b();
         this.b.sort((var0, var1) -> var0.b().compareToIgnoreCase(var1.b()));
      } catch (Exception var2) {
         a.error("Failed to initialize modules", var2);
         throw new RuntimeException(var2);
      }

      NavenClient.b().c().a(this);
   }

   private void b() {
      this.a(
         new KillAuraModule(),
         new ModuleListModule_af__6166(),
         new CriticalModule(),
         new AntiArrowModule(),
         new AutoThrowModule(),
         new MidPearlModule(),
         new AnimationsModule(),
         new PearlPredictionModule(),
         new GhostHandModule(),
         new HUDModule(),
         new IslandModule(),
         new ModuleListModule(),
         new VelocityModule(),
         new NameTagsModule(),
         new ChestStealerModule(),
         new InventoryManagerModule(),
         new ScaffoldModule(),
         new ScaffoldSpeedLimiterModule(),
         new AntiBotsModule(),
         new SprintModule(),
         new ChestESPModule(),
         new ClickGUIModule(),
         new TeamsModule(),
         new GlowModule(),
         new EffectTagsModule(),
         new AutoMLGModule(),
         new ClientFriendModule(),
         new NoJumpDelayModule(),
         new FastPlaceModule(),
         new AntiFireballModule(),
         new StuckModule(),
         new ServerNameSpoofModule(),
         new AutoToolsModule(),
         new ViewClipModule(),
         new DisablerModule(),
         new ProjectilesModule(),
         new TimeChangerModule(),
         new FullBrightModule(),
         new NameProtectModule(),
         new NoHurtCamModule(),
         new AntiBlindnessModule(),
         new AntiNauseaModule(),
         new ScoreboardModule(),
         new CompassModule(),
         new InsultsModule(),
         new KillSayModule(),
         new BlinkModule(),
         new FastWebModule(),
         new PostProcessModule(),
         new CrystalAuraModule(),
         new EffectDisplayModule(),
         new NoRenderModule(),
         new ItemTagsModule(),
         new SafeWalkModule(),
         new EagleModule(),
         new MotionBlurModule(),
         new HelperModule(),
         new LongJumpModule(),
         new LegitKeepSprintModule()
      );
   }

   private void a(Module... var1) {
      for (Module var5 : var1) {
         this.a(var5);
      }
   }

   private void a(Module var1) {
      var1.d();
      this.b.add(var1);
      this.c.put((Class<? extends Module>)var1.getClass(), var1);
      this.d.put(var1.b().toLowerCase(), var1);
   }

   public List<Module> a(ModuleCategory var1) {
      ArrayList var2 = new ArrayList();

      for (Module var4 : this.b) {
         if (var4.l() == var1) {
            var2.add(var4);
         }
      }

      return var2;
   }

   public Module a(Class<? extends Module> var1) {
      Module var2 = this.c.get(var1);
      if (var2 == null) {
         throw new eb();
      } else {
         return var2;
      }
   }

   public Module a(String var1) {
      Module var2 = this.d.get(var1.toLowerCase());
      if (var2 == null) {
         throw new eb();
      } else {
         return var2;
      }
   }

   @b
   public void a(O__4f var1) {
      if (var1.e() && !var1.b() && Minecraft.getInstance().screen == null) {
         for (Module var3 : this.b) {
            if (var3.o() == var1.c()) {
               var3.g();
            }
         }
      }
   }

   @b
   public void a(D__44 var1) {
      if (!var1.b() && (var1.a() == 3 || var1.a() == 4)) {
         for (Module var3 : this.b) {
            if (var3.o() == -var1.a()) {
               var3.g();
            }
         }
      }
   }

   public List<Module> c() {
      return this.b;
   }
}
