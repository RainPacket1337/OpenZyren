package a;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ServerboundPongPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "Stuck",
   c = "Stuck in air!",
   d = ModuleCategory.MOVEMENT
)
public class StuckModule extends Module {
   int m = 0;
   Packet<?> o;
   float p;
   float q;
   boolean r = false;
   Queue<ServerboundPongPacket> s = new ConcurrentLinkedQueue<>();

   @Override
   public void e() {
      this.m = 0;
      this.o = null;
      this.p = cP__6350.c.a;
      this.q = cP__6350.c.b;
      this.r = false;
   }

   @Override
   public void a(boolean var1) {
      if (b.player != null) {
         if (var1) {
            super.a(true);
         } else if (this.m == 3) {
            super.a(false);
         } else {
            this.r = true;
         }
      }
   }

   @b
   public void a(Z__5a var1) {
      Module var2 = NavenClient.b().h().a(ScaffoldModule.class);
      if (var2.m()) {
         var2.g();
      } else if (var1.c() == n__6e.PRE) {
         b.player.setDeltaMovement(0.0, 0.0, 0.0);
         if (this.m == 1) {
            this.m = 2;
            float var3 = b.player.getYRot();
            float var4 = b.player.getXRot();
            if (this.c() && (this.p != var3 || this.q != var4)) {
               bk__626b.a(new Rot(var3, var4, b.player.onGround(), b.player.horizontalCollision));

               while (!this.s.isEmpty()) {
                  bk__626b.a((Packet<?>)this.s.poll());
               }

               this.p = var3;
               this.q = var4;
            }

            bk__626b.a(this.o);
         }

         if (this.r) {
            bk__626b.a(new Pos(b.player.getX() + 1337.0, b.player.getY(), b.player.getZ() + 1337.0, b.player.onGround(), b.player.horizontalCollision));

            while (!this.s.isEmpty()) {
               bk__626b.a((Packet<?>)this.s.poll());
            }

            this.r = false;
         }
      }
   }

   private static boolean a(ItemStack var0) {
      return var0.is(Items.MUSHROOM_STEW) || var0.is(Items.RABBIT_STEW) || var0.is(Items.BEETROOT_SOUP) || var0.is(Items.SUSPICIOUS_STEW);
   }

   private boolean c() {
      if (this.o instanceof ServerboundUseItemPacket var1) {
         ItemStack var5 = b.player.getItemInHand(var1.getHand());
         return !a(var5) && !(var5.getItem() instanceof BowItem);
      } else {
         return this.o instanceof ServerboundPlayerActionPacket var4
            ? var4.getAction() == Action.RELEASE_USE_ITEM && b.player.getUseItem().getItem() instanceof BowItem
            : false;
      }
   }

   @b
   public void a(cz__637a var1) {
      var1.a(0.0F);
      var1.b(0.0F);
      var1.a(false);
      var1.b(false);
   }

   @b
   public void a(df__6466 var1) {
      this.m = 3;
      this.o = null;
      this.g();
   }

   @b(1)
   public void a(V__56 var1) {
      if (var1.e() instanceof ServerboundMovePlayerPacket) {
         var1.a(true);
      } else if (var1.e() instanceof ServerboundPongPacket) {
         this.s.offer((ServerboundPongPacket)var1.e());
         var1.a(true);
      } else if (var1.e() instanceof ServerboundUseItemPacket || var1.e() instanceof ServerboundPlayerActionPacket) {
         this.o = var1.e();
         this.m = 1;
         var1.a(true);
      } else if (var1.e() instanceof ClientboundPlayerPositionPacket) {
         while (!this.s.isEmpty()) {
            bk__626b.a((Packet<?>)this.s.poll());
         }

         this.m = 3;
         this.g();
      }
   }
}
