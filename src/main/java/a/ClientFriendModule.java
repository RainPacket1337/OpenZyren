package a;

import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "ClientFriend",
   c = "Treat other users as friend!",
   d = ModuleCategory.MISC
)
public class ClientFriendModule extends Module {
   public static c_ m = new c_();

   @Override
   public void f() {
      m.a();
      dE__6445 var1 = new dE__6445(f__66.INFO, "You can attack other players after 15 seconds.", 15000L);
      NavenClient.b().k().a(var1);
   }
}
