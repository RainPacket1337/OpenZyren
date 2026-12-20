package a;

import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import tech.naven.c.a.b;

public class cP__6350 {
   private static final Minecraft b = Minecraft.getInstance();
   public static bh__6268 c;
   public static bh__6268 d;
   public static bh__6268 e;
   public static bh__6268 f;
   public static boolean g = false;

   public static void a(bh__6268 var0) {
      c = var0;
   }

   @b
   public void a(df__6466 var1) {
      d = null;
      c = null;
   }

   @b(4)
   public void a(dQ__6451 var1) {
      if (var1.a() == n__6e.PRE && b.player != null) {
         KillAuraModule var3 = (KillAuraModule)NavenClient.b().h().a(KillAuraModule.class);
         ScaffoldModule var4 = (ScaffoldModule)NavenClient.b().h().a(ScaffoldModule.class);
         CrystalAuraModule var5 = (CrystalAuraModule)NavenClient.b().h().a(CrystalAuraModule.class);
         AutoMLGModule var6 = (AutoMLGModule)NavenClient.b().h().a(AutoMLGModule.class);

         AimAssistModule var2;
         try {
            var2 = (AimAssistModule)NavenClient.b().h().a(AimAssistModule.class);
         } catch (eb var10) {
            var2 = null;
         }

         LongJumpModule var7 = (LongJumpModule)NavenClient.b().h().a(LongJumpModule.class);
         AutoThrowModule var8 = (AutoThrowModule)NavenClient.b().h().a(AutoThrowModule.class);
         HelperModule var9 = (HelperModule)NavenClient.b().h().a(HelperModule.class);
         g = true;
         if (var6.m() && var6.o) {
            a(new bh__6268(b.player.getYRot(), 90.0F));
         } else if (var7.m() && LongJumpModule.m != null) {
            a(LongJumpModule.m.a());
         } else if (var5.m() && CrystalAuraModule.m != null) {
            a(new bh__6268(CrystalAuraModule.m.a, CrystalAuraModule.m.b));
         } else if (var4.m() && var4.p != null) {
            a(new bh__6268(var4.p.a, var4.p.b));
         } else if (var9.m() && var9.B != null) {
            a(new bh__6268(var9.B.a, var9.B.b));
         } else if (var8.m() && var8.s != null) {
            a(new bh__6268(var8.s.c(), var8.s.d()));
         } else if (var3 != null && var3.m() && KillAuraModule.r != null && KillAuraModule.u != null) {
            a(new bh__6268(KillAuraModule.u.a, KillAuraModule.u.b));
         } else if (var2 == null || !var2.m() || !var2.y) {
            g = false;
         } else if (var2.z) {
            a(new bh__6268(var2.x.a, var2.x.b));
         }
      }
   }

   @b
   public void a(cV__6356 var1) {
      if (e != null && f != null) {
         var1.a(e.a);
         var1.b(f.a);
         var1.c(e.b);
         var1.d(f.b);
      }
   }

   @b(4)
   public void a(Z__5a var1) {
      if (var1.c() == n__6e.PRE) {
         if (c == null || d == null) {
            c = d = new bh__6268(b.player.getYRot(), b.player.getXRot());
         }

         f = e;
         float var3 = c.a;
         float var4 = c.b;
         if (!Float.isNaN(var3) && !Float.isNaN(var4) && g) {
            var1.a(var3);
            var1.b(var4);
         }

         ScaffoldModule var2;
         e = (var2 = (ScaffoldModule)NavenClient.b().h().a(ScaffoldModule.class)).m() && var2.r.b("Normal") && var2.y.l() && var2.ad.l()
            ? var2.q
            : new bh__6268(var1.h(), var1.i());
         d = new bh__6268(var1.h(), var1.i());
      }
   }

   @b
   public void a(cz__637a var1) {
      if (g && c != null) {
         float var2 = c.a;
         cO__634f.a(var1, var2);
      }
   }

   @b
   public void a(cS__6353 var1) {
      if (c != null && var1.a == b.player && g) {
         var1.a(c.a);
         var1.b(c.b);
      }
   }

   @b
   public void a(dr__6472 var1) {
      if (c != null && g) {
         var1.a(c.a);
         var1.b(c.b);
      }
   }

   @b
   public void a(bB__6242 var1) {
      if (g && c != null) {
         var1.a(c.a);
      }
   }

   @b
   public void a(bA__6241 var1) {
      if (g && c != null) {
         var1.a(c.a);
      }
   }

   @b(0)
   public void a(T__54 var1) {
      if (g && c != null) {
         if (var1.c() instanceof PosRot var3) {
            var1.a(new PosRot(var3.getX(0.0), var3.getY(0.0), var3.getZ(0.0), c.c(), c.d(), var3.isOnGround(), var3.horizontalCollision()));
         } else if (var1.c() instanceof ServerboundUseItemPacket var5) {
            var1.a(new ServerboundUseItemPacket(var5.getHand(), var5.getSequence(), c.c(), c.d()));
         }
      }
   }

   @b
   public void a(bm__626d var1) {
      if (c != null) {
         var1.a(c.b);
      }
   }

   @b
   public void a(bL__624c var1) {
      if (c != null) {
         var1.a(c.a);
      }
   }
}
