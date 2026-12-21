package a;

import net.minecraft.ChatFormatting;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.scores.PlayerTeam;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "Teams",
   description = "Prevent attack teammates",
   category = ModuleCategory.MISC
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
   public ModeValue settingMode = ValueBuilder.create(this, "Mode").defaultValue(0).modes("Scoreboard", "Color").build().asMode();
   public ModeValue settingColor = ValueBuilder.create(this, "Color").visibleWhen(this::c).defaultValue(0).modes(o).build().asMode();

   public TeamsModule() {
      p = this;
   }

   public static boolean a(Entity paramEntity) {
      if (!NavenClient.getInstance().getModuleManager().getModule(TeamsModule.class).isEnabled()) {
         return false;
      } else {
         if (paramEntity instanceof Player localPlayer && localPlayer != minecraft.player) {
            PlayerTeam localPlayerTeam = b(localPlayer);
            PlayerTeam localPlayerTeam2 = b(minecraft.player);
            if (p.settingMode.isMode("Color")) {
               if (localPlayerTeam == null) {
                  return false;
               }

               ChatFormatting localChatFormatting = m[p.settingColor.getSelectedIndex()];
               ChatFormatting localChatFormatting2 = localPlayerTeam.getColor();
               if (localChatFormatting != null) {
                  return localChatFormatting2 == localChatFormatting;
               }

               if (localPlayerTeam2 == null) {
                  return false;
               }

               if (localPlayerTeam2.getName().equals(localPlayerTeam.getName())) {
                  return true;
               }

               ChatFormatting localChatFormatting3 = localPlayerTeam2.getColor();
               return localChatFormatting3 != null && localChatFormatting3 != ChatFormatting.RESET && localChatFormatting2 == localChatFormatting3;
            }

            return localPlayerTeam != null && localPlayerTeam2 != null && localPlayerTeam.getName().equals(localPlayerTeam2.getName());
         }

         return false;
      }
   }

   private static PlayerTeam b(Entity paramEntity) {
      return minecraft.level == null ? null : minecraft.level.getScoreboard().getPlayersTeam(paramEntity.getScoreboardName());
   }

   public static String c(Entity paramEntity) {
      PlayerTeam localPlayerTeam = b(paramEntity);
      return localPlayerTeam == null ? null : localPlayerTeam.getName();
   }

   private Boolean c() {
      return this.settingMode.isMode("Color");
   }
}
