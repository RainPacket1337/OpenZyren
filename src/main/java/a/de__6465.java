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
import tech.naven.c.a.b;

public class de__6465 {
   private static final Minecraft a = Minecraft.getInstance();
   private static final Map<Entity, Set<String>> b = new ConcurrentHashMap<>();
   private static final Map<String, cR__6352> c = new ConcurrentHashMap<>();

   public static Set<String> a(AbstractClientPlayer var0) {
      ArrayList<MobEffect> var1 = new ArrayList<>();

      for (MobEffectInstance var3 : var0.getActiveEffects()) {
         MobEffect var4 = (MobEffect)var3.getEffect().value();
         if (var4 != MobEffects.ABSORPTION.value()) {
            var1.add(var4);
         }
      }

      LinkedHashSet var5 = new LinkedHashSet();
      if (b.containsKey(var0)) {
         var5.addAll(b.get(var0));
      }

      Set var6 = var1.stream().map(de__6465::a).collect(Collectors.toSet());
      var5.addAll(var6);
      return var5;
   }

   @b
   public void a(df__6466 var1) {
      b.clear();
      c.clear();
   }

   @b
   public void a(Z__5a var1) {
      if (var1.c() == n__6e.PRE && a.level != null) {
         a().forEach(de__6465::a);

         for (AbstractClientPlayer var3 : (Iterable<AbstractClientPlayer>)new ArrayList<AbstractClientPlayer>(a.level.players())) {
            if (var3 != a.player) {
               if (!b.containsKey(var3)) {
                  b.put(var3, new HashSet<>());
               }

               Set var4 = b.get(var3);
               if ((b4.k(var3.getMainHandItem()) || b4.k(var3.getOffhandItem())) && !var4.contains("God Axe")) {
                  dE__6445 var5 = new dE__6445(f__66.WARNING, var3.getName().getString() + " is holding god axe!", 3000L);
                  NavenClient.b().k().a(var5);
                  var4.add("God Axe");
               }

               if ((b4.l(var3.getMainHandItem()) || b4.l(var3.getOffhandItem())) && !var4.contains("Enchanted Golden Apple")) {
                  dE__6445 var6 = new dE__6445(f__66.WARNING, var3.getName().getString() + " is holding enchanted golden apple!", 3000L);
                  NavenClient.b().k().a(var6);
                  var4.add("Enchanted Golden Apple");
               }

               if ((b4.m(var3.getMainHandItem()) || b4.m(var3.getOffhandItem())) && !var4.contains("End Crystal")) {
                  dE__6445 var7 = new dE__6445(f__66.WARNING, var3.getName().getString() + " is holding end crystal!", 3000L);
                  NavenClient.b().k().a(var7);
                  var4.add("End Crystal");
               }

               if ((b4.n(var3.getMainHandItem()) || b4.n(var3.getOffhandItem())) && !var4.contains("KB Ball")) {
                  dE__6445 var8 = new dE__6445(f__66.WARNING, var3.getName().getString() + " is holding KB Ball!", 3000L);
                  NavenClient.b().k().a(var8);
                  var4.add("KB Ball");
               }

               if ((b4.o(var3.getMainHandItem()) || b4.o(var3.getOffhandItem())) && !var4.contains("KB Stick")) {
                  dE__6445 var9 = new dE__6445(f__66.WARNING, var3.getName().getString() + " is holding KB Stick!", 3000L);
                  NavenClient.b().k().a(var9);
                  var4.add("KB Stick");
               }

               if ((b4.p(var3.getMainHandItem()) > 2 || b4.p(var3.getOffhandItem()) > 2) && !var4.contains("Punch Bow")) {
                  dE__6445 var10 = new dE__6445(f__66.WARNING, var3.getName().getString() + " is holding Punch Bow!", 3000L);
                  NavenClient.b().k().a(var10);
                  var4.add("Punch Bow");
               }

               if ((b4.q(var3.getMainHandItem()) > 3 || b4.q(var3.getOffhandItem()) > 3) && !var4.contains("Power Bow")) {
                  dE__6445 var11 = new dE__6445(f__66.WARNING, var3.getName().getString() + " is holding Power Bow!", 3000L);
                  NavenClient.b().k().a(var11);
                  var4.add("Power Bow");
               }
            }
         }
      }
   }

   public static Map<String, cR__6352> a() {
      return c;
   }

   private static void a(String var0, cR__6352 var1) {
      if (System.currentTimeMillis() - var1.j() > 500L) {
         a().remove(var0);
      }
   }

   private static String a(MobEffect var0) {
      return "effect.minecraft." + BuiltInRegistries.MOB_EFFECT.getKey(var0).getPath();
   }
}



