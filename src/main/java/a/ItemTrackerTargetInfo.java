package a;

import java.util.Set;
import net.minecraft.client.player.AbstractClientPlayer;

class ItemTrackerTargetInfo {
   AbstractClientPlayer a;
   ClientVector2 screenPosition;
   Set<String> c;

   public AbstractClientPlayer a() {
      return this.a;
   }

   public ClientVector2 getScreenPosition() {
      return this.screenPosition;
   }

   public Set<String> c() {
      return this.c;
   }

   public void a(AbstractClientPlayer paramAbstractClientPlayer) {
      this.a = paramAbstractClientPlayer;
   }

   public void setScreenPosition(ClientVector2 paramClientVector2) {
      this.screenPosition = paramClientVector2;
   }

   public void a(Set<String> paramSet) {
      this.c = paramSet;
   }

   @Override
   public boolean equals(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (paramObject instanceof ItemTrackerTargetInfo localItemTrackerTargetInfo) {
         if (!localItemTrackerTargetInfo.a(this)) {
            return false;
         } else {
            AbstractClientPlayer localAbstractClientPlayer = this.a();
            AbstractClientPlayer localAbstractClientPlayer2 = localItemTrackerTargetInfo.a();
            if (localAbstractClientPlayer == null ? localAbstractClientPlayer2 == null : localAbstractClientPlayer.equals(localAbstractClientPlayer2)) {
               ClientVector2 localClientVector2 = this.getScreenPosition();
               ClientVector2 localClientVector22 = localItemTrackerTargetInfo.getScreenPosition();
               if (localClientVector2 == null ? localClientVector22 == null : localClientVector2.equals(localClientVector22)) {
                  Set localSet = this.c();
                  Set localSet2 = localItemTrackerTargetInfo.c();
                  return localSet == null ? localSet2 == null : localSet.equals(localSet2);
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   protected boolean a(Object paramObject) {
      return paramObject instanceof ItemTrackerTargetInfo;
   }

   @Override
   public int hashCode() {
      byte localByte = 59;
      int localInt = 1;
      AbstractClientPlayer localAbstractClientPlayer = this.a();
      localInt = localInt * 59 + (localAbstractClientPlayer == null ? 43 : localAbstractClientPlayer.hashCode());
      ClientVector2 localClientVector2 = this.getScreenPosition();
      localInt = localInt * 59 + (localClientVector2 == null ? 43 : localClientVector2.hashCode());
      Set localSet = this.c();
      return localInt * 59 + (localSet == null ? 43 : localSet.hashCode());
   }

   @Override
   public String toString() {
      return "ItemTracker.TargetInfo(player=" + this.a() + ", position=" + this.getScreenPosition() + ", description=" + this.c() + ")";
   }

   public ItemTrackerTargetInfo(AbstractClientPlayer paramAbstractClientPlayer, ClientVector2 paramClientVector2, Set<String> paramSet) {
      this.a = paramAbstractClientPlayer;
      this.screenPosition = paramClientVector2;
      this.c = paramSet;
   }
}
