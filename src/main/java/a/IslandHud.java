package a;

import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.PlayerInfo;

public class IslandHud {
   private static final Minecraft client = Minecraft.getInstance();
   private static final int c = new Color(150, 45, 45, 255).getRGB();
   private static final int d = new Color(50, 200, 50, 255).getRGB();
   private static final int e = -1;
   private final AnimatedFloat f;
   private final AnimatedFloat g;
   private final AnimatedFloat h;
   private final AnimatedFloat i;
   private final List<HudWidget> j = new ArrayList<>();
   private final Map<Module, Boolean> k = new HashMap<>();
   private boolean l;

   public IslandHud() {
      float[] localFloatArray = this.f();
      this.f = new AnimatedFloat(localFloatArray[0], localFloatArray[0], 0.2F);
      this.g = new AnimatedFloat(localFloatArray[1], localFloatArray[1], 0.2F);
      this.h = new AnimatedFloat(0.0F, 0.0F, 0.9F);
      this.i = new AnimatedFloat(0.0F, 0.0F, 0.9F);
   }

   public void b(HudWidget paramHudWidget) {
      this.j.add(paramHudWidget);
   }

   public void b() {
      this.k.clear();
      this.l = false;
   }

   private HudWidget c() {
      HudWidget localHudWidget = null;
      int localInt = Integer.MIN_VALUE;

      for (HudWidget localHudWidget2 : this.j) {
         if (localHudWidget2.c() && localHudWidget2.b() > localInt) {
            localInt = localHudWidget2.b();
            localHudWidget = localHudWidget2;
         }
      }

      return localHudWidget;
   }

   private float[] d() {
      HudWidget localHudWidget = this.c();
      return localHudWidget != null ? new float[]{localHudWidget.d(), localHudWidget.e()} : this.f();
   }

   public void b(GuiGraphics paramGuiGraphics) {
      if (paramGuiGraphics != null && client.player != null && client.level != null) {
         float localFloat = (float)client.getWindow().getGuiScaledWidth();
         float localFloat2 = (float)client.getWindow().getGuiScaledHeight();
         float[] localFloatArray = this.d();
         this.f.a = localFloatArray[0];
         this.g.a = localFloatArray[1];
         this.f.a(true);
         this.g.a(true);
         IslandModule localIslandModule = IslandModule.c();
         float localFloat3 = localIslandModule != null ? localIslandModule.settingXOffset.getValue() : 0.0F;
         float localFloat4 = localIslandModule != null ? localIslandModule.settingYOffset.getValue() : 0.0F;
         float localFloat5 = (localFloat - this.f.c) / 2.0F + localFloat3;
         float localFloat6 = localFloat2 * 0.05F + localFloat4;
         this.h.a = localFloat5;
         this.i.a = localFloat6;
         this.h.b = 0.9F;
         this.i.b = 0.9F;
         this.h.a(true);
         this.i.a(true);
         RenderUtils.b(paramGuiGraphics, this.h.c, this.i.c, this.f.c, this.g.c, 10.0F, new Color(20, 20, 20, 160).getRGB());
         HudWidget localHudWidget = this.c();
         if (localHudWidget != null) {
            localHudWidget.b(paramGuiGraphics, this.h.c, this.i.c);
         } else {
            this.b(paramGuiGraphics, this.h.c, this.i.c);
         }

         this.e();
      }
   }

   public void b(PoseStack paramPoseStack) {
      if (paramPoseStack != null && client.player != null) {
         if (!(this.f.c <= 0.0F) && !(this.g.c <= 0.0F)) {
            RenderUtils.b(paramPoseStack, this.h.c, this.i.c, this.f.c, this.g.c, 10.0F, 1073741824);
         }
      }
   }

