package tech.naven;

import a.WorldShapeRenderer;
import a.RenderPipelineRegistry;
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

   public static void b(IEventBus paramIEventBus) {
      paramIEventBus.addListener((FMLClientSetupEvent event) -> b(event));
      paramIEventBus.addListener((ConfigureMainRenderTargetEvent event) -> b(event));
      paramIEventBus.addListener((net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent event) -> RenderPipelineRegistry.a(event));
      WorldShapeRenderer.c();
   }

   private static void b(FMLClientSetupEvent paramFMLClientSetupEvent) {
      paramFMLClientSetupEvent.enqueueWork(() -> {
         try {
            Minecraft localMinecraft = Minecraft.getInstance();
            long localLong = GLFW.glfwGetCurrentContext();
            if (localLong == 0L) {
               return;
            }

            ByteBuffer localByteBuffer = b("/assets/naven/icon_16x16.png");
            ByteBuffer localByteBuffer2 = b("/assets/naven/icon_32x32.png");
            if (localByteBuffer == null || localByteBuffer2 == null) {
               return;
            }

            Buffer localBuffer = GLFWImage.malloc(2);

            try {
               ((Buffer)localBuffer.position(0)).width(16).height(16).pixels(localByteBuffer);
               ((Buffer)localBuffer.position(1)).width(32).height(32).pixels(localByteBuffer2);
               localBuffer.position(0);
               GLFW.glfwSetWindowIcon(localLong, localBuffer);
            } catch (Throwable caughtThrowable) {
               if (localBuffer != null) {
                  try {
                     localBuffer.close();
                  } catch (Throwable caughtThrowable2) {
                     caughtThrowable.addSuppressed(caughtThrowable2);
                  }
               }

               throw caughtThrowable;
            }

            if (localBuffer != null) {
               localBuffer.close();
            }
         } catch (Throwable caughtThrowable3) {
            caughtThrowable3.printStackTrace();
         }
      });
   }

   private static ByteBuffer b(String paramString) throws IOException {
      ByteBuffer localByteBuffer;
      try (InputStream localInputStream = NavenClientSetup.class.getResourceAsStream(paramString)) {
         if (localInputStream == null) {
            return null;
         }

         byte[] localByteArray = localInputStream.readAllBytes();
         ByteBuffer localByteBuffer2 = MemoryUtil.memAlloc(localByteArray.length).put(localByteArray).flip();

         try {
            IntBuffer localIntBuffer = MemoryUtil.memAllocInt(1);
            IntBuffer localIntBuffer2 = MemoryUtil.memAllocInt(1);
            IntBuffer localIntBuffer3 = MemoryUtil.memAllocInt(1);

            try {
               ByteBuffer localByteBuffer3 = STBImage.stbi_load_from_memory(localByteBuffer2, localIntBuffer, localIntBuffer2, localIntBuffer3, 4);
               if (localByteBuffer3 != null) {
                  STBImage.stbi_set_flip_vertically_on_load(false);
               }

               localByteBuffer = localByteBuffer3;
            } finally {
               MemoryUtil.memFree(localIntBuffer);
               MemoryUtil.memFree(localIntBuffer2);
               MemoryUtil.memFree(localIntBuffer3);
            }
         } finally {
            MemoryUtil.memFree(localByteBuffer2);
         }
      }

      return localByteBuffer;
   }

   private static void b(ConfigureMainRenderTargetEvent paramConfigureMainRenderTargetEvent) {
      paramConfigureMainRenderTargetEvent.enableStencil();
   }
}

