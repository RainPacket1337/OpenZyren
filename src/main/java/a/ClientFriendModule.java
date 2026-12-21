package a;

import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "ClientFriend",
   description = "Treat other users as friend!",
   category = ModuleCategory.MISC
)
public class ClientFriendModule extends Module {
   public static MillisTimer timer = new MillisTimer();

   @Override
   public void onDisable() {
      timer.a();
      Notification localNotification = new Notification(NotificationLevel.INFO, "You can attack other players after 15 seconds.", 15000L);
      NavenClient.getInstance().getNotificationManager().a(localNotification);
   }
}
