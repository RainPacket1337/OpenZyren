package a;

import tech.naven.b.CommandInfo;

@CommandInfo(
   name = "language",
   description = "Open language gui.",
   aliases = {"lang"}
)
public class LanguageCommand extends Command {
   @Override
   public void execute(String[] paramStringArray) {
      NavenClient.getInstance().getEventBus().register(new LanguageScreenOpener(this));
   }

   @Override
   public String[] complete(String[] paramStringArray) {
      return new String[0];
   }
}
