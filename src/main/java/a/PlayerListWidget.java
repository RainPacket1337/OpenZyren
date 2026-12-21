package a;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.PlayerInfo;

public class PlayerListWidget implements HudWidget {
   private static final Minecraft client = Minecraft.getInstance();
   private boolean c;
   private final AnimatedFloat animation = new AnimatedFloat(0.0F, 0.0F, 0.3F);

   @Override
   public int b() {
      return 180;
   }

   @Override
   public boolean c() {
      IslandModule localIslandModule = IslandModule.c();
      if (localIslandModule != null && localIslandModule.isEnabled()) {
         boolean localBoolean = client.options != null && client.options.keyPlayerList.isDown();
         this.animation.a = localBoolean ? 1.0F : 0.0F;
         this.animation.a(true);
         if (this.animation.c < 0.01F) {
            this.c = false;
            return false;
         } else {
            this.c = true;
            return true;
         }
      } else {
         this.c = false;
         return false;
      }
   }

   private List<PlayerInfo> a() {
      ArrayList<PlayerInfo> localArrayList = new ArrayList<>();
      if (client.player != null && client.player.connection != null) {
         localArrayList.addAll(client.player.connection.getOnlinePlayers());
         localArrayList.sort(Comparator.comparing(paramPlayerInfo -> paramPlayerInfo.getProfile().name(), String::compareToIgnoreCase));
         return localArrayList;
      } else {
         return localArrayList;
      }
   }

   private int b(int paramInt) {
      if (paramInt <= 20) {
         return 1;
      } else if (paramInt <= 40) {
         return 2;
      } else {
         return paramInt <= 60 ? 3 : 4;
      }
   }

   private float b(List<PlayerInfo> paramList) {
      float localFloat = 0.0F;

      for (PlayerInfo localPlayerInfo : paramList) {
         float localFloat2 = FontRegistry.a.a(localPlayerInfo.getProfile().name(), 0.4) + 34.0F;
         localFloat = Math.max(localFloat, localFloat2);
      }

      return Math.max(70.0F, localFloat);
   }

   @Override
   public void b(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2) {
      if (this.c && client.player != null && client.player.connection != null) {
         List localList = this.a();
         if (!localList.isEmpty()) {
            float localFloat = this.animation.c;
            int localInt = this.b(localList.size());
            int localInt2 = (localList.size() + localInt - 1) / localInt;
            float localFloat2 = 10.0F;
            float localFloat3 = this.b(localList);
            float localFloat4 = (float)FontRegistry.a.a(true, 0.4);
            float localFloat5 = paramFloat + localFloat2;
            float localFloat6 = paramFloat2 + localFloat2;
            int localInt3 = (int)(255.0F * localFloat) << 24 | 16777215;

            for (int index = 0; index < localList.size(); index++) {
               PlayerInfo localPlayerInfo = (PlayerInfo)localList.get(index);
               int localInt4 = index / localInt2;
               int localInt5 = index % localInt2;
               float localFloat7 = localFloat5 + (float)localInt4 * (localFloat3 + 8.0F);
               float localFloat8 = localFloat6 + (float)localInt5 * (localFloat4 + 2.0F);
               String localString = localPlayerInfo.getProfile().name();
               if (localString.length() > 16) {
                  localString = localString.substring(0, 16);
               }

               FontRegistry.a.a(paramGuiGraphics, localString, (double)localFloat7, (double)localFloat8, new Color(localInt3, true), true, 0.4);
               int localInt6 = localPlayerInfo.getLatency();
               String localString2 = localInt6 + "ms";
               Color localColor = localInt6 < 0
                  ? new Color(120, 120, 120, (int)(255.0F * localFloat))
                  : (
                     localInt6 <= 80
                        ? new Color(80, 220, 80, (int)(255.0F * localFloat))
                        : (localInt6 <= 150 ? new Color(240, 210, 70, (int)(255.0F * localFloat)) : new Color(240, 80, 80, (int)(255.0F * localFloat)))
                  );
               float localFloat9 = FontRegistry.a.a(localString2, 0.35);
               FontRegistry.a.a(paramGuiGraphics, localString2, (double)(localFloat7 + localFloat3 - localFloat9 - 2.0F), (double)(localFloat8 + 1.0F), localColor, true, 0.35);
            }
         }
      }
   }

   @Override
   public float d() {
      List localList = this.a();
      int localInt = this.b(localList.size());
      return this.b(localList) * (float)localInt + 8.0F * (float)(localInt - 1) + 20.0F;
   }

   @Override
   public float e() {
      List localList = this.a();
      int localInt = this.b(localList.size());
      int localInt2 = Math.max(1, (localList.size() + localInt - 1) / localInt);
      return (float)localInt2 * ((float)FontRegistry.a.a(true, 0.4) + 2.0F) + 20.0F;
   }
}

