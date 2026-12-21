package a;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.world.entity.Entity;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "NameProtect",
   description = "Protect your name",
   category = ModuleCategory.RENDER
)
public class NameProtectModule extends Module {
   public static NameProtectModule m;
   private static final String o = "§dHidden§f";
   private static final String p = "Hidden";
   private static String q;

   public NameProtectModule() {
      m = this;
   }

   @Subscribe(4)
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
      if (paramClientTickEvent.getPhase() == EventPhase.PRE) {
         this.c();
      }
   }

   @Override
   public void onEnable() {
      this.c();
   }

   @Override
   public void onDisable() {
      q = null;
      TextReplacementUtils.a(null, null, null);
   }

   private void c() {
      if (this.isEnabled() && minecraft.player != null) {
         String localString = minecraft.player.getName().getString();
         if (!localString.isEmpty() && !localString.equals(q)) {
            q = localString;
            if ("Hidden".contains(localString)) {
               TextReplacementUtils.a(null, null, null);
            } else {
               TextReplacementUtils.a(localString, "Hidden", "§dHidden§f");
            }
         }
      }
   }

   public static String d(String paramString) {
      return TextReplacementUtils.b(paramString);
   }

   public static boolean p() {
      return m != null && m.isEnabled() && !TextReplacementUtils.e();
   }

   public static Component a(Entity paramEntity, Component paramComponent) {
      if (paramComponent == null || m == null || !m.isEnabled()) {
         return paramComponent;
      } else if (minecraft != null && minecraft.player != null && paramEntity == minecraft.player) {
         return Component.literal("§dHidden§f");
      } else {
         String localString = paramComponent.getString();
         return (Component)(!TextReplacementUtils.a(localString) ? paramComponent : Component.literal(TextReplacementUtils.b(localString)).setStyle(paramComponent.getStyle()));
      }
   }

   public static Component a(Component paramComponent) {
      if (paramComponent == null || TextReplacementUtils.e()) {
         return paramComponent;
      } else if (!TextReplacementUtils.a(paramComponent.getString())) {
         return paramComponent;
      } else {
         JsonElement localJsonElement = (JsonElement)ComponentSerialization.CODEC.encodeStart(JsonOps.INSTANCE, paramComponent).result().orElse(null);
         if (localJsonElement == null) {
            return paramComponent;
         } else {
            localJsonElement = a(localJsonElement);
            boolean localBoolean = false;
            String localString = TextReplacementUtils.a();
            if (localString != null) {
               localBoolean = a(localJsonElement, localString, "Hidden", "light_purple");
            }

            String localString2 = TextReplacementUtils.c();
            if (localString2 != null) {
               localBoolean |= a(localJsonElement, localString2, TextReplacementUtils.d(), "light_purple");
            }

            if (!localBoolean) {
               return paramComponent;
            } else {
               Component localComponent = (Component)ComponentSerialization.CODEC.parse(JsonOps.INSTANCE, localJsonElement).result().orElse(null);
               return localComponent == null ? paramComponent : localComponent;
            }
         }
      }
   }

   private static JsonObject f(String paramString) {
      JsonObject localJsonObject = new JsonObject();
      localJsonObject.addProperty("text", paramString);
      return localJsonObject;
   }

   private static JsonObject a(String paramString, String paramString2) {
      JsonObject localJsonObject = new JsonObject();
      localJsonObject.addProperty("text", paramString);
      localJsonObject.addProperty("color", paramString2);
      return localJsonObject;
   }

   private static boolean a(JsonElement paramJsonElement, String paramString, String paramString2, String paramString3) {
      if (paramJsonElement != null && !paramJsonElement.isJsonNull()) {
         boolean localBoolean = false;
         if (paramJsonElement.isJsonArray()) {
            for (JsonElement localJsonElement : paramJsonElement.getAsJsonArray()) {
               localBoolean |= a(localJsonElement, paramString, paramString2, paramString3);
            }

            return localBoolean;
         } else if (!paramJsonElement.isJsonObject()) {
            return false;
         } else {
            JsonObject localJsonObject = paramJsonElement.getAsJsonObject();
            if (localJsonObject.has("extra") && localJsonObject.get("extra").isJsonArray()) {
               for (JsonElement localJsonElement2 : localJsonObject.getAsJsonArray("extra")) {
                  localBoolean |= a(localJsonElement2, paramString, paramString2, paramString3);
               }
            }

            if (localJsonObject.has("with") && localJsonObject.get("with").isJsonArray()) {
               for (JsonElement localJsonElement3 : localJsonObject.getAsJsonArray("with")) {
                  localBoolean |= a(localJsonElement3, paramString, paramString2, paramString3);
               }
            }

            if (localJsonObject.has("text") && localJsonObject.get("text").isJsonPrimitive()) {
               String localString = localJsonObject.get("text").getAsString();
               int localInt = localString.indexOf(paramString);
               if (localInt < 0) {
                  return localBoolean;
               } else {
                  JsonArray localJsonArray = localJsonObject.has("extra") && localJsonObject.get("extra").isJsonArray() ? localJsonObject.getAsJsonArray("extra") : null;
                  JsonArray localJsonArray2 = new JsonArray();
                  localJsonObject.addProperty("text", localString.substring(0, localInt));
                  localJsonArray2.add(a(paramString2, paramString3));
                  int localInt2 = localInt + paramString.length();

                  int localInt3;
                  while ((localInt3 = localString.indexOf(paramString, localInt2)) >= 0) {
                     String localString2 = localString.substring(localInt2, localInt3);
                     if (!localString2.isEmpty()) {
                        localJsonArray2.add(f(localString2));
                     }

                     localJsonArray2.add(a(paramString2, paramString3));
                     localInt2 = localInt3 + paramString.length();
                  }

                  String localString3 = localString.substring(localInt2);
                  if (!localString3.isEmpty()) {
                     localJsonArray2.add(f(localString3));
                  }

                  if (localJsonArray != null) {
                     for (JsonElement localJsonElement4 : localJsonArray) {
                        localJsonArray2.add(localJsonElement4);
                     }
                  }

                  localJsonObject.add("extra", localJsonArray2);
                  return true;
               }
            } else {
               return localBoolean;
            }
         }
      } else {
         return false;
      }
   }

   private static JsonElement a(JsonElement paramJsonElement) {
      if (paramJsonElement == null || paramJsonElement.isJsonNull()) {
         return paramJsonElement;
      } else if (paramJsonElement.isJsonPrimitive()) {
         return f(paramJsonElement.getAsString());
      } else if (!paramJsonElement.isJsonArray()) {
         JsonObject localJsonObject = paramJsonElement.getAsJsonObject();
         a(localJsonObject, "extra");
         a(localJsonObject, "with");
         return localJsonObject;
      } else {
         JsonArray localJsonArray = paramJsonElement.getAsJsonArray();

         for (int index = 0; index < localJsonArray.size(); index++) {
            localJsonArray.set(index, a(localJsonArray.get(index)));
         }

         return localJsonArray;
      }
   }

   private static void a(JsonObject paramJsonObject, String paramString) {
      if (paramJsonObject.has(paramString) && paramJsonObject.get(paramString).isJsonArray()) {
         JsonArray localJsonArray = paramJsonObject.getAsJsonArray(paramString);

         for (int index = 0; index < localJsonArray.size(); index++) {
            localJsonArray.set(index, a(localJsonArray.get(index)));
         }
      }
   }

   private static Component b(Component paramComponent) {
      if (paramComponent != null && m != null && m.isEnabled()) {
         String localString = paramComponent.getString();
         return (Component)(!TextReplacementUtils.a(localString) ? paramComponent : Component.literal(TextReplacementUtils.b(localString)).setStyle(paramComponent.getStyle()));
      } else {
         return paramComponent;
      }
   }

   @Subscribe
   public void onTabListText(TabListTextEvent paramTabListTextEvent) {
      Component localComponent = b(paramTabListTextEvent.getText());
      if (localComponent != paramTabListTextEvent.getText()) {
         paramTabListTextEvent.setText(localComponent);
      }
   }

   @Subscribe
   public void onScoreboardText(ScoreboardTextEvent paramScoreboardTextEvent) {
      Component localComponent = b(paramScoreboardTextEvent.getText());
      if (localComponent != paramScoreboardTextEvent.getText()) {
         paramScoreboardTextEvent.setText(localComponent);
      }
   }

   @Subscribe
   public void onTitleText(TitleTextEvent paramTitleTextEvent) {
      if (paramTitleTextEvent.getPhase() == EventPhase.TITLE || paramTitleTextEvent.getPhase() == EventPhase.SUBTITLE) {
         Component localComponent = b(paramTitleTextEvent.getText());
         if (localComponent != paramTitleTextEvent.getText()) {
            paramTitleTextEvent.setText(localComponent);
         }
      }
   }
}
