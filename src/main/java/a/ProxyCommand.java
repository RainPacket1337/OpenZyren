package a;

import tech.naven.b.CommandInfo;

@CommandInfo(
   name = "proxy",
   description = "Set client proxy",
   aliases = {"prox"}
)
public class ProxyCommand extends Command {
   @Override
   public void execute(String[] paramStringArray) {
      if (paramStringArray.length == 0) {
         if (ProxyConfig.e == null) {
            ChatMessages.a("No proxy set.");
         } else {
            ChatMessages.a("Current Proxy: " + ProxyConfig.e + ":" + ProxyConfig.f);
         }
      } else if (paramStringArray.length == 1) {
         if (paramStringArray[0].equals("cancel")) {
            ProxyConfig.e = null;
            ProxyConfig.f = 0;
            ChatMessages.a("Proxy cancelled.");
         } else {
            try {
               String[] localStringArray = paramStringArray[0].split(":");
               ProxyConfig.e = localStringArray[0];
               ProxyConfig.f = Integer.parseInt(localStringArray[1]);
            } catch (Exception caughtException) {
               ChatMessages.a("Invalid proxy.");
            }
         }
      }
   }

   @Override
   public String[] complete(String[] paramStringArray) {
      return new String[0];
   }
}
