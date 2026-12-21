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

public class FakeRemotePlayer extends RemotePlayer {
   private final AbstractClientPlayer a;

   public FakeRemotePlayer(AbstractClientPlayer paramAbstractClientPlayer) {
      super(Minecraft.getInstance().level, new GameProfile(UUID.randomUUID(), "Real Position"));
      this.a = paramAbstractClientPlayer;
      this.copyPosition(paramAbstractClientPlayer);
      this.noPhysics = true;
      this.yRotO = this.getYRot();
      this.xRotO = this.getXRot();
      this.yHeadRot = paramAbstractClientPlayer.yHeadRot;
      this.yBodyRot = paramAbstractClientPlayer.yBodyRot;
      this.yHeadRotO = this.yHeadRot;
      this.yBodyRotO = this.yBodyRot;
      Byte localByte = (Byte)paramAbstractClientPlayer.getEntityData().get(Player.DATA_PLAYER_MODE_CUSTOMISATION);
      this.entityData.set(Player.DATA_PLAYER_MODE_CUSTOMISATION, localByte);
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
      Texture localTexture = this.a.getSkin().cape();
      return localTexture != null ? localTexture.texturePath() : null;
   }

   public PlayerSkin getSkin() {
      return this.a.getSkin();
   }
}
