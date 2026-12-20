package a;

import java.awt.FontFormatException;
import java.io.IOException;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.neoforged.neoforge.common.NeoForge;
import tech.naven.c.a.b;

public class NavenClient {
   public static final String a = "ccbulexNaven NextGen";
   public static final String b = "ccbulexNaven NextGen";
   public static final int c = -6935251;
   public static final int d = -5031366;
   public static final int e = -7700993;
   public static final int f = -15263977;
   public static final int g = -1876679644;
   private static NavenClient h;
   private final bM__624d i;
   private final ds__6473 j;
   private final dR__6452 k;
   private final cY__6359 l;
   private final cP__6350 m;
   public final ModuleManager n;
   private final cX__6358 o;
   private final dg__6467 p;
   private final bX__6258 q;
   public static float r = 1.0F;
   public static int s = 0;
   public static Queue<Runnable> t = new ConcurrentLinkedQueue<>();

   private NavenClient() {
      System.out.println("Naven Init");
      h = this;
      this.i = new bM__624d();

      try {
         bl__626c.a();
      } catch (IOException var2) {
         throw new RuntimeException(var2);
      } catch (FontFormatException var3) {
         throw new RuntimeException(var3);
      }

      this.j = new ds__6473();
      this.k = new dR__6452();
      this.l = new cY__6359();
      this.n = new ModuleManager();
      this.m = new cP__6350();
      this.o = new cX__6358();
      this.p = new dg__6467();
      this.q = new bX__6258();
      this.p.a();
      this.n.a(ClickGUIModule.class).a(false);
      this.i.a(b());
      this.i.a(this.j);
      this.i.a(new cP__6350());
      this.i.a(new bk__626b());
      this.i.a(new bT__6254());
      this.i.a(new de__6465());
      this.i.a(new dl__646c());
      NeoForge.EVENT_BUS.register(this.j);
   }

   public static void a() {
      try {
         new NavenClient();
      } catch (Exception var1) {
         System.err.println("Failed to load client");
         var1.printStackTrace(System.err);
      }
   }

   @b
   public void a(cK__634b var1) {
      this.p.d();
      dJ__644a.a();
   }

   @b(0)
   public void a(dQ__6451 var1) {
      if (var1.a() == n__6e.PRE) {
         cW__6357.a();
      }
   }

   public static NavenClient b() {
      return h;
   }

   public bM__624d c() {
      return this.i;
   }

   public ds__6473 d() {
      return this.j;
   }

   public dR__6452 e() {
      return this.k;
   }

   public cY__6359 f() {
      return this.l;
   }

   public cP__6350 g() {
      return this.m;
   }

   public ModuleManager h() {
      return this.n;
   }

   public cX__6358 i() {
      return this.o;
   }

   public dg__6467 j() {
      return this.p;
   }

   public bX__6258 k() {
      return this.q;
   }
}