   private void e() {
      ModuleManager localModuleManager = NavenClient.getInstance().getModuleManager();
      if (localModuleManager != null) {
         List localList = localModuleManager.getModules();
         if (!this.l) {
            for (Module localModule : (Iterable<Module>)localList) {
               this.k.put(localModule, localModule.isEnabled());
            }

            this.l = true;
         } else {
            for (Module localModule2 : (Iterable<Module>)localList) {
               if (!"Island".equalsIgnoreCase(localModule2.getName())) {
                  Boolean localBoolean = this.k.get(localModule2);
                  boolean localBoolean2 = localModule2.isEnabled();
                  if (localBoolean == null) {
                     this.k.put(localModule2, localBoolean2);
                  } else if (localBoolean != localBoolean2) {
                     this.k.put(localModule2, localBoolean2);

                     for (HudWidget localHudWidget : this.j) {
                        if (localHudWidget instanceof ModuleToggleWidget) {
                           ((ModuleToggleWidget)localHudWidget).b(localModule2);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private float[] f() {
      float localFloat = 0.4F;
      String localString = "Zyren";
      float localFloat2 = FontRegistry.a.a(localString, (double)localFloat);
      localFloat2 += FontRegistry.a.a(" · ", (double)localFloat);
      localFloat2 += FontRegistry.a.a(this.h(), (double)localFloat);
      localFloat2 += FontRegistry.a.a(" · ", (double)localFloat);
      localFloat2 += FontRegistry.a.a(this.j(), (double)localFloat);
      localFloat2 += FontRegistry.a.a(" to ", (double)localFloat);
      localFloat2 += FontRegistry.a.a(this.i(), (double)localFloat);
      localFloat2 += FontRegistry.a.a(" · ", (double)localFloat);
      localFloat2 += FontRegistry.a.a(this.g(), (double)localFloat);
      return new float[]{localFloat2 + 40.0F, (float)FontRegistry.a.a(false, (double)localFloat) + 10.0F};
   }

   private void b(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2) {
      float localFloat = 0.4F;
      float localFloat2 = paramFloat2 + (this.g.c - (float)FontRegistry.a.a(false, (double)localFloat)) / 2.0F;
      ArrayList localArrayList = new ArrayList();
      ArrayList localArrayList2 = new ArrayList();
      localArrayList.add("Zyren");
      localArrayList2.add(c);
      localArrayList.add(" · ");
      localArrayList2.add(-1);
      localArrayList.add(this.h());
      localArrayList2.add(-1);
      localArrayList.add(" · ");
      localArrayList2.add(-1);
      localArrayList.add(this.j());
      localArrayList2.add(d);
      localArrayList.add(" to ");
      localArrayList2.add(-1);
      localArrayList.add(this.i());
      localArrayList2.add(-1);
      localArrayList.add(" · ");
      localArrayList2.add(-1);
      localArrayList.add(this.g());
      localArrayList2.add(-1);
      float localFloat3 = 0.0F;

      for (String localString : (Iterable<String>)localArrayList) {
         localFloat3 += FontRegistry.a.a(localString, (double)localFloat);
      }

      float localFloat4 = paramFloat + (this.f.c - localFloat3) / 2.0F;

      for (int index = 0; index < localArrayList.size(); index++) {
         String localString2 = (String)localArrayList.get(index);
         FontRegistry.a.a(paramGuiGraphics, localString2, (double)localFloat4, (double)localFloat2, new Color((Integer)localArrayList2.get(index), true), true, (double)localFloat);
         localFloat4 += FontRegistry.a.a(localString2, (double)localFloat);
      }
   }

   private String g() {
      return client.getFps() + " FPS";
   }

   private String h() {
      return client.player == null ? "Player" : client.player.getGameProfile().name();
   }

   private String i() {
      try {
         if (client.getCurrentServer() != null) {
            String localString = client.getCurrentServer().ip;
            if (localString != null && !localString.isEmpty()) {
               return localString;
            }
         }
      } catch (Throwable caughtThrowable) {
      }

      return "SinglePlayer";
   }

   private String j() {
      if (client.player != null && client.player.connection != null) {
         try {
            for (PlayerInfo localPlayerInfo : client.player.connection.getOnlinePlayers()) {
               if (localPlayerInfo.getProfile().id().equals(client.player.getUUID())) {
                  int localInt = localPlayerInfo.getLatency();
                  return (localInt < 0 ? 0 : localInt) + "ms";
               }
            }
         } catch (Throwable caughtThrowable) {
         }

         return "0ms";
      } else {
         return "0ms";
      }
   }
}


