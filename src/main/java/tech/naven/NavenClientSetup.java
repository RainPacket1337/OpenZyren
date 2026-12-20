package tech.naven;

import a.F__46;
import a.c4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import net.minecraft.client.Minecraft;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ConfigureMainRenderTargetEvent;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWImage;
import org.lwjgl.glfw.GLFWImage.Buffer;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryUtil;

public final class NavenClientSetup {
   private NavenClientSetup() {
   }

   public static void b(IEventBus var0) {
      var0.addListener((FMLClientSetupEvent event) -> b(event));
      var0.addListener((ConfigureMainRenderTargetEvent event) -> b(event));
      var0.addListener((net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent event) -> c4.a(event));
      F__46.c();
   }

   private static void b(FMLClientSetupEvent var0) {
      var0.enqueueWork(() -> {
         try {
            Minecraft var0x = Minecraft.getInstance();
            long var1 = GLFW.glfwGetCurrentContext();
            if (var1 == 0L) {
               return;
            }

            ByteBuffer var3 = b("/assets/naven/icon_16x16.png");
            ByteBuffer var4 = b("/assets/naven/icon_32x32.png");
            if (var3 == null || var4 == null) {
               return;
            }

            Buffer var5 = GLFWImage.malloc(2);

            try {
               ((Buffer)var5.position(0)).width(16).height(16).pixels(var3);
               ((Buffer)var5.position(1)).width(32).height(32).pixels(var4);
               var5.position(0);
               GLFW.glfwSetWindowIcon(var1, var5);
            } catch (Throwable var9) {
               if (var5 != null) {
                  try {
                     var5.close();
                  } catch (Throwable var8) {
                     var9.addSuppressed(var8);
                  }
               }

               throw var9;
            }

            if (var5 != null) {
               var5.close();
            }
         } catch (Throwable var10) {
            var10.printStackTrace();
         }
      });
   }

   private static ByteBuffer b(String var0) throws IOException {
      ByteBuffer var8;
      try (InputStream var1 = NavenClientSetup.class.getResourceAsStream(var0)) {
         if (var1 == null) {
            return null;
         }

         byte[] var2 = var1.readAllBytes();
         ByteBuffer var3 = MemoryUtil.memAlloc(var2.length).put(var2).flip();

         try {
            IntBuffer var4 = MemoryUtil.memAllocInt(1);
            IntBuffer var5 = MemoryUtil.memAllocInt(1);
            IntBuffer var6 = MemoryUtil.memAllocInt(1);

            try {
               ByteBuffer var7 = STBImage.stbi_load_from_memory(var3, var4, var5, var6, 4);
               if (var7 != null) {
                  STBImage.stbi_set_flip_vertically_on_load(false);
               }

               var8 = var7;
            } finally {
               MemoryUtil.memFree(var4);
               MemoryUtil.memFree(var5);
               MemoryUtil.memFree(var6);
            }
         } finally {
            MemoryUtil.memFree(var3);
         }
      }

      return var8;
   }

   private static void b(ConfigureMainRenderTargetEvent var0) {
      var0.enableStencil();
   }
}

