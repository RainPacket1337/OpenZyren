package a;

import tech.naven.b.CommandInfo;

public abstract class Command {
   private String name;
   private String description;
   private String[] aliases;

   protected void initializeCommand() {
      if (this.getClass().isAnnotationPresent(CommandInfo.class)) {
         CommandInfo localCommandInfo = this.getClass().getAnnotation(CommandInfo.class);
         this.name = localCommandInfo.name();
         this.description = localCommandInfo.description();
         this.aliases = localCommandInfo.aliases();
      }
   }

   public abstract void execute(String[] paramStringArray);

   public abstract String[] complete(String[] paramStringArray);

   public Command(String paramString, String paramString2, String[] paramStringArray) {
      this.name = paramString;
      this.description = paramString2;
      this.aliases = paramStringArray;
   }

   public Command() {
   }

   public String getName() {
      return this.name;
   }

   public String getDescription() {
      return this.description;
   }

   public String[] getAliases() {
      return this.aliases;
   }
}
