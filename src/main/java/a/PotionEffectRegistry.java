package a;

import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.zip.GZIPInputStream;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PotionEffectRegistry {
   private static final Logger logger = LogManager.getLogger(PotionEffectRegistry.class);
   private static final Map<Integer, List<MobEffect>> b = new HashMap<>();

   public static List<MobEffect> a(int paramInt) {
      if (b.containsKey(paramInt)) {
         return b.get(paramInt);
      } else if (b.containsKey(paramInt + 1)) {
         return b.get(paramInt + 1);
      } else {
         return b.containsKey(paramInt - 1) ? b.get(paramInt - 1) : Collections.emptyList();
      }
   }

   private static MobEffect a(Integer paramInteger) {
      return BuiltInRegistries.MOB_EFFECT.get(paramInteger).map(PotionEffectRegistry::a).orElse(null);
   }

   private static MobEffect a(Reference paramReference) {
      return (MobEffect)paramReference.value();
   }

   static {
      InputStream localInputStream = PotionEffectRegistry.class.getResourceAsStream("/assets/heypixel/VcX6svVqmeT8/potion_effects.dat");
      if (localInputStream != null) {
         try {
            GZIPInputStream localGZIPInputStream = new GZIPInputStream(localInputStream);

            for (String localString : IOUtils.readLines(localGZIPInputStream)) {
               String[] localStringArray = localString.split(":");
               if (localStringArray.length == 2) {
                  int localInt = Integer.parseInt(localStringArray[0]);
                  String localString2 = localStringArray[1];
                  String[] localStringArray2 = localString2.split("\\+");
                  List localList = Arrays.stream(localStringArray2).map(Integer::parseInt).map(PotionEffectRegistry::a).filter(Objects::nonNull).collect(Collectors.toList());
                  b.put(localInt, localList);
               }
            }
         } catch (Exception caughtException) {
            logger.error("Failed to load potion effects", caughtException);
         }
      }
   }
}
