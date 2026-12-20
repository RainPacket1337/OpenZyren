package a;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.core.ClientAsset.Texture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerSkin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class en extends RemotePlayer {
   private final AbstractClientPlayer a;

   public en(AbstractClientPlayer var1) {
      super(Minecraft.getInstance().level, new GameProfile(UUID.randomUUID(), "Real Position"));
      this.a = var1;
      this.copyPosition(var1);
      this.noPhysics = true;
      this.yRotO = this.getYRot();
      this.xRotO = this.getXRot();
      this.yHeadRot = var1.yHeadRot;
      this.yBodyRot = var1.yBodyRot;
      this.yHeadRotO = this.yHeadRot;
      this.yBodyRotO = this.yBodyRot;
      Byte var2 = (Byte)var1.getEntityData().get(Player.DATA_PLAYER_MODE_CUSTOMISATION);
      this.entityData.set(Player.DATA_PLAYER_MODE_CUSTOMISATION, var2);
   }

   public boolean a() {
      return true;
   }

   @NotNull
   public ResourceLocation b() {
      return this.a.getSkin().body().texturePath();
   }

   public boolean c() {
      return this.a.getSkin().cape() != null;
   }

   @Nullable
   public ResourceLocation d() {
      Texture var1 = this.a.getSkin().cape();
      return var1 != null ? var1.texturePath() : null;
   }

   public PlayerSkin getSkin() {
      return this.a.getSkin();
   }
}
