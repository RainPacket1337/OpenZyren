package a;

import net.minecraft.world.phys.Vec3;

class NameTagData {
   private final String a;
   private final double b;
   private final double c;
   private final double d;
   private final Vec3 e;
   private final ClientVector2 screenPosition;

   public String a() {
      return this.a;
   }

   public double b() {
      return this.b;
   }

   public double c() {
      return this.c;
   }

   public double d() {
      return this.d;
   }

   public Vec3 e() {
      return this.e;
   }

   public ClientVector2 getScreenPosition() {
      return this.screenPosition;
   }

   @Override
   public boolean equals(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (!(paramObject instanceof NameTagData localNameTagData)) {
         return false;
      } else if (!localNameTagData.a(this)) {
         return false;
      } else if (Double.compare(this.b(), localNameTagData.b()) != 0) {
         return false;
      } else if (Double.compare(this.c(), localNameTagData.c()) != 0) {
         return false;
      } else if (Double.compare(this.d(), localNameTagData.d()) != 0) {
         return false;
      } else {
         String localString = this.a();
         String localString2 = localNameTagData.a();
         if (localString == null ? localString2 == null : localString.equals(localString2)) {
            Vec3 localVec3 = this.e();
            Vec3 localVec32 = localNameTagData.e();
            if (localVec3 == null ? localVec32 == null : localVec3.equals(localVec32)) {
               ClientVector2 localClientVector2 = this.getScreenPosition();
               ClientVector2 localClientVector22 = localNameTagData.getScreenPosition();
               return localClientVector2 == null ? localClientVector22 == null : localClientVector2.equals(localClientVector22);
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   protected boolean a(Object paramObject) {
      return paramObject instanceof NameTagData;
   }

   @Override
   public int hashCode() {
      byte localByte = 59;
      int localInt = 1;
      long localLong = Double.doubleToLongBits(this.b());
      localInt = localInt * 59 + (int)(localLong >>> 32 ^ localLong);
      long localLong2 = Double.doubleToLongBits(this.c());
      localInt = localInt * 59 + (int)(localLong2 >>> 32 ^ localLong2);
      long localLong3 = Double.doubleToLongBits(this.d());
      localInt = localInt * 59 + (int)(localLong3 >>> 32 ^ localLong3);
      String localString = this.a();
      localInt = localInt * 59 + (localString == null ? 43 : localString.hashCode());
      Vec3 localVec3 = this.e();
      localInt = localInt * 59 + (localVec3 == null ? 43 : localVec3.hashCode());
      ClientVector2 localClientVector2 = this.getScreenPosition();
      return localInt * 59 + (localClientVector2 == null ? 43 : localClientVector2.hashCode());
   }

   @Override
   public String toString() {
      return "NameTags.NameTagData(displayName="
         + this.a()
         + ", health="
         + this.b()
         + ", maxHealth="
         + this.c()
         + ", absorption="
         + this.d()
         + ", position="
         + this.e()
         + ", render="
         + this.getScreenPosition()
         + ")";
   }

   public NameTagData(String paramString, double paramDouble, double paramDouble2, double paramDouble3, Vec3 paramVec3, ClientVector2 paramClientVector2) {
      this.a = paramString;
      this.b = paramDouble;
      this.c = paramDouble2;
      this.d = paramDouble3;
      this.e = paramVec3;
      this.screenPosition = paramClientVector2;
   }
}
