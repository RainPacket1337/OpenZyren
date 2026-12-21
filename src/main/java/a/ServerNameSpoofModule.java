package a;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "ServerNameSpoof",
   description = "Spoof the server name",
   category = ModuleCategory.RENDER
)
public class ServerNameSpoofModule extends Module {
   public static final String m = "布吉岛";
   private static final String o = "§d§l吉吉岛";
   private static final String p = "吉吉岛";

   @Override
   public void onEnable() {
      TextReplacementUtils.b("布吉岛", "吉吉岛", "§d§l吉吉岛");
   }

   @Override
   public void onDisable() {
      TextReplacementUtils.b(null, null, null);
   }

   @Subscribe
   public void onScoreboardText(ScoreboardTextEvent paramScoreboardTextEvent) {
      String localString = paramScoreboardTextEvent.getText().getString();
      if (localString.contains("布吉岛")) {
         MutableComponent localMutableComponent = Component.literal("§d§l吉吉岛");
         localMutableComponent.setStyle(paramScoreboardTextEvent.getText().getStyle());
         paramScoreboardTextEvent.setText(localMutableComponent);
      }
   }

   @Subscribe
   public void onTabListText(TabListTextEvent paramTabListTextEvent) {
      String localString = paramTabListTextEvent.getText().getString();
      if (localString.contains("布吉岛")) {
         if (paramTabListTextEvent.getPhase() == EventPhase.HEADER) {
            paramTabListTextEvent.setText(Component.literal("§d§l吉吉岛"));
         } else if (paramTabListTextEvent.getPhase() == EventPhase.FOOTER) {
            paramTabListTextEvent.setText(Component.literal(""));
         }
      }
   }
}
