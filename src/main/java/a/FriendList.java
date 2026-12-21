package a;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class FriendList {
   private static final List<String> a = new CopyOnWriteArrayList<>();

   public static boolean a(Entity paramEntity) {
      return !(paramEntity instanceof Player) ? false : a.contains(paramEntity.getName().getString());
   }

   public static boolean a(String paramString) {
      return a.contains(paramString);
   }

   public static void a(Player paramPlayer) {
      a.add(paramPlayer.getName().getString());
   }

   public static void b(String paramString) {
      a.add(paramString);
   }

   public static void b(Player paramPlayer) {
      a.remove(paramPlayer.getName().getString());
   }

   public static List<String> a() {
      return a;
   }
}
