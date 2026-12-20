package a;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

class bg__6267 {
   Vec3 b;
   private int c;
   bh__6268 d;
   private final Map<String, bW__6257> e;
   private int f;
   final ItemTagsModule g;

   bg__6267(ItemTagsModule var1, Vec3 var2) {
      this.g = var1;
      this.c = 1;
      this.e = new HashMap<>();
      this.f = 0;
      this.b = var2;
   }

   void a(Vec3 var1) {
      int var2 = this.c + 1;
      this.b = new Vec3(
         (this.b.x * (double)this.c + var1.x) / (double)var2,
         (this.b.y * (double)this.c + var1.y) / (double)var2,
         (this.b.z * (double)this.c + var1.z) / (double)var2
      );
      this.c = var2;
   }

   void a(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         String var2 = ItemTagsModule.d(var1.getDisplayName().getString());
         bW__6257 var3 = this.e.get(var2);
         int var4 = var1.getCount();
         this.f += var4;
         if (var3 == null) {
            this.e.put(var2, new bW__6257(var4, this.g.c(var1)));
         } else {
            var3.a += var4;
            var3.b = var3.b || this.g.c(var1);
         }
      }
   }

   List<bV__6256> a() {
      ArrayList var1 = new ArrayList();
      if (this.e.isEmpty()) {
         return var1;
      } else {
         ArrayList var2 = new ArrayList<>(this.e.entrySet());
         var2.sort(Comparator.<Entry>comparingInt(bg__6267::a).thenComparing(entry -> (String)entry.getKey()));

         for (Entry var4 : (Iterable<Entry>)var2) {
            String var5 = (String)var4.getKey() + " * " + ((bW__6257)var4.getValue()).a;
            Color var6 = ((bW__6257)var4.getValue()).b ? Color.RED : Color.WHITE;
            var1.add(new bV__6256(var5, var6));
         }

         return var1;
      }
   }

   private static int a(Entry var0) {
      return -((bW__6257)var0.getValue()).a;
   }
}


