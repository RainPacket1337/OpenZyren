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
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "KillSay",
   description = "Automatic send message when you killed someone!",
   category = ModuleCategory.MISC
)
public class KillSayModule extends Module {
   public static final String[] m = new String[]{
      "一破，卧龙出山，您已被ccbulexNaven NextGen客户端击毙",
      "双连，一战成名，您已被ccbulexNaven NextGen客户端击毙",
      "三连，举世皆惊，您已被ccbulexNaven NextGen客户端击毙",
      "四连，天下无敌，您已被ccbulexNaven NextGen客户端击毙",
      "五连，诛天灭地，您已被ccbulexNaven NextGen客户端击毙"
   };
   Queue<ScheduledChatMessage> o = new ConcurrentLinkedQueue<>();
   FloatValue settingDelay = ValueBuilder.create(this, "Delay").defaultValue(6000.0F).increment(100.0F).minimum(0.0F).maximum(15000.0F).build().asFloat();
   FloatValue settingSendDelay = ValueBuilder.create(this, "Send Delay").defaultValue(3.0F).increment(0.5F).minimum(0.0F).maximum(10.0F).build().asFloat();
   ModeValue settingPrefix = ValueBuilder.create(this, "Prefix").defaultValue(0).modes("None", "@", "!", "/shout ").build().asMode();
   public BooleanValue s = ValueBuilder.create(this, "一破 卧龙出山").defaultValue(true).build().asBoolean();
   public BooleanValue t = ValueBuilder.create(this, "双连 一战成名").defaultValue(true).build().asBoolean();
   public BooleanValue u = ValueBuilder.create(this, "三连 举世皆惊").defaultValue(true).build().asBoolean();
   public BooleanValue v = ValueBuilder.create(this, "四连 天下无敌").defaultValue(true).build().asBoolean();
   public BooleanValue w = ValueBuilder.create(this, "五连 诛天灭地").defaultValue(true).build().asBoolean();
   private final List<BooleanValue> x = new ArrayList<>();
   public static Set<String> y = new CopyOnWriteArraySet<>();
   private final MillisTimer timer = new MillisTimer();
   Random random = new Random();

   public KillSayModule() {
      this.x.add(this.s);
      this.x.add(this.t);
      this.x.add(this.u);
      this.x.add(this.v);
      this.x.add(this.w);
   }

   @Subscribe
   public void onWorldChange(WorldChangeEvent paramWorldChangeEvent) {
      y.clear();
   }

   @Subscribe
   public void onAttackEntity(AttackEntityEvent paramAttackEntityEvent) {
      if (paramAttackEntityEvent.getPhase() == EventPhase.PRE && minecraft.player != null) {
         Entity localEntity = paramAttackEntityEvent.getEntity();
         if (localEntity instanceof Player && localEntity != minecraft.player) {
            y.add(localEntity.getScoreboardName());
         }
      }
   }

   private void d(String paramString) {
      ArrayList localArrayList = new ArrayList();

      for (int index = 0; index < this.x.size(); index++) {
         if (this.x.get(index).getValue()) {
            localArrayList.add(m[index]);
         }
      }

      if (!localArrayList.isEmpty()) {
         String localString = this.settingPrefix.isMode("None") ? "" : this.settingPrefix.getValue();
         String localString2 = paramString != null && !paramString.isEmpty() && this.settingPrefix.isMode("@") ? paramString : "";
         String localString3 = (String)localArrayList.get(this.random.nextInt(localArrayList.size()));
         this.o.offer(new ScheduledChatMessage(localString2 + localString + localString3, System.currentTimeMillis() + (long)(this.settingSendDelay.getValue() * 1000.0F)));
      }
   }

   private void c() {
      if (!y.isEmpty() && minecraft.level != null && minecraft.player != null) {
         for (AbstractClientPlayer localAbstractClientPlayer : minecraft.level.players()) {
            if (localAbstractClientPlayer != minecraft.player && y.contains(localAbstractClientPlayer.getScoreboardName()) && (localAbstractClientPlayer.isDeadOrDying() || !(localAbstractClientPlayer.getHealth() > 0.0F))) {
               this.d(localAbstractClientPlayer.getScoreboardName());
               y.remove(localAbstractClientPlayer.getScoreboardName());
            }
         }
      }
   }

   @Subscribe
   public void onMonitoredPacket(MonitoredPacketEvent paramMonitoredPacketEvent) {
      if (paramMonitoredPacketEvent.getPacket() instanceof ClientboundPlayerInfoRemovePacket && paramMonitoredPacketEvent.getPhase() == EventPhase.RECEIVE && minecraft.getConnection() != null) {
         ClientboundPlayerInfoRemovePacket localClientboundPlayerInfoRemovePacket = (ClientboundPlayerInfoRemovePacket)paramMonitoredPacketEvent.getPacket();

         for (UUID localUUID : localClientboundPlayerInfoRemovePacket.profileIds()) {
            PlayerInfo localPlayerInfo = minecraft.getConnection().getPlayerInfo(localUUID);
            String localString;
            if (localPlayerInfo != null && y.contains(localString = localPlayerInfo.getProfile().name())) {
               this.d(localString);
               y.remove(localString);
            }
         }
      }
   }

   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (paramMovementPacketEvent.getPhase() == EventPhase.PRE) {
         if (minecraft.player != null && minecraft.player.tickCount < 10) {
            this.o.clear();
            y.clear();
            return;
         }

         this.c();
         if (!this.o.isEmpty()) {
            ScheduledChatMessage localScheduledChatMessage = this.o.peek();
            if (localScheduledChatMessage.b <= System.currentTimeMillis() && this.timer.a((double)this.settingDelay.getValue())) {
               this.o.poll();
               minecraft.player.connection.sendChat(localScheduledChatMessage.a);
               this.timer.a();
            }
         }
      }
   }

   public List<BooleanValue> p() {
      return this.x;
   }
}
