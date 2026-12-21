package a;

import java.awt.FontFormatException;
import java.io.IOException;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.neoforged.neoforge.common.NeoForge;
import tech.naven.c.a.Subscribe;

public class NavenClient {
   public static final String a = "ccbulexNaven NextGen";
   public static final String b = "ccbulexNaven NextGen";
   public static final int c = -6935251;
   public static final int d = -5031366;
   public static final int e = -7700993;
   public static final int f = -15263977;
   public static final int g = -1876679644;
   private static NavenClient instance;
   private final EventBus eventBus;
   private final ClientEventHooks clientEventHooks;
   private final ValueManager valueManager;
   private final ComponentRegistry componentRegistry;
   private final RotationManager rotationManager;
   public final ModuleManager moduleManager;
   private final CommandManager commandManager;
   private final ConfigManager configManager;
   private final NotificationManager notificationManager;
   public static float r = 1.0F;
   public static int s = 0;
   public static Queue<Runnable> scheduledTasks = new ConcurrentLinkedQueue<>();

   private NavenClient() {
      System.out.println("Naven Init");
      instance = this;
      this.eventBus = new EventBus();

      try {
         FontRegistry.a();
      } catch (IOException caughtIOException) {
         throw new RuntimeException(caughtIOException);
      } catch (FontFormatException caughtFontFormatException) {
         throw new RuntimeException(caughtFontFormatException);
      }

      this.clientEventHooks = new ClientEventHooks();
      this.valueManager = new ValueManager();
      this.componentRegistry = new ComponentRegistry();
      this.moduleManager = new ModuleManager();
      this.rotationManager = new RotationManager();
      this.commandManager = new CommandManager();
      this.configManager = new ConfigManager();
      this.notificationManager = new NotificationManager();
      this.configManager.a();
      this.moduleManager.getModule(ClickGUIModule.class).setEnabled(false);
      this.eventBus.register(getInstance());
      this.eventBus.register(this.clientEventHooks);
      this.eventBus.register(new RotationManager());
      this.eventBus.register(new PacketMonitor());
      this.eventBus.register(new ScoreboardHealthTracker());
      this.eventBus.register(new SharedItemTracker());
      this.eventBus.register(new EventBridge());
      NeoForge.EVENT_BUS.register(this.clientEventHooks);
   }

   public static void initialize() {
      try {
         new NavenClient();
      } catch (Exception caughtException) {
         System.err.println("Failed to load client");
         caughtException.printStackTrace(System.err);
      }
   }

   @Subscribe
   public void onShutdown(ShutdownEvent paramShutdownEvent) {
      this.configManager.d();
      ClientFileLogger.a();
   }

   @Subscribe(0)
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
      if (paramClientTickEvent.getPhase() == EventPhase.PRE) {
         TickCounter.a();
      }
   }

   public static NavenClient getInstance() {
      return instance;
   }

   public EventBus getEventBus() {
      return this.eventBus;
   }

   public ClientEventHooks getClientEventHooks() {
      return this.clientEventHooks;
   }

   public ValueManager getValueManager() {
      return this.valueManager;
   }

   public ComponentRegistry getComponentRegistry() {
      return this.componentRegistry;
   }

   public RotationManager getRotationManager() {
      return this.rotationManager;
   }

   public ModuleManager getModuleManager() {
      return this.moduleManager;
   }

   public CommandManager getCommandManager() {
      return this.commandManager;
   }

   public ConfigManager getConfigManager() {
      return this.configManager;
   }

   public NotificationManager getNotificationManager() {
      return this.notificationManager;
   }
}
