package a;

public class Notification {
   public static byte[] a;
   private NotificationLevel level;
   private String message;
   private long maxAge;
   private long createdAt = System.currentTimeMillis();
   private AnimatedFloat widthAnimation = new AnimatedFloat(0.0F);
   private AnimatedFloat positionAnimation = new AnimatedFloat(0.0F);

   public Notification(NotificationLevel paramNotificationLevel, String paramString, long paramLong) {
      this.level = paramNotificationLevel;
      this.message = paramString;
      this.maxAge = paramLong;
   }

   public float a() {
      float localFloat = FontRegistry.c.a(this.message, 0.35);
      return localFloat + 12.0F;
   }

   public float b() {
      return 24.0F;
   }

   public NotificationLevel getLevel() {
      return this.level;
   }

   public String getMessage() {
      return this.message;
   }

   public long getMaxAge() {
      return this.maxAge;
   }

   public long getCreatedAt() {
      return this.createdAt;
   }

   public AnimatedFloat getWidthAnimation() {
      return this.widthAnimation;
   }

   public AnimatedFloat getPositionAnimation() {
      return this.positionAnimation;
   }

   public void setLevel(NotificationLevel paramNotificationLevel) {
      this.level = paramNotificationLevel;
   }

   public void setMessage(String paramString) {
      this.message = paramString;
   }

   public void setMaxAge(long paramLong) {
      this.maxAge = paramLong;
   }

   public void setCreatedAt(long paramLong) {
      this.createdAt = paramLong;
   }

   public void setWidthAnimation(AnimatedFloat paramAnimatedFloat) {
      this.widthAnimation = paramAnimatedFloat;
   }

   public void setPositionAnimation(AnimatedFloat paramAnimatedFloat) {
      this.positionAnimation = paramAnimatedFloat;
   }

   @Override
   public boolean equals(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (paramObject instanceof Notification localNotification) {
         if (!localNotification.a(this)) {
            return false;
         } else if (this.getMaxAge() != localNotification.getMaxAge()) {
            return false;
         } else if (this.getCreatedAt() != localNotification.getCreatedAt()) {
            return false;
         } else {
            NotificationLevel localNotificationLevel = this.getLevel();
            NotificationLevel localNotificationLevel2 = localNotification.getLevel();
            if (localNotificationLevel == null ? localNotificationLevel2 == null : localNotificationLevel.equals(localNotificationLevel2)) {
               String localString = this.getMessage();
               String localString2 = localNotification.getMessage();
               if (localString == null ? localString2 == null : localString.equals(localString2)) {
                  AnimatedFloat localAnimatedFloat = this.getWidthAnimation();
                  AnimatedFloat localAnimatedFloat2 = localNotification.getWidthAnimation();
                  if (localAnimatedFloat == null ? localAnimatedFloat2 == null : localAnimatedFloat.equals(localAnimatedFloat2)) {
                     AnimatedFloat localAnimatedFloat3 = this.getPositionAnimation();
                     AnimatedFloat localAnimatedFloat4 = localNotification.getPositionAnimation();
                     return localAnimatedFloat3 == null ? localAnimatedFloat4 == null : localAnimatedFloat3.equals(localAnimatedFloat4);
                  } else {
                     return false;
                  }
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
      return paramObject instanceof Notification;
   }

   @Override
   public int hashCode() {
      byte localByte = 59;
      int localInt = 1;
      long localLong = this.getMaxAge();
      localInt = localInt * 59 + (int)(localLong >>> 32 ^ localLong);
      long localLong2 = this.getCreatedAt();
      localInt = localInt * 59 + (int)(localLong2 >>> 32 ^ localLong2);
      NotificationLevel localNotificationLevel = this.getLevel();
      localInt = localInt * 59 + (localNotificationLevel == null ? 43 : localNotificationLevel.hashCode());
      String localString = this.getMessage();
      localInt = localInt * 59 + (localString == null ? 43 : localString.hashCode());
      AnimatedFloat localAnimatedFloat = this.getWidthAnimation();
      localInt = localInt * 59 + (localAnimatedFloat == null ? 43 : localAnimatedFloat.hashCode());
      AnimatedFloat localAnimatedFloat2 = this.getPositionAnimation();
      return localInt * 59 + (localAnimatedFloat2 == null ? 43 : localAnimatedFloat2.hashCode());
   }

   @Override
   public String toString() {
      return "Notification(level="
         + this.getLevel()
         + ", message="
         + this.getMessage()
         + ", maxAge="
         + this.getMaxAge()
         + ", createTime="
         + this.getCreatedAt()
         + ", widthTimer="
         + this.getWidthAnimation()
         + ", heightTimer="
         + this.getPositionAnimation()
         + ")";
   }
}
