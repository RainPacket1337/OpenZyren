package a;

import net.minecraft.ChatFormatting;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.scores.PlayerTeam;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "Teams",
   c = "Prevent attack teammates",
   d = ModuleCategory.MISC
)
public class TeamsModule extends Module {
   private static final ChatFormatting[] m = new ChatFormatting[]{
      null,
      ChatFormatting.BLACK,
      ChatFormatting.DARK_BLUE,
      ChatFormatting.DARK_GREEN,
      ChatFormatting.DARK_AQUA,
      ChatFormatting.DARK_RED,
      ChatFormatting.DARK_PURPLE,
      ChatFormatting.GOLD,
      ChatFormatting.GRAY,
      ChatFormatting.DARK_GRAY,
      ChatFormatting.BLUE,
      ChatFormatting.GREEN,
      ChatFormatting.AQUA,
      ChatFormatting.RED,
      ChatFormatting.LIGHT_PURPLE,
      ChatFormatting.YELLOW,
      ChatFormatting.WHITE
   };
   private static final String[] o = new String[]{
      "Auto (Own Team)",
      "Black",
      "Dark Blue",
      "Dark Green",
      "Dark Aqua",
      "Dark Red",
      "Dark Purple",
      "Gold",
      "Gray",
      "Dark Gray",
      "Blue",
      "Green",
      "Aqua",
      "Red",
      "Light Purple",
      "Yellow",
      "White"
   };
   public static TeamsModule p;
   public ck__636b q = cI__6349.a(this, "Mode").a(0).a("Scoreboard", "Color").a().f();
   public ck__636b r = cI__6349.a(this, "Color").a(this::c).a(0).a(o).a().f();

   public TeamsModule() {
      p = this;
   }

   public static boolean a(Entity var0) {
      if (!NavenClient.b().h().a(TeamsModule.class).m()) {
         return false;
      } else {
         if (var0 instanceof Player var1 && var1 != b.player) {
            PlayerTeam var2 = b(var1);
            PlayerTeam var3 = b(b.player);
            if (p.q.b("Color")) {
               if (var2 == null) {
                  return false;
               }

               ChatFormatting var4 = m[p.r.n()];
               ChatFormatting var5 = var2.getColor();
               if (var4 != null) {
                  return var5 == var4;
               }

               if (var3 == null) {
                  return false;
               }

               if (var3.getName().equals(var2.getName())) {
                  return true;
               }

               ChatFormatting var6 = var3.getColor();
               return var6 != null && var6 != ChatFormatting.RESET && var5 == var6;
            }

            return var2 != null && var3 != null && var2.getName().equals(var3.getName());
         }

         return false;
      }
   }

   private static PlayerTeam b(Entity var0) {
      return b.level == null ? null : b.level.getScoreboard().getPlayersTeam(var0.getScoreboardName());
   }

   public static String c(Entity var0) {
      PlayerTeam var1 = b(var0);
      return var1 == null ? null : var1.getName();
   }

   private Boolean c() {
      return this.q.b("Color");
   }
}
