package a;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;

public class ChatMessages {
   private static final int a = -43521;
   private static final Component b = Component.literal("[")
      .withStyle(ChatFormatting.GRAY)
      .append(Component.literal("ccbulex").withStyle(Style.EMPTY.withColor(TextColor.fromRgb(-43521))))
      .append(Component.literal("] ").withStyle(ChatFormatting.GRAY));

   public static void a(Component paramComponent) {
      ChatComponent localChatComponent = Minecraft.getInstance().gui.getChat();
      localChatComponent.addMessage(paramComponent);
   }

   public static void a(String paramString) {
      a(true, paramString);
   }

   public static void a(boolean paramBoolean, String paramString) {
      MutableComponent localMutableComponent = Component.literal("");
      if (paramBoolean) {
         localMutableComponent.append(b);
      }

      localMutableComponent.append(Component.literal(paramString).withStyle(ChatFormatting.GRAY));
      a(localMutableComponent);
   }
}
