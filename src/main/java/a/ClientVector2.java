package a;

public class ClientVector2 {
   public float x;
   public float y;

   public ClientVector2() {
   }

   public ClientVector2(float paramFloat, float paramFloat2) {
      this.a(paramFloat, paramFloat2);
   }

   public static float a(ClientVector2 paramClientVector2, ClientVector2 paramClientVector22) {
      return paramClientVector2.x * paramClientVector22.x + paramClientVector2.y * paramClientVector22.y;
   }

   public static float b(ClientVector2 paramClientVector2, ClientVector2 paramClientVector22) {
      float localFloat = a(paramClientVector2, paramClientVector22) / (paramClientVector2.a() * paramClientVector22.a());
      if (localFloat < -1.0F) {
         localFloat = -1.0F;
      } else if (localFloat > 1.0F) {
         localFloat = 1.0F;
      }

      return (float)Math.acos((double)localFloat);
   }

   public static ClientVector2 a(ClientVector2 paramClientVector2, ClientVector2 paramClientVector22, ClientVector2 paramClientVector23) {
      if (paramClientVector23 == null) {
         return new ClientVector2(paramClientVector2.x + paramClientVector22.x, paramClientVector2.y + paramClientVector22.y);
      } else {
         paramClientVector23.a(paramClientVector2.x + paramClientVector22.x, paramClientVector2.y + paramClientVector22.y);
         return paramClientVector23;
      }
   }

   public static ClientVector2 b(ClientVector2 paramClientVector2, ClientVector2 paramClientVector22, ClientVector2 paramClientVector23) {
      if (paramClientVector23 == null) {
         return new ClientVector2(paramClientVector2.x - paramClientVector22.x, paramClientVector2.y - paramClientVector22.y);
      } else {
         paramClientVector23.a(paramClientVector2.x - paramClientVector22.x, paramClientVector2.y - paramClientVector22.y);
         return paramClientVector23;
      }
   }

   public void a(float paramFloat, float paramFloat2) {
      this.x = paramFloat;
      this.y = paramFloat2;
   }

   public final float a() {
      return (float)Math.sqrt((double)this.b());
   }

   public float b() {
      return this.x * this.x + this.y * this.y;
   }

   public ClientVector2 b(float paramFloat, float paramFloat2) {
      this.x += paramFloat;
      this.y += paramFloat2;
      return this;
   }

   public ClientVector2 a(ClientVector2 paramClientVector2) {
      if (paramClientVector2 == null) {
         paramClientVector2 = new ClientVector2();
      }

      paramClientVector2.x = -this.x;
      paramClientVector2.y = -this.y;
      return paramClientVector2;
   }

   public ClientVector2 b(ClientVector2 paramClientVector2) {
      float localFloat = this.a();
      if (paramClientVector2 == null) {
         paramClientVector2 = new ClientVector2(this.x / localFloat, this.y / localFloat);
      } else {
         paramClientVector2.a(this.x / localFloat, this.y / localFloat);
      }

      return paramClientVector2;
   }

   @Override
   public String toString() {
      return "Vector2f[" + this.x + ", " + this.y + "]";
   }

   public final float getX() {
      return this.x;
   }

   public final void setX(float paramFloat) {
      this.x = paramFloat;
   }

   public final float getY() {
      return this.y;
   }

   public final void setY(float paramFloat) {
      this.y = paramFloat;
   }

   @Override
   public boolean equals(Object paramObject) {
      if (this == paramObject) {
         return true;
      } else if (paramObject == null) {
         return false;
      } else if (this.getClass() != paramObject.getClass()) {
         return false;
      } else {
         ClientVector2 localClientVector2 = (ClientVector2)paramObject;
         return this.x == localClientVector2.x && this.y == localClientVector2.y;
      }
   }
}
