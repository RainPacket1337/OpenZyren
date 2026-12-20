package a;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.world.entity.Entity;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "NameProtect",
   c = "Protect your name",
   d = ModuleCategory.RENDER
)
public class NameProtectModule extends Module {
   public static NameProtectModule m;
   private static final String o = "§dHidden§f";
   private static final String p = "Hidden";
   private static String q;

   public NameProtectModule() {
      m = this;
   }

   @b(4)
   public void a(dQ__6451 var1) {
      if (var1.a() == n__6e.PRE) {
         this.c();
      }
   }

   @Override
   public void e() {
      this.c();
   }

   @Override
   public void f() {
      q = null;
      dB__6442.a(null, null, null);
   }

   private void c() {
      if (this.m() && b.player != null) {
         String var1 = b.player.getName().getString();
         if (!var1.isEmpty() && !var1.equals(q)) {
            q = var1;
            if ("Hidden".contains(var1)) {
               dB__6442.a(null, null, null);
            } else {
               dB__6442.a(var1, "Hidden", "§dHidden§f");
            }
         }
      }
   }

   public static String d(String var0) {
      return dB__6442.b(var0);
   }

   public static boolean p() {
      return m != null && m.m() && !dB__6442.e();
   }

   public static Component a(Entity var0, Component var1) {
      if (var1 == null || m == null || !m.m()) {
         return var1;
      } else if (b != null && b.player != null && var0 == b.player) {
         return Component.literal("§dHidden§f");
      } else {
         String var2 = var1.getString();
         return (Component)(!dB__6442.a(var2) ? var1 : Component.literal(dB__6442.b(var2)).setStyle(var1.getStyle()));
      }
   }

   public static Component a(Component var0) {
      if (var0 == null || dB__6442.e()) {
         return var0;
      } else if (!dB__6442.a(var0.getString())) {
         return var0;
      } else {
         JsonElement var1 = (JsonElement)ComponentSerialization.CODEC.encodeStart(JsonOps.INSTANCE, var0).result().orElse(null);
         if (var1 == null) {
            return var0;
         } else {
            var1 = a(var1);
            boolean var2 = false;
            String var3 = dB__6442.a();
            if (var3 != null) {
               var2 = a(var1, var3, "Hidden", "light_purple");
            }

            String var4 = dB__6442.c();
            if (var4 != null) {
               var2 |= a(var1, var4, dB__6442.d(), "light_purple");
            }

            if (!var2) {
               return var0;
            } else {
               Component var5 = (Component)ComponentSerialization.CODEC.parse(JsonOps.INSTANCE, var1).result().orElse(null);
               return var5 == null ? var0 : var5;
            }
         }
      }
   }

   private static JsonObject f(String var0) {
      JsonObject var1 = new JsonObject();
      var1.addProperty("text", var0);
      return var1;
   }

   private static JsonObject a(String var0, String var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("text", var0);
      var2.addProperty("color", var1);
      return var2;
   }

   private static boolean a(JsonElement var0, String var1, String var2, String var3) {
      if (var0 != null && !var0.isJsonNull()) {
         boolean var4 = false;
         if (var0.isJsonArray()) {
            for (JsonElement var18 : var0.getAsJsonArray()) {
               var4 |= a(var18, var1, var2, var3);
            }

            return var4;
         } else if (!var0.isJsonObject()) {
            return false;
         } else {
            JsonObject var5 = var0.getAsJsonObject();
            if (var5.has("extra") && var5.get("extra").isJsonArray()) {
               for (JsonElement var7 : var5.getAsJsonArray("extra")) {
                  var4 |= a(var7, var1, var2, var3);
               }
            }

            if (var5.has("with") && var5.get("with").isJsonArray()) {
               for (JsonElement var19 : var5.getAsJsonArray("with")) {
                  var4 |= a(var19, var1, var2, var3);
               }
            }

            if (var5.has("text") && var5.get("text").isJsonPrimitive()) {
               String var17 = var5.get("text").getAsString();
               int var20 = var17.indexOf(var1);
               if (var20 < 0) {
                  return var4;
               } else {
                  JsonArray var8 = var5.has("extra") && var5.get("extra").isJsonArray() ? var5.getAsJsonArray("extra") : null;
                  JsonArray var9 = new JsonArray();
                  var5.addProperty("text", var17.substring(0, var20));
                  var9.add(a(var2, var3));
                  int var10 = var20 + var1.length();

                  int var11;
                  while ((var11 = var17.indexOf(var1, var10)) >= 0) {
                     String var12 = var17.substring(var10, var11);
                     if (!var12.isEmpty()) {
                        var9.add(f(var12));
                     }

                     var9.add(a(var2, var3));
                     var10 = var11 + var1.length();
                  }

                  String var21 = var17.substring(var10);
                  if (!var21.isEmpty()) {
                     var9.add(f(var21));
                  }

                  if (var8 != null) {
                     for (JsonElement var14 : var8) {
                        var9.add(var14);
                     }
                  }

                  var5.add("extra", var9);
                  return true;
               }
            } else {
               return var4;
            }
         }
      } else {
         return false;
      }
   }

   private static JsonElement a(JsonElement var0) {
      if (var0 == null || var0.isJsonNull()) {
         return var0;
      } else if (var0.isJsonPrimitive()) {
         return f(var0.getAsString());
      } else if (!var0.isJsonArray()) {
         JsonObject var3 = var0.getAsJsonObject();
         a(var3, "extra");
         a(var3, "with");
         return var3;
      } else {
         JsonArray var1 = var0.getAsJsonArray();

         for (int var2 = 0; var2 < var1.size(); var2++) {
            var1.set(var2, a(var1.get(var2)));
         }

         return var1;
      }
   }

   private static void a(JsonObject var0, String var1) {
      if (var0.has(var1) && var0.get(var1).isJsonArray()) {
         JsonArray var2 = var0.getAsJsonArray(var1);

         for (int var3 = 0; var3 < var2.size(); var3++) {
            var2.set(var3, a(var2.get(var3)));
         }
      }
   }

   private static Component b(Component var0) {
      if (var0 != null && m != null && m.m()) {
         String var1 = var0.getString();
         return (Component)(!dB__6442.a(var1) ? var0 : Component.literal(dB__6442.b(var1)).setStyle(var0.getStyle()));
      } else {
         return var0;
      }
   }

   @b
   public void a(cL__634c var1) {
      Component var2 = b(var1.b());
      if (var2 != var1.b()) {
         var1.a(var2);
      }
   }

   @b
   public void a(dk__646b var1) {
      Component var2 = b(var1.a());
      if (var2 != var1.a()) {
         var1.a(var2);
      }
   }

   @b
   public void a(P__50 var1) {
      if (var1.c() == n__6e.TITLE || var1.c() == n__6e.SUBTITLE) {
         Component var2 = b(var1.e());
         if (var2 != var1.e()) {
            var1.a(var2);
         }
      }
   }
}
