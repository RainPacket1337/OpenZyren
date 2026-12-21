package a;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.InputConstants.Key;
import tech.naven.b.CommandInfo;

@CommandInfo(
   name = "bind",
   description = "Bind a command to a key",
   aliases = {"b"}
)
public class BindCommand extends Command {
   @Override
   public void execute(String[] paramStringArray) {
      if (paramStringArray.length == 1) {
         String localString = paramStringArray[0];

         try {
            Module localModule = NavenClient.getInstance().getModuleManager().getModule(localString);
            if (localModule != null) {
               ChatMessages.a("Press a key to bind " + localString + " to.");
               NavenClient.getInstance().getEventBus().register(new PendingKeyBinding(this, localModule, localString));
            } else {
               ChatMessages.a("Invalid module.");
            }
         } catch (ModuleNotFoundException caughtModuleNotFoundException) {
            ChatMessages.a("Invalid module.");
         }
      } else if (paramStringArray.length == 2) {
         String localString2 = paramStringArray[0];
         String localString3 = paramStringArray[1];

         try {
            Module localModule2 = NavenClient.getInstance().getModuleManager().getModule(localString2);
            if (localModule2 != null) {
               if (localString3.equalsIgnoreCase("none")) {
                  localModule2.setMouseBind(InputConstants.UNKNOWN.getValue());
                  ChatMessages.a("Unbound " + localString2 + ".");
                  NavenClient.getInstance().getConfigManager().d();
               } else {
                  Key localKey = InputConstants.getKey("key.keyboard." + localString3.toLowerCase());
                  if (localKey != InputConstants.UNKNOWN) {
                     localModule2.setMouseBind(localKey.getValue());
                     ChatMessages.a("Bound " + localString2 + " to " + localString3.toUpperCase() + ".");
                     NavenClient.getInstance().getConfigManager().d();
                  } else {
                     ChatMessages.a("Invalid key.");
                  }
               }
            } else {
               ChatMessages.a("Invalid module.");
            }
         } catch (ModuleNotFoundException caughtModuleNotFoundException2) {
            ChatMessages.a("Invalid module.");
         }
      } else {
         ChatMessages.a("Usage: .bind <module> [key]");
      }
   }

   @Override
   public String[] complete(String[] paramStringArray) {
      return NavenClient.getInstance().getModuleManager().getModules().stream().map(Module::getName).filter(value -> BindCommand.a(paramStringArray, value)).toArray(BindCommand::a);
   }

   private static String[] a(int paramInt) {
      return new String[paramInt];
   }

   private static boolean a(String[] paramStringArray, String paramString) {
      return paramString.toLowerCase().startsWith(paramStringArray.length == 0 ? "" : paramStringArray[0].toLowerCase());
   }
}

