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

class ItemStackSummary {
   Vec3 b;
   private int c;
   ClientVector2 screenPosition;
   private final Map<String, ItemStackCount> e;
   private int f;
   final ItemTagsModule g;

   ItemStackSummary(ItemTagsModule paramItemTagsModule, Vec3 paramVec3) {
      this.g = paramItemTagsModule;
      this.c = 1;
      this.e = new HashMap<>();
      this.f = 0;
      this.b = paramVec3;
   }

   void a(Vec3 paramVec3) {
      int localInt = this.c + 1;
      this.b = new Vec3(
         (this.b.x * (double)this.c + paramVec3.x) / (double)localInt,
         (this.b.y * (double)this.c + paramVec3.y) / (double)localInt,
         (this.b.z * (double)this.c + paramVec3.z) / (double)localInt
      );
      this.c = localInt;
   }

   void a(ItemStack paramItemStack) {
      if (paramItemStack != null && !paramItemStack.isEmpty()) {
         String localString = ItemTagsModule.d(paramItemStack.getDisplayName().getString());
         ItemStackCount localItemStackCount = this.e.get(localString);
         int localInt = paramItemStack.getCount();
         this.f += localInt;
         if (localItemStackCount == null) {
            this.e.put(localString, new ItemStackCount(localInt, this.g.c(paramItemStack)));
         } else {
            localItemStackCount.a += localInt;
            localItemStackCount.b = localItemStackCount.b || this.g.c(paramItemStack);
         }
      }
   }

   List<ColoredText> a() {
      ArrayList localArrayList = new ArrayList();
      if (this.e.isEmpty()) {
         return localArrayList;
      } else {
         ArrayList localArrayList2 = new ArrayList<>(this.e.entrySet());
         localArrayList2.sort(Comparator.<Entry>comparingInt(ItemStackSummary::a).thenComparing(entry -> (String)entry.getKey()));

         for (Entry localEntry : (Iterable<Entry>)localArrayList2) {
            String localString = (String)localEntry.getKey() + " * " + ((ItemStackCount)localEntry.getValue()).a;
            Color localColor = ((ItemStackCount)localEntry.getValue()).b ? Color.RED : Color.WHITE;
            localArrayList.add(new ColoredText(localString, localColor));
         }

         return localArrayList;
      }
   }

   private static int a(Entry paramEntry) {
      return -((ItemStackCount)paramEntry.getValue()).a;
   }
}


