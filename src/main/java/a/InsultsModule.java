package a;

import java.util.Random;
import net.minecraft.world.entity.player.Player;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "Insults",
   c = "Insult players after you kill them",
   d = ModuleCategory.MISC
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
   public final ck__636b p = cI__6349.a(this, "Mode").a("Default", "Watchdog", "WhatsApp", "CSGO", "NerdyAss").a(0).a().f();
   public final cj__636a q = cI__6349.a(this, "Prefix").a("").a().e();
   public final cm__636d r = cI__6349.a(this, "Delay").a(0.0F).b(0.0F).c(50.0F).d(1.0F).a().d();
   public final cl__636c s = cI__6349.a(this, "Randomizer").a(false).a().c();
   private final Random t = new Random();
   private Player u;
   private int v;

   public InsultsModule() {
      this.q.b("");
   }

   @Override
   public void e() {
      this.u = null;
      this.v = 0;
   }

   @Override
   public void f() {
      this.u = null;
      this.v = 0;
   }

   @b
   public void a(W__57 var1) {
      if (var1.e() == n__6e.PRE && b.player != null) {
         if (var1.c() instanceof Player var3 && var3 != b.player) {
            this.u = var3;
            this.v = 0;
         }
      }
   }

   @b
   public void a(df__6466 var1) {
      this.u = null;
      this.v = 0;
   }

   @b
   public void a(dQ__6451 var1) {
      if (var1.a() == n__6e.PRE && b.player != null && b.level != null) {
         if (this.u != null) {
            boolean var2 = !this.u.isAlive() || this.u.isDeadOrDying() || !b.level.players().contains(this.u);
            if (var2) {
               if ((double)((float)this.v) >= (double)this.r.p() + this.t.nextDouble() * 2.0) {
                  String var3 = this.d(this.u.getScoreboardName());
                  if (var3 != null && !var3.isEmpty()) {
                     b.player.connection.sendChat(var3);
                  }

                  this.u = null;
               }

               this.v++;
            }
         }
      }
   }

   private String d(String var1) {
      String var2;
      if (this.p.b("Watchdog")) {
         var2 = "[STAFF] [WATCHDOG] %s reeled in.";
      } else if (this.p.b("WhatsApp")) {
         var2 = "Add me on WhatsApp ";
      } else if (this.p.b("CSGO")) {
         var2 = o[this.t.nextInt(o.length)];
      } else if (this.p.b("NerdyAss")) {
         var2 = "LOL %s GOT SNIPED BY NERDYASS ON YOUTUBE";
      } else {
         var2 = m[this.t.nextInt(m.length)];
      }

      String var3 = String.format(var2, var1);
      String var4 = this.q.m();
      if (var4 != null && !var4.isEmpty()) {
         var3 = var4 + " " + var3;
      }

      if (this.s.l()) {
         var3 = var3 + " " + this.c(10);
      }

      return var3;
   }

   private String c(int var1) {
      StringBuilder var2 = new StringBuilder();

      for (int var3 = 0; var3 < var1; var3++) {
         var2.append((char)(97 + this.t.nextInt(26)));
      }

      return var2.toString();
   }
}
