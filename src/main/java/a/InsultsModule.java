package a;

import java.util.Random;
import net.minecraft.world.entity.player.Player;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "Insults",
   description = "Insult players after you kill them",
   category = ModuleCategory.MISC
)
public class InsultsModule extends Module {
   private static final String[] m = new String[]{
      "Wow! My combo is Rise'n!",
      "Why would someone as bad as you not use Rise 6.0?",
      "Here's your ticket to spectator from Rise 6.0!",
      "I see you're a pay to lose player, huh?",
      "Do you need some PvP advice? Well Rise 6.0 is all you need.",
      "Hey! Wise up, don't waste another day without Rise.",
      "You didn't even stand a chance against Rise.",
      "We regret to inform you that your free trial of life has unfortunately expired.",
      "RISE against other cheaters by getting Rise!",
      "You can pay for that loss by getting Rise.",
      "Remember to use hand sanitizer to get rid of bacteria like you!",
      "Hey, try not to drown in your own salt.",
      "Having problems with forgetting to left click? Rise 6.0 can fix it!",
      "Come on, is that all you have against Rise 6.0?",
      "Rise up today by getting Rise 6.0!",
      "Get Rise, you need it.",
      "how about you rise up to heaven by ending it",
      "Did you know Watchdog has banned 6346 players in the last 7 days."
   };
   private static final String[] o = new String[]{
      "Missed %s due to correction",
      "Missed %s due to spread",
      "Missed %s due to prediction error",
      "Missed %s due to invalid backtrack",
      "Missed %s due to ?",
      "Shot at head, and missed head, but hit anyways because of spread (lol)",
      "Missed %s due to resolver"
   };
   public final ModeValue settingMode = ValueBuilder.create(this, "Mode").modes("Default", "Watchdog", "WhatsApp", "CSGO", "NerdyAss").defaultValue(0).build().asMode();
   public final StringValue settingPrefix = ValueBuilder.create(this, "Prefix").defaultValue("").build().asString();
   public final FloatValue settingDelay = ValueBuilder.create(this, "Delay").defaultValue(0.0F).minimum(0.0F).maximum(50.0F).increment(1.0F).build().asFloat();
   public final BooleanValue settingRandomizer = ValueBuilder.create(this, "Randomizer").defaultValue(false).build().asBoolean();
   private final Random random = new Random();
   private Player u;
   private int v;

   public InsultsModule() {
      this.settingPrefix.setValue("");
   }

   @Override
   public void onEnable() {
      this.u = null;
      this.v = 0;
   }

   @Override
   public void onDisable() {
      this.u = null;
      this.v = 0;
   }

   @Subscribe
   public void onAttackEntity(AttackEntityEvent paramAttackEntityEvent) {
      if (paramAttackEntityEvent.getPhase() == EventPhase.PRE && minecraft.player != null) {
         if (paramAttackEntityEvent.getEntity() instanceof Player localPlayer && localPlayer != minecraft.player) {
            this.u = localPlayer;
            this.v = 0;
         }
      }
   }

   @Subscribe
   public void onWorldChange(WorldChangeEvent paramWorldChangeEvent) {
      this.u = null;
      this.v = 0;
   }

   @Subscribe
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
      if (paramClientTickEvent.getPhase() == EventPhase.PRE && minecraft.player != null && minecraft.level != null) {
         if (this.u != null) {
            boolean localBoolean = !this.u.isAlive() || this.u.isDeadOrDying() || !minecraft.level.players().contains(this.u);
            if (localBoolean) {
               if ((double)((float)this.v) >= (double)this.settingDelay.getValue() + this.random.nextDouble() * 2.0) {
                  String localString = this.d(this.u.getScoreboardName());
                  if (localString != null && !localString.isEmpty()) {
                     minecraft.player.connection.sendChat(localString);
                  }

                  this.u = null;
               }

               this.v++;
            }
         }
      }
   }

   private String d(String paramString) {
      String localString;
      if (this.settingMode.isMode("Watchdog")) {
         localString = "[STAFF] [WATCHDOG] %s reeled in.";
      } else if (this.settingMode.isMode("WhatsApp")) {
         localString = "Add me on WhatsApp ";
      } else if (this.settingMode.isMode("CSGO")) {
         localString = o[this.random.nextInt(o.length)];
      } else if (this.settingMode.isMode("NerdyAss")) {
         localString = "LOL %s GOT SNIPED BY NERDYASS ON YOUTUBE";
      } else {
         localString = m[this.random.nextInt(m.length)];
      }

      String localString2 = String.format(localString, paramString);
      String localString3 = this.settingPrefix.getValue();
      if (localString3 != null && !localString3.isEmpty()) {
         localString2 = localString3 + " " + localString2;
      }

      if (this.settingRandomizer.getValue()) {
         localString2 = localString2 + " " + this.c(10);
      }

      return localString2;
   }

   private String c(int paramInt) {
      StringBuilder localStringBuilder = new StringBuilder();

      for (int index = 0; index < paramInt; index++) {
         localStringBuilder.append((char)(97 + this.random.nextInt(26)));
      }

      return localStringBuilder.toString();
   }
}
