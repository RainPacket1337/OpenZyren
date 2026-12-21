package a;

import tech.naven.b.CommandInfo;

@CommandInfo(
   name = "toggle",
   description = "Toggle a module",
   aliases = {"t"}
)
public class ToggleCommand extends Command {
   @Override
   public void execute(String[] paramStringArray) {
      if (paramStringArray.length == 1) {
         String localString = paramStringArray[0];

         try {
            Module localModule = NavenClient.getInstance().getModuleManager().getModule(localString);
            if (localModule != null) {
               localModule.toggle();
            } else {
               ChatMessages.a("Invalid module.");
            }
         } catch (ModuleNotFoundException caughtModuleNotFoundException) {
            ChatMessages.a("Invalid module.");
         }
      }
   }

   @Override
   public String[] complete(String[] paramStringArray) {
      return NavenClient.getInstance().getModuleManager().getModules().stream().map(Module::getName).filter(value -> ToggleCommand.a(paramStringArray, value)).toArray(ToggleCommand::a);
   }

   private static String[] a(int paramInt) {
      return new String[paramInt];
   }

   private static boolean a(String[] paramStringArray, String paramString) {
      return paramString.toLowerCase().startsWith(paramStringArray.length == 0 ? "" : paramStringArray[0].toLowerCase());
   }
}

