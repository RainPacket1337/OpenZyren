package tech.mixin.accessors;

import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({LocalPlayer.class})
public interface LocalPlayerAccessor {
   @Accessor
   boolean isWasSprinting();

   @Accessor("yRotLast")
   float getYRotLast();

   @Accessor("xRotLast")
   float getXRotLast();

   @Accessor("xRotLast")
   void setXRotLast(float paramFloat);

   @Accessor("yRotLast")
   void setYRotLast(float paramFloat);
}
