package a;

import java.util.Optional;
import java.util.stream.StreamSupport;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "CrystalAura",
   d = ModuleCategory.COMBAT,
   c = "Automatically attacks end crystals"
)
public class CrystalAuraModule extends Module {
   public static bh__6268 m;
   private Entity o;
   cl__636c p = cI__6349.a(this, "Attack on Packet (Danger)").a(false).a().c();

   @b
   public void a(V__56 var1) {
      if (var1.c() == n__6e.RECEIVE && var1.e() instanceof ClientboundAddEntityPacket && this.p.l()) {
         ClientboundAddEntityPacket var2 = (ClientboundAddEntityPacket)var1.e();
         if (var2.getType() == EntityType.END_CRYSTAL) {
            EndCrystal var3 = new EndCrystal(b.level, var2.getX(), var2.getY(), var2.getZ());
            var3.setId(var2.getId());
            if (b.player.distanceTo(var3) <= 4.0F) {
               bh__6268 var4 = dG__6447.c(var3);
               b.getConnection()
                  .send(new PosRot(b.player.getX(), b.player.getY(), b.player.getZ(), var4.c(), var4.d(), b.player.onGround(), b.player.horizontalCollision));
               L__4c.a(CrystalAuraModule::c);
               float var5 = b.player.getYRot();
               float var6 = b.player.getXRot();
               b.player.setYRot(cP__6350.c.a);
               b.player.setXRot(cP__6350.c.b);
               b.getConnection().send(ServerboundInteractPacket.createAttackPacket(var3, false));
               b.player.swing(InteractionHand.MAIN_HAND);
               b.player.setYRot(var5);
               b.player.setXRot(var6);
            }
         }
      }
   }

   @b
   public void a(dQ__6451 var1) {
      if (var1.a() == n__6e.PRE && b.player != null && b.level != null) {
         Optional var2 = StreamSupport.<Entity>stream(b.level.entitiesForRendering().spliterator(), true).filter(CrystalAuraModule::a).findAny();
         m = null;
         if (var2.isPresent()) {
            Entity var3 = (Entity)var2.get();
            bh__6268 var4 = dG__6447.c(var3);
            double var5 = dG__6447.a(var3, var4);
            if (var5 <= 3.0) {
               m = var4;
               this.o = var3;
            }
         }
      }
   }

   @b
   public void a(X__58 var1) {
      if (this.o != null) {
         float var2 = b.player.getYRot();
         float var3 = b.player.getXRot();
         b.player.setYRot(m.a);
         b.player.setXRot(m.b);
         b.getConnection().send(ServerboundInteractPacket.createAttackPacket(this.o, false));
         b.player.swing(InteractionHand.MAIN_HAND);
         b.player.setYRot(var2);
         b.player.setXRot(var3);
         this.o = null;
      }
   }

   private static boolean a(Entity var0) {
      return var0 instanceof EndCrystal;
   }

   private static Packet c(int var0) {
      return new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, var0, b.player.getYRot(), b.player.getXRot());
   }
}
