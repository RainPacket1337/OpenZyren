package a;

public class AnimatedFloat {
   public float a;
   public float b = 0.4F;
   public float c;

   public AnimatedFloat(float paramFloat) {
      this.a = paramFloat;
      this.c = paramFloat;
   }

   public AnimatedFloat(float paramFloat, float paramFloat2) {
      this.a = paramFloat;
      this.c = paramFloat2;
   }

   public AnimatedFloat(float paramFloat, float paramFloat2, float paramFloat3) {
      this.a = paramFloat;
      this.b = paramFloat3;
      this.c = paramFloat2;
   }

   public void a(boolean paramBoolean) {
      this.c = AnimationStep.a(this.c, paramBoolean ? this.a : 0.0F, Math.max(10.0F, Math.abs(this.c - (paramBoolean ? this.a : 0.0F)) * 40.0F) * this.b);
   }

   public boolean b(boolean paramBoolean) {
      return paramBoolean ? this.c == this.a : this.c == 0.0F;
   }
}
