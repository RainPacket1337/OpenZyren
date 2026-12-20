package tech.mixin;

import a.NameProtectModule;
import a.dB__6442;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({GuiGraphics.class})
public class MixinGuiGraphics {
   @ModifyVariable(
      method = {"drawString(Lnet/minecraft/client/gui/Font;Ljava/lang/String;IIIZ)V"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private String naven$protectDrawString(String var1) {
      return dB__6442.b(var1);
   }

   @ModifyVariable(
      method = {"drawString(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;IIIZ)V"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private Component naven$protectDrawComponent(Component var1) {
      return NameProtectModule.a(var1);
   }

   @ModifyVariable(
      method = {"drawString(Lnet/minecraft/client/gui/Font;Lnet/minecraft/util/FormattedCharSequence;IIIZ)V"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private FormattedCharSequence naven$protectDrawSequence(FormattedCharSequence var1) {
      return dB__6442.a(var1);
   }
}
