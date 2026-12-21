package tech.mixin;

import a.GlowModule;
import a.NavenClient;
import a.ClickEvent;
import a.Event;
import a.ShutdownEvent;
import a.ClientTickEvent;
import a.AnimationStep;
import a.EventPhase;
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
   private void onInit(CallbackInfo paramCallbackInfo) {
      NavenClient.initialize();
   }

   @Inject(
      method = {"<init>"},
      at = {@At("RETURN")}
   )
   public void onInit(GameConfig paramGameConfig, CallbackInfo paramCallbackInfo) {
      System.setProperty("java.awt.headless", "false");

      try {
         ModList.get().getMods().removeIf(paramIModInfo -> paramIModInfo.getModId().contains("naven"));
         ArrayList localArrayList = new ArrayList();

         for (IModFileInfo localIModFileInfo : ModList.get().getModFiles()) {
            for (IModInfo localIModInfo : localIModFileInfo.getMods()) {
               if (localIModInfo.getModId().contains("naven")) {
                  localArrayList.add(localIModFileInfo);
               }
            }
         }

         ModList.get().getModFiles().removeAll(localArrayList);
      } catch (UnsupportedOperationException caughtUnsupportedOperationException) {
      }
   }

   @Inject(
      method = {"close"},
      at = {@At("HEAD")},
      remap = false
   )
   private void shutdown(CallbackInfo paramCallbackInfo) {
      if (NavenClient.getInstance() != null && NavenClient.getInstance().getEventBus() != null) {
         NavenClient.getInstance().getEventBus().post((Event)(new ShutdownEvent()));
      }
   }

   @Inject(
      method = {"tick"},
      at = {@At("HEAD")}
   )
   private void tickPre(CallbackInfo paramCallbackInfo) {
      if (NavenClient.getInstance() != null && NavenClient.getInstance().getEventBus() != null) {
         NavenClient.getInstance().getEventBus().post((Event)(new ClientTickEvent(EventPhase.PRE)));
      }
   }

   @Inject(
      method = {"tick"},
      at = {@At("TAIL")}
   )
   private void tickPost(CallbackInfo paramCallbackInfo) {
      if (NavenClient.getInstance() != null && NavenClient.getInstance().getEventBus() != null) {
         NavenClient.getInstance().getEventBus().post((Event)(new ClientTickEvent(EventPhase.POST)));
      }
   }

   @Inject(
      method = {"shouldEntityAppearGlowing"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void shouldEntityAppearGlowing(Entity paramEntity, CallbackInfoReturnable<Boolean> paramCallbackInfoReturnable) {
      if (GlowModule.a(paramEntity)) {
         paramCallbackInfoReturnable.setReturnValue(true);
      }
   }

   @Inject(
      method = {"runTick"},
      at = {@At("HEAD")}
   )
   private void runTick(CallbackInfo paramCallbackInfo) {
      long localLong = System.nanoTime() / 1000000L;
      int localInt = (int)(localLong - this.naven_Modern$lastFrame);
      this.naven_Modern$lastFrame = localLong;
      AnimationStep.a = localInt;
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
   private void clickEvent(CallbackInfo paramCallbackInfo) {
      if (NavenClient.getInstance() != null && NavenClient.getInstance().getEventBus() != null) {
         ClickEvent localClickEvent = new ClickEvent();
         NavenClient.getInstance().getEventBus().post((Event)localClickEvent);
         if (localClickEvent.isCancelled()) {
            paramCallbackInfo.cancel();
         }
      }
   }
}
