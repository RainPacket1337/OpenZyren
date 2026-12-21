package tech.mixin.accessors;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({Minecraft.class})
public interface MinecraftAccessor {
   @Accessor
   void setRightClickDelay(int paramInt);

   @Accessor
   void setMissTime(int paramInt);
}
