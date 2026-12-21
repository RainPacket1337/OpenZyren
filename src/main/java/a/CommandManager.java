package a;

import java.util.HashMap;
import java.util.Map;
import tech.naven.c.a.Subscribe;

public class CommandManager {
   public static final String COMMAND_PREFIX = ".";
   public final Map<String, Command> commands = new HashMap<>();

   public CommandManager() {
      try {
         this.initializeCommands();
      } catch (Exception caughtException) {
         throw new RuntimeException(caughtException);
      }

      NavenClient.getInstance().getEventBus().register(this);
   }

   private void initializeCommands() {
      this.registerCommand(new BindCommand());
      this.registerCommand(new ToggleCommand());
      this.registerCommand(new ConfigCommand());
      this.registerCommand(new LanguageCommand());
      this.registerCommand(new ProxyCommand());
   }

   private void registerCommand(Command paramCommand) {
      paramCommand.initializeCommand();
      this.commands.put(paramCommand.getName().toLowerCase(), paramCommand);

      for (String localString : paramCommand.getAliases()) {
         this.commands.put(localString.toLowerCase(), paramCommand);
      }
   }

   @Subscribe
   public void onChatSend(ChatSendEvent paramChatSendEvent) {
      if (paramChatSendEvent.getMessage().startsWith(".")) {
         paramChatSendEvent.setCancelled(true);
         String localString = paramChatSendEvent.getMessage().substring(".".length());
         String[] localStringArray = localString.split(" ");
         if (localStringArray.length < 1) {
            ChatMessages.a("Invalid command.");
            return;
         }

         String localString2 = localStringArray[0].toLowerCase();
         Command localCommand = this.commands.get(localString2);
         if (localCommand == null) {
            ChatMessages.a("Invalid command.");
            return;
         }

         String[] localStringArray2 = new String[localStringArray.length - 1];
         System.arraycopy(localStringArray, 1, localStringArray2, 0, localStringArray2.length);
         localCommand.execute(localStringArray2);
      }
   }
}
