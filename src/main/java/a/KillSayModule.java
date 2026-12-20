package a;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "KillSay",
   c = "Automatic send message when you killed someone!",
   d = ModuleCategory.MISC
)
public class KillSayModule extends Module {
   public static final String[] m = new String[]{
      "一破，卧龙出山，您已被ccbulexNaven NextGen客户端击毙",
      "双连，一战成名，您已被ccbulexNaven NextGen客户端击毙",
      "三连，举世皆惊，您已被ccbulexNaven NextGen客户端击毙",
      "四连，天下无敌，您已被ccbulexNaven NextGen客户端击毙",
      "五连，诛天灭地，您已被ccbulexNaven NextGen客户端击毙"
   };
   Queue<x__78> o = new ConcurrentLinkedQueue<>();
   cm__636d p = cI__6349.a(this, "Delay").a(6000.0F).d(100.0F).b(0.0F).c(15000.0F).a().d();
   cm__636d q = cI__6349.a(this, "Send Delay").a(3.0F).d(0.5F).b(0.0F).c(10.0F).a().d();
   ck__636b r = cI__6349.a(this, "Prefix").a(0).a("None", "@", "!", "/shout ").a().f();
   public cl__636c s = cI__6349.a(this, "一破 卧龙出山").a(true).a().c();
   public cl__636c t = cI__6349.a(this, "双连 一战成名").a(true).a().c();
   public cl__636c u = cI__6349.a(this, "三连 举世皆惊").a(true).a().c();
   public cl__636c v = cI__6349.a(this, "四连 天下无敌").a(true).a().c();
   public cl__636c w = cI__6349.a(this, "五连 诛天灭地").a(true).a().c();
   private final List<cl__636c> x = new ArrayList<>();
   public static Set<String> y = new CopyOnWriteArraySet<>();
   private final c_ z = new c_();
   Random A = new Random();

   public KillSayModule() {
      this.x.add(this.s);
      this.x.add(this.t);
      this.x.add(this.u);
      this.x.add(this.v);
      this.x.add(this.w);
   }

   @b
   public void a(df__6466 var1) {
      y.clear();
   }

   @b
   public void a(W__57 var1) {
      if (var1.e() == n__6e.PRE && b.player != null) {
         Entity var2 = var1.c();
         if (var2 instanceof Player && var2 != b.player) {
            y.add(var2.getScoreboardName());
         }
      }
   }

   private void d(String var1) {
      ArrayList var2 = new ArrayList();

      for (int var3 = 0; var3 < this.x.size(); var3++) {
         if (this.x.get(var3).l()) {
            var2.add(m[var3]);
         }
      }

      if (!var2.isEmpty()) {
         String var6 = this.r.b("None") ? "" : this.r.a();
         String var4 = var1 != null && !var1.isEmpty() && this.r.b("@") ? var1 : "";
         String var5 = (String)var2.get(this.A.nextInt(var2.size()));
         this.o.offer(new x__78(var4 + var6 + var5, System.currentTimeMillis() + (long)(this.q.p() * 1000.0F)));
      }
   }

   private void c() {
      if (!y.isEmpty() && b.level != null && b.player != null) {
         for (AbstractClientPlayer var2 : b.level.players()) {
            if (var2 != b.player && y.contains(var2.getScoreboardName()) && (var2.isDeadOrDying() || !(var2.getHealth() > 0.0F))) {
               this.d(var2.getScoreboardName());
               y.remove(var2.getScoreboardName());
            }
         }
      }
   }

   @b
   public void a(V__56 var1) {
      if (var1.e() instanceof ClientboundPlayerInfoRemovePacket && var1.c() == n__6e.RECEIVE && b.getConnection() != null) {
         ClientboundPlayerInfoRemovePacket var2 = (ClientboundPlayerInfoRemovePacket)var1.e();

         for (UUID var4 : var2.profileIds()) {
            PlayerInfo var6 = b.getConnection().getPlayerInfo(var4);
            String var5;
            if (var6 != null && y.contains(var5 = var6.getProfile().name())) {
               this.d(var5);
               y.remove(var5);
            }
         }
      }
   }

   @b
   public void a(Z__5a var1) {
      if (var1.c() == n__6e.PRE) {
         if (b.player != null && b.player.tickCount < 10) {
            this.o.clear();
            y.clear();
            return;
         }

         this.c();
         if (!this.o.isEmpty()) {
            x__78 var2 = this.o.peek();
            if (var2.b <= System.currentTimeMillis() && this.z.a((double)this.p.p())) {
               this.o.poll();
               b.player.connection.sendChat(var2.a);
               this.z.a();
            }
         }
      }
   }

   public List<cl__636c> p() {
      return this.x;
   }
}
