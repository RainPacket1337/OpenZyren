package a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import tech.naven.c.a.Subscribe;

public class ModuleManager {
   private static final Logger logger = LogManager.getLogger(ModuleManager.class);
   private final List<Module> modules = new ArrayList<>();
   private final Map<Class<? extends Module>, Module> modulesByClass = new HashMap<>();
   private final Map<String, Module> modulesByName = new HashMap<>();

   public ModuleManager() {
      try {
         this.initializeModules();
         this.modules.sort((paramModule, paramModule2) -> paramModule.getName().compareToIgnoreCase(paramModule2.getName()));
      } catch (Exception caughtException) {
         logger.error("Failed to initialize modules", caughtException);
         throw new RuntimeException(caughtException);
      }

      NavenClient.getInstance().getEventBus().register(this);
   }

   private void initializeModules() {
      this.registerModules(
         new KillAuraModule(),
         new AlternateModuleListModule(),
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

   private void registerModules(Module... paramModuleArray) {
      for (Module localModule : paramModuleArray) {
         this.registerModule(localModule);
      }
   }

   private void registerModule(Module paramModule) {
      paramModule.initializeModule();
      this.modules.add(paramModule);
      this.modulesByClass.put((Class<? extends Module>)paramModule.getClass(), paramModule);
      this.modulesByName.put(paramModule.getName().toLowerCase(), paramModule);
   }

   public List<Module> getModulesByCategory(ModuleCategory paramModuleCategory) {
      ArrayList localArrayList = new ArrayList();

      for (Module localModule : this.modules) {
         if (localModule.getCategory() == paramModuleCategory) {
            localArrayList.add(localModule);
         }
      }

      return localArrayList;
   }

   public Module getModule(Class<? extends Module> paramClass) {
      Module localModule = this.modulesByClass.get(paramClass);
      if (localModule == null) {
         throw new ModuleNotFoundException();
      } else {
         return localModule;
      }
   }

   public Module getModule(String paramString) {
      Module localModule = this.modulesByName.get(paramString.toLowerCase());
      if (localModule == null) {
         throw new ModuleNotFoundException();
      } else {
         return localModule;
      }
   }

   @Subscribe
   public void onClientKey(ClientKeyEvent paramClientKeyEvent) {
      if (paramClientKeyEvent.isPressed() && !paramClientKeyEvent.isCancelled() && Minecraft.getInstance().screen == null) {
         for (Module localModule : this.modules) {
            if (localModule.getMouseBind() == paramClientKeyEvent.getKeyCode()) {
               localModule.toggle();
            }
         }
      }
   }

   @Subscribe
   public void onMouseClick(MouseClickEvent paramMouseClickEvent) {
      if (!paramMouseClickEvent.isReleased() && (paramMouseClickEvent.getKeyCode() == 3 || paramMouseClickEvent.getKeyCode() == 4)) {
         for (Module localModule : this.modules) {
            if (localModule.getMouseBind() == -paramMouseClickEvent.getKeyCode()) {
               localModule.toggle();
            }
         }
      }
   }

   public List<Module> getModules() {
      return this.modules;
   }
}
