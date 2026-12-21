package a;

public class FallFlyingPitchEvent implements Event {
   private float pitch;

   public void setPitch(float paramFloat) {
      this.pitch = paramFloat;
   }

   public float getPitch() {
      return this.pitch;
   }

   public FallFlyingPitchEvent(float paramFloat) {
      this.pitch = paramFloat;
   }
}
