package a;

import net.minecraft.world.phys.Vec3;

public class RotationData {
   private final Vec3 a;
   private final Vec3 b;
   private final double c;
   private final ClientVector2 screenPosition;

   public RotationData(Vec3 paramVec3, Vec3 paramVec32, double paramDouble, ClientVector2 paramClientVector2) {
      this.a = paramVec3;
      this.b = paramVec32;
      this.c = paramDouble;
      this.screenPosition = paramClientVector2;
   }

   public Vec3 a() {
      return this.a;
   }

   public Vec3 b() {
      return this.b;
   }

   public double c() {
      return this.c;
   }

   public ClientVector2 getScreenPosition() {
      return this.screenPosition;
   }

   @Override
   public boolean equals(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (!(paramObject instanceof RotationData localRotationData)) {
         return false;
      } else if (!localRotationData.a(this)) {
         return false;
      } else if (Double.compare(this.c(), localRotationData.c()) != 0) {
         return false;
      } else {
         Vec3 localVec3 = this.a();
         Vec3 localVec32 = localRotationData.a();
         if (localVec3 == null ? localVec32 == null : localVec3.equals(localVec32)) {
            Vec3 localVec33 = this.b();
            Vec3 localVec34 = localRotationData.b();
            if (localVec33 == null ? localVec34 == null : localVec33.equals(localVec34)) {
               ClientVector2 localClientVector2 = this.getScreenPosition();
               ClientVector2 localClientVector22 = localRotationData.getScreenPosition();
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
      return paramObject instanceof RotationData;
   }

   @Override
   public int hashCode() {
      byte localByte = 59;
      int localInt = 1;
      long localLong = Double.doubleToLongBits(this.c());
      localInt = localInt * 59 + (int)(localLong >>> 32 ^ localLong);
      Vec3 localVec3 = this.a();
      localInt = localInt * 59 + (localVec3 == null ? 43 : localVec3.hashCode());
      Vec3 localVec32 = this.b();
      localInt = localInt * 59 + (localVec32 == null ? 43 : localVec32.hashCode());
      ClientVector2 localClientVector2 = this.getScreenPosition();
      return localInt * 59 + (localClientVector2 == null ? 43 : localClientVector2.hashCode());
   }

   @Override
   public String toString() {
      return "RotationUtils.Data(eye=" + this.a() + ", hitVec=" + this.b() + ", distance=" + this.c() + ", rotation=" + this.getScreenPosition() + ")";
   }
}
