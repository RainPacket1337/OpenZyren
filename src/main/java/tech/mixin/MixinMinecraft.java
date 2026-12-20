package tech.mixin;

import a.GlowModule;
import a.NavenClient;
import a.X__58;
import a.c2;
import a.cK__634b;
import a.dQ__6451;
import a.dc__6463;
import a.n__6e;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.main.GameConfig;
import net.minecraft.world.entity.Entity;
import net.neoforged.fml.ModList;
import net.neoforged.neoforgespi.language.IModFileInfo;
import net.neoforged.neoforgespi.language.IModInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Minecraft.class})
public class MixinMinecraft {
   @Unique
   private long naven_Modern$lastFrame;

   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void onInit(CallbackInfo var1) {
      NavenClient.a();
   }

   @Inject(
      method = {"<init>"},
      at = {@At("RETURN")}
   )
   public void onInit(GameConfig var1, CallbackInfo var2) {
      System.setProperty("java.awt.headless", "false");

      try {
         ModList.get().getMods().removeIf(var0 -> var0.getModId().contains("naven"));
         ArrayList var3 = new ArrayList();

         for (IModFileInfo var5 : ModList.get().getModFiles()) {
            for (IModInfo var7 : var5.getMods()) {
               if (var7.getModId().contains("naven")) {
                  var3.add(var5);
               }
            }
         }

         ModList.get().getModFiles().removeAll(var3);
      } catch (UnsupportedOperationException var8) {
      }
   }

   @Inject(
      method = {"close"},
      at = {@At("HEAD")},
      remap = false
   )
   private void shutdown(CallbackInfo var1) {
      if (NavenClient.b() != null && NavenClient.b().c() != null) {
         NavenClient.b().c().a((c2)(new cK__634b()));
      }
   }

   @Inject(
      method = {"tick"},
      at = {@At("HEAD")}
   )
   private void tickPre(CallbackInfo var1) {
      if (NavenClient.b() != null && NavenClient.b().c() != null) {
         NavenClient.b().c().a((c2)(new dQ__6451(n__6e.PRE)));
      }
   }

   @Inject(
      method = {"tick"},
      at = {@At("TAIL")}
   )
   private void tickPost(CallbackInfo var1) {
      if (NavenClient.b() != null && NavenClient.b().c() != null) {
         NavenClient.b().c().a((c2)(new dQ__6451(n__6e.POST)));
      }
   }

   @Inject(
      method = {"shouldEntityAppearGlowing"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void shouldEntityAppearGlowing(Entity var1, CallbackInfoReturnable<Boolean> var2) {
      if (GlowModule.a(var1)) {
         var2.setReturnValue(true);
      }
   }

   @Inject(
      method = {"runTick"},
      at = {@At("HEAD")}
   )
   private void runTick(CallbackInfo var1) {
      long var2 = System.nanoTime() / 1000000L;
      int var4 = (int)(var2 - this.naven_Modern$lastFrame);
      this.naven_Modern$lastFrame = var2;
      dc__6463.a = var4;
   }

   @Inject(
      method = {"handleKeybinds"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;isUsingItem()Z",
         ordinal = 0,
         shift = Shift.BEFORE
      )},
      cancellable = true
   )
   private void clickEvent(CallbackInfo var1) {
      if (NavenClient.b() != null && NavenClient.b().c() != null) {
         X__58 var2 = new X__58();
         NavenClient.b().c().a((c2)var2);
         if (var2.b()) {
            var1.cancel();
         }
      }
   }
}
