package a;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;

public class bU__6255 {
   private static final int a = -43521;
   private static final Component b = Component.literal("[")
      .withStyle(ChatFormatting.GRAY)
      .append(Component.literal("ccbulex").withStyle(Style.EMPTY.withColor(TextColor.fromRgb(-43521))))
      .append(Component.literal("] ").withStyle(ChatFormatting.GRAY));

   public static void a(Component var0) {
      ChatComponent var1 = Minecraft.getInstance().gui.getChat();
      var1.addMessage(var0);
   }

   public static void a(String var0) {
      a(true, var0);
   }

   public static void a(boolean var0, String var1) {
      MutableComponent var2 = Component.literal("");
      if (var0) {
         var2.append(b);
      }

      var2.append(Component.literal(var1).withStyle(ChatFormatting.GRAY));
      a(var2);
   }
}
