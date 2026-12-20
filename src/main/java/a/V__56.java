package a;

import net.minecraft.network.protocol.Packet;

public class V__56 extends N__4e {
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

   public V__56(n__6e var1, Packet<?> var2) {
      this.b = var1;
      this.c = var2;
   }
}
