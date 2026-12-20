package a;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundBlockEventPacket;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "ChestESP",
   c = "Highlights chests",
   d = ModuleCategory.RENDER
)
public class ChestESPModule extends Module {
   private static final float[] m = new float[]{0.0F, 0.8F, 0.0F};
   private static final float[] o = new float[]{0.8F, 0.0F, 0.0F};
   private final List<BlockPos> p = new CopyOnWriteArrayList<>();
   private final List<AABB> q = new CopyOnWriteArrayList<>();

   @b
   public void a(df__6466 var1) {
      this.p.clear();
   }

   @b
   public void a(V__56 var1) {
      if (var1.c() == n__6e.RECEIVE && var1.e() instanceof ClientboundBlockEventPacket) {
         ClientboundBlockEventPacket var2 = (ClientboundBlockEventPacket)var1.e();
         if ((var2.getBlock() == Blocks.CHEST || var2.getBlock() == Blocks.TRAPPED_CHEST) && var2.getB0() == 1 && var2.getB1() == 1) {
            this.p.add(var2.getPos());
         }
      }
   }

   @b
   public void a(Z__5a var1) {
      if (var1.c() == n__6e.PRE) {
         ArrayList var2 = b6.a().collect(Collectors.toCollection(ArrayList::new));
         this.q.clear();

         for (BlockEntity var4 : (Iterable<BlockEntity>)var2) {
            if (var4 instanceof ChestBlockEntity) {
               ChestBlockEntity var5 = (ChestBlockEntity)var4;
               AABB var6 = this.a(var5);
               if (var6 != null) {
                  this.q.add(var6);
               }
            }
         }
      }
   }

   private AABB a(ChestBlockEntity var1) {
      BlockState var2 = var1.getBlockState();
      if (!var2.hasProperty(ChestBlock.TYPE)) {
         return null;
      } else {
         ChestType var3 = (ChestType)var2.getValue(ChestBlock.TYPE);
         if (var3 == ChestType.LEFT) {
            return null;
         } else {
            BlockPos var4 = var1.getBlockPos();
            AABB var5 = bj__626a.a(var4);
            if (var3 != ChestType.SINGLE) {
               BlockPos var6 = var4.relative(ChestBlock.getConnectedDirection(var2));
               if (bj__626a.d(var6)) {
                  AABB var7 = bj__626a.a(var6);
                  var5 = var5.minmax(var7);
               }
            }

            return var5;
         }
      }
   }

   @b
   public void a(bv__6276 var1) {
      PoseStack var2 = var1.b();
      var2.pushPose();
      Vec3 var3 = dK__644b.b();

      for (AABB var5 : this.q) {
         BlockPos var6 = BlockPos.containing(var5.minX, var5.minY, var5.minZ);
         float[] var7 = this.p.contains(var6) ? o : m;
         AABB var8 = var5.move(-var3.x, -var3.y, -var3.z);
         F__46.a(var2, var8, var7[0], var7[1], var7[2], 0.25F);
      }

      var2.popPose();
   }
}

