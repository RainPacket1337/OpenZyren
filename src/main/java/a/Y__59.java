package a;

import net.minecraft.network.protocol.Packet;

public class Y__59 extends N__4e {
   private final n__6e b;
   private Packet<?> c;

   public n__6e c() {
      return this.b;
   }

   public Packet<?> e() {
      return this.c;
   }

   public void a(Packet<?> var1) {
      this.c = var1;
   }

   public Y__59(n__6e var1, Packet<?> var2) {
      this.b = var1;
      this.c = var2;
   }
}
