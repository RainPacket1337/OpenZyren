package a;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.apache.commons.io.IOUtils;
import org.joml.Matrix4f;

public class ShaderProgram {
   public static ShaderProgram a;
   private final int b;
   private final Object2IntMap<String> c = new Object2IntOpenHashMap();

   public ShaderProgram(String paramString, String paramString2) {
      int localInt = OpenGlState.n(35633);
      OpenGlState.a(localInt, this.a(paramString));
      String localString = OpenGlState.o(localInt);
      if (localString != null) {
         throw new RuntimeException("Failed to compile vertex shader (" + paramString + "): " + localString);
      } else {
         int localInt2 = OpenGlState.n(35632);
         OpenGlState.a(localInt2, this.a(paramString2));
         String localString2 = OpenGlState.o(localInt2);
         if (localString2 != null) {
            throw new RuntimeException("Failed to compile fragment shader (" + paramString2 + "): " + localString2);
         } else {
            this.b = OpenGlState.k();
            String localString3 = OpenGlState.b(this.b, localInt, localInt2);
            if (localString3 != null) {
               throw new RuntimeException("Failed to link program: " + localString3);
            } else {
               OpenGlState.e(localInt);
               OpenGlState.e(localInt2);
            }
         }
      }
   }

   private String a(String paramString) {
      try {
         return IOUtils.toString(this.getClass().getResourceAsStream("/assets/heypixel/VcX6svVqmeT8/shader/" + paramString), StandardCharsets.UTF_8);
      } catch (IOException caughtIOException) {
         caughtIOException.printStackTrace();
         return "";
      }
   }

   public void a() {
      OpenGlState.p(this.b);
      a = this;
   }

   private int b(String paramString) {
      if (this.c.containsKey(paramString)) {
         return this.c.getInt(paramString);
      } else {
         int localInt = OpenGlState.b(this.b, paramString);
         this.c.put(paramString, localInt);
         return localInt;
      }
   }

   public void a(String paramString, boolean paramBoolean) {
      OpenGlState.a(this.b(paramString), paramBoolean ? 1 : 0);
   }

   public void a(String paramString, int paramInt) {
      OpenGlState.a(this.b(paramString), paramInt);
   }

   public void a(String paramString, double paramDouble) {
      OpenGlState.a(this.b(paramString), (float)paramDouble);
   }

   public void a(String paramString, double paramDouble, double paramDouble2) {
      OpenGlState.a(this.b(paramString), (float)paramDouble, (float)paramDouble2);
   }

   public void a(String paramString, Matrix4f paramMatrix4f) {
      OpenGlState.a(this.b(paramString), paramMatrix4f);
   }

   public void a(String paramString, float... paramFloatArray) {
      int localInt = this.b(paramString);
      if (paramFloatArray.length == 1) {
         OpenGlState.a(localInt, paramFloatArray[0]);
      } else if (paramFloatArray.length == 2) {
         OpenGlState.a(localInt, paramFloatArray[0], paramFloatArray[1]);
      } else if (paramFloatArray.length == 3) {
         OpenGlState.a(localInt, paramFloatArray[0], paramFloatArray[1], paramFloatArray[2]);
      } else {
         if (paramFloatArray.length != 4) {
            throw new IllegalArgumentException("Invalid number of arguments for uniform '" + paramString + "'");
         }

         OpenGlState.a(localInt, paramFloatArray[0], paramFloatArray[1], paramFloatArray[2], paramFloatArray[3]);
      }
   }

   public void b() {
      this.a("u_Proj", OpenGlState.x());
      this.a("u_ModelView", OpenGlState.y());
   }
}
