package a;

import net.minecraft.resources.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class NamedTexture {
   private static final Logger logger = LogManager.getLogger(NamedTexture.class);
   private static int c = 0;
   private final String d;
   private ResourceLocation e;
   public boolean f = false;

   public NamedTexture(String paramString) {
      this.d = paramString;
   }

   public String a() {
      return this.d;
   }
}
