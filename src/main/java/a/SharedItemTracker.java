package a;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import tech.naven.c.a.Subscribe;

public class SharedItemTracker {
   private static final Minecraft client = Minecraft.getInstance();
   private static final Map<Entity, Set<String>> b = new ConcurrentHashMap<>();
   private static final Map<String, SharedEspData> c = new ConcurrentHashMap<>();

   public static Set<String> a(AbstractClientPlayer paramAbstractClientPlayer) {
      ArrayList<MobEffect> localArrayList = new ArrayList<>();

      for (MobEffectInstance localMobEffectInstance : paramAbstractClientPlayer.getActiveEffects()) {
         MobEffect localMobEffect = (MobEffect)localMobEffectInstance.getEffect().value();
         if (localMobEffect != MobEffects.ABSORPTION.value()) {
            localArrayList.add(localMobEffect);
         }
      }

      LinkedHashSet localLinkedHashSet = new LinkedHashSet();
      if (b.containsKey(paramAbstractClientPlayer)) {
         localLinkedHashSet.addAll(b.get(paramAbstractClientPlayer));
      }

      Set localSet = localArrayList.stream().map(SharedItemTracker::a).collect(Collectors.toSet());
      localLinkedHashSet.addAll(localSet);
      return localLinkedHashSet;
   }

   @Subscribe
   public void onWorldChange(WorldChangeEvent paramWorldChangeEvent) {
      b.clear();
      c.clear();
   }

   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (paramMovementPacketEvent.getPhase() == EventPhase.PRE && client.level != null) {
         a().forEach(SharedItemTracker::a);

         for (AbstractClientPlayer localAbstractClientPlayer : (Iterable<AbstractClientPlayer>)new ArrayList<AbstractClientPlayer>(client.level.players())) {
            if (localAbstractClientPlayer != client.player) {
               if (!b.containsKey(localAbstractClientPlayer)) {
                  b.put(localAbstractClientPlayer, new HashSet<>());
               }

               Set localSet = b.get(localAbstractClientPlayer);
               if ((InventoryItemUtils.k(localAbstractClientPlayer.getMainHandItem()) || InventoryItemUtils.k(localAbstractClientPlayer.getOffhandItem())) && !localSet.contains("God Axe")) {
                  Notification localNotification = new Notification(NotificationLevel.WARNING, localAbstractClientPlayer.getName().getString() + " is holding god axe!", 3000L);
                  NavenClient.getInstance().getNotificationManager().a(localNotification);
                  localSet.add("God Axe");
               }

               if ((InventoryItemUtils.l(localAbstractClientPlayer.getMainHandItem()) || InventoryItemUtils.l(localAbstractClientPlayer.getOffhandItem())) && !localSet.contains("Enchanted Golden Apple")) {
                  Notification localNotification2 = new Notification(NotificationLevel.WARNING, localAbstractClientPlayer.getName().getString() + " is holding enchanted golden apple!", 3000L);
                  NavenClient.getInstance().getNotificationManager().a(localNotification2);
                  localSet.add("Enchanted Golden Apple");
               }

               if ((InventoryItemUtils.m(localAbstractClientPlayer.getMainHandItem()) || InventoryItemUtils.m(localAbstractClientPlayer.getOffhandItem())) && !localSet.contains("End Crystal")) {
                  Notification localNotification3 = new Notification(NotificationLevel.WARNING, localAbstractClientPlayer.getName().getString() + " is holding end crystal!", 3000L);
                  NavenClient.getInstance().getNotificationManager().a(localNotification3);
                  localSet.add("End Crystal");
               }

               if ((InventoryItemUtils.n(localAbstractClientPlayer.getMainHandItem()) || InventoryItemUtils.n(localAbstractClientPlayer.getOffhandItem())) && !localSet.contains("KB Ball")) {
                  Notification localNotification4 = new Notification(NotificationLevel.WARNING, localAbstractClientPlayer.getName().getString() + " is holding KB Ball!", 3000L);
                  NavenClient.getInstance().getNotificationManager().a(localNotification4);
                  localSet.add("KB Ball");
               }

               if ((InventoryItemUtils.o(localAbstractClientPlayer.getMainHandItem()) || InventoryItemUtils.o(localAbstractClientPlayer.getOffhandItem())) && !localSet.contains("KB Stick")) {
                  Notification localNotification5 = new Notification(NotificationLevel.WARNING, localAbstractClientPlayer.getName().getString() + " is holding KB Stick!", 3000L);
                  NavenClient.getInstance().getNotificationManager().a(localNotification5);
                  localSet.add("KB Stick");
               }

               if ((InventoryItemUtils.p(localAbstractClientPlayer.getMainHandItem()) > 2 || InventoryItemUtils.p(localAbstractClientPlayer.getOffhandItem()) > 2) && !localSet.contains("Punch Bow")) {
                  Notification localNotification6 = new Notification(NotificationLevel.WARNING, localAbstractClientPlayer.getName().getString() + " is holding Punch Bow!", 3000L);
                  NavenClient.getInstance().getNotificationManager().a(localNotification6);
                  localSet.add("Punch Bow");
               }

               if ((InventoryItemUtils.q(localAbstractClientPlayer.getMainHandItem()) > 3 || InventoryItemUtils.q(localAbstractClientPlayer.getOffhandItem()) > 3) && !localSet.contains("Power Bow")) {
                  Notification localNotification7 = new Notification(NotificationLevel.WARNING, localAbstractClientPlayer.getName().getString() + " is holding Power Bow!", 3000L);
                  NavenClient.getInstance().getNotificationManager().a(localNotification7);
                  localSet.add("Power Bow");
               }
            }
         }
      }
   }

   public static Map<String, SharedEspData> a() {
      return c;
   }

   private static void a(String paramString, SharedEspData paramSharedEspData) {
      if (System.currentTimeMillis() - paramSharedEspData.j() > 500L) {
         a().remove(paramString);
      }
   }

   private static String a(MobEffect paramMobEffect) {
      return "effect.minecraft." + BuiltInRegistries.MOB_EFFECT.getKey(paramMobEffect).getPath();
   }
}



