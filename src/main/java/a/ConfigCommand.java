package a;

import java.io.IOException;
import tech.naven.b.CommandInfo;

@CommandInfo(
   name = "config",
   description = "Open client config folder.",
   aliases = {"conf"}
)
public class ConfigCommand extends Command {
   @Override
   public void execute(String[] paramStringArray) {
      try {
         Runtime.getRuntime().exec("explorer " + ConfigManager.d.getAbsolutePath());
      } catch (IOException caughtIOException) {
      }
   }

   @Override
   public String[] complete(String[] paramStringArray) {
      return new String[0];
   }
}
