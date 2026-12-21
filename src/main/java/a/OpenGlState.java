package a;

import com.mojang.blaze3d.opengl.GlDevice;
import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.opengl.GlTexture;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.blaze3d.validation.ValidationGpuDevice;
import net.neoforged.neoforge.client.blaze3d.validation.ValidationGpuTexture;
import org.joml.Matrix4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL32C;

public class OpenGlState {
   private static final FloatBuffer b = BufferUtils.createFloatBuffer(16);
   private static final ByteBuffer c = BufferUtils.createByteBuffer(4);
   private static final IntBuffer d = BufferUtils.createIntBuffer(1);
   private static final Matrix4f e = new Matrix4f();
   private static final float f = -11000.0F;
   private static final Matrix4f g = new Matrix4f().translate(0.0F, 0.0F, -11000.0F);
   private static final BooleanState h = t(2929);
   private static final BooleanState i = t(3042);
   private static final BooleanState j = t(2884);
   private static final BooleanState k = t(3089);
   private static boolean l;
   private static boolean m;
   private static boolean n;
   private static boolean o;
   public static int p;

   public static int a() {
      return GlStateManager._glGenVertexArrays();
   }

   public static int b() {
      return GlStateManager._glGenBuffers();
   }

   public static int c() {
      return GlStateManager._genTexture();
   }

   public static int d() {
      return GlStateManager.glGenFramebuffers();
   }

   public static void e() {
      l = h.a();
      m = i.a();
      n = j.a();
      o = k.a();
   }

   public static void f() {
      h.a(l);
      i.a(m);
      j.a(n);
      k.a(o);
      v();
   }

   public static void a(float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4) {
      GL11.glClearColor(paramFloat, paramFloat2, paramFloat3, paramFloat4);
   }

   public static void a(int paramInt) {
      GlStateManager._clear(paramInt);
   }

   public static void a(boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4) {
      GlStateManager._colorMask(paramBoolean, paramBoolean2, paramBoolean3, paramBoolean4);
   }

   public static void a(boolean paramBoolean) {
      GlStateManager._depthMask(paramBoolean);
   }

   public static void g() {
      GlStateManager._blendFuncSeparate(770, 771, 770, 771);
   }

   public static void b(boolean paramBoolean) {
      if (paramBoolean) {
         GlStateManager._enableStencilTest();
      } else {
         GlStateManager._disableStencilTest();
      }
   }

   private static int b(int paramInt) {
      d.clear();
      GL11.glGetIntegerv(paramInt, d);
      return d.get(0);
   }

   public static OpenGlStateSnapshot h() {
      OpenGlStateSnapshot localOpenGlStateSnapshot = new OpenGlStateSnapshot();
      localOpenGlStateSnapshot.h = GL11.glGetInteger(36006);
      localOpenGlStateSnapshot.i = GL11.glGetInteger(36010);
      GL11.glGetIntegerv(2978, localOpenGlStateSnapshot.a);
      localOpenGlStateSnapshot.j = GL11.glIsEnabled(3089);
      GL11.glGetIntegerv(3088, localOpenGlStateSnapshot.b);
      GL11.glGetBooleanv(3107, c);

      for (int index = 0; index < 4; index++) {
         localOpenGlStateSnapshot.c[index] = c.get(index) != 0;
      }

      localOpenGlStateSnapshot.k = GL11.glIsEnabled(2929);
      localOpenGlStateSnapshot.l = GL11.glGetBoolean(2930);
      localOpenGlStateSnapshot.m = GL11.glIsEnabled(3042);
      localOpenGlStateSnapshot.d[0] = b(32969);
      localOpenGlStateSnapshot.d[1] = b(32968);
      localOpenGlStateSnapshot.d[2] = b(32971);
      localOpenGlStateSnapshot.d[3] = b(32970);
      localOpenGlStateSnapshot.n = GL11.glIsEnabled(2884);
      localOpenGlStateSnapshot.p = GL11.glGetInteger(2885);
      localOpenGlStateSnapshot.o = GL11.glIsEnabled(2960);
      localOpenGlStateSnapshot.e[0] = GL11.glGetInteger(2962);
      localOpenGlStateSnapshot.e[1] = GL11.glGetInteger(2967);
      localOpenGlStateSnapshot.e[2] = GL11.glGetInteger(2963);
      localOpenGlStateSnapshot.f[0] = GL11.glGetInteger(2964);
      localOpenGlStateSnapshot.f[1] = GL11.glGetInteger(2965);
      localOpenGlStateSnapshot.f[2] = GL11.glGetInteger(2966);
      localOpenGlStateSnapshot.q = GL11.glGetInteger(2968);
      localOpenGlStateSnapshot.r = GL11.glGetInteger(35725);
      localOpenGlStateSnapshot.s = GL11.glGetInteger(34016);
      localOpenGlStateSnapshot.t = GL11.glGetInteger(34229);
      localOpenGlStateSnapshot.u = GL11.glGetInteger(34964);
      localOpenGlStateSnapshot.v = GL11.glGetInteger(34965);

      for (int index2 = 0; index2 < localOpenGlStateSnapshot.g.length; index2++) {
         GlStateManager._activeTexture(33984 + index2);
         localOpenGlStateSnapshot.g[index2] = GL11.glGetInteger(32873);
      }

      GlStateManager._activeTexture(localOpenGlStateSnapshot.s);
      return localOpenGlStateSnapshot;
   }

   public static void a(OpenGlStateSnapshot paramOpenGlStateSnapshot) {
      if (paramOpenGlStateSnapshot != null) {
         GlStateManager._glBindVertexArray(paramOpenGlStateSnapshot.t);
         GlStateManager._glBindBuffer(34962, paramOpenGlStateSnapshot.u);
         if (paramOpenGlStateSnapshot.t != 0) {
            GlStateManager._glBindBuffer(34963, paramOpenGlStateSnapshot.v);
         }

         GlStateManager._glUseProgram(paramOpenGlStateSnapshot.r);

         for (int index = 0; index < paramOpenGlStateSnapshot.g.length; index++) {
            GlStateManager._activeTexture(33984 + index);
            GlStateManager._bindTexture(paramOpenGlStateSnapshot.g[index]);
         }

         GlStateManager._activeTexture(paramOpenGlStateSnapshot.s);
         GlStateManager._blendFuncSeparate(paramOpenGlStateSnapshot.d[0], paramOpenGlStateSnapshot.d[1], paramOpenGlStateSnapshot.d[2], paramOpenGlStateSnapshot.d[3]);
         if (paramOpenGlStateSnapshot.m) {
            GlStateManager._enableBlend();
         } else {
            GlStateManager._disableBlend();
         }

         GlStateManager._depthMask(paramOpenGlStateSnapshot.l);
         if (paramOpenGlStateSnapshot.k) {
            GlStateManager._enableDepthTest();
         } else {
            GlStateManager._disableDepthTest();
         }

         GlStateManager._colorMask(paramOpenGlStateSnapshot.c[0], paramOpenGlStateSnapshot.c[1], paramOpenGlStateSnapshot.c[2], paramOpenGlStateSnapshot.c[3]);
         if (paramOpenGlStateSnapshot.n) {
            GlStateManager._enableCull();
         } else {
            GlStateManager._disableCull();
         }

         GL11.glCullFace(paramOpenGlStateSnapshot.p);
         GlStateManager._stencilFunc(paramOpenGlStateSnapshot.e[0], paramOpenGlStateSnapshot.e[1], paramOpenGlStateSnapshot.e[2]);
         GlStateManager._stencilOp(paramOpenGlStateSnapshot.f[0], paramOpenGlStateSnapshot.f[1], paramOpenGlStateSnapshot.f[2]);
         GlStateManager._stencilMask(paramOpenGlStateSnapshot.q);
         b(paramOpenGlStateSnapshot.o);
         if (paramOpenGlStateSnapshot.j) {
            GlStateManager._enableScissorTest();
         } else {
            GlStateManager._disableScissorTest();
         }

         GlStateManager._scissorBox(paramOpenGlStateSnapshot.b[0], paramOpenGlStateSnapshot.b[1], paramOpenGlStateSnapshot.b[2], paramOpenGlStateSnapshot.b[3]);
         a(paramOpenGlStateSnapshot.a[0], paramOpenGlStateSnapshot.a[1], paramOpenGlStateSnapshot.a[2], paramOpenGlStateSnapshot.a[3]);
         GlStateManager._glBindFramebuffer(36009, paramOpenGlStateSnapshot.h);
         GlStateManager._glBindFramebuffer(36008, paramOpenGlStateSnapshot.i);
      }
   }

   public static void c(int paramInt) {
      GlStateManager._glDeleteBuffers(paramInt);
   }

   public static void d(int paramInt) {
      GL30.glDeleteVertexArrays(paramInt);
   }

   public static void e(int paramInt) {
      GlStateManager.glDeleteShader(paramInt);
   }

   public static void f(int paramInt) {
      GlStateManager._deleteTexture(paramInt);
   }

   public static void g(int paramInt) {
      GlStateManager._glDeleteFramebuffers(paramInt);
   }

   public static void h(int paramInt) {
      GlStateManager.glDeleteProgram(paramInt);
   }

   public static void i(int paramInt) {
      if (paramInt >= 0) {
         try {
            GlStateManager._glBindVertexArray(paramInt);
         } catch (Exception caughtException) {
            System.err.println("Error binding VAO " + paramInt + ": " + caughtException.getMessage());
         }
      } else {
         System.err.println("WARNING: Attempted to bind invalid VAO: " + paramInt);
      }
   }

   public static void j(int paramInt) {
      GlStateManager._glBindBuffer(34962, paramInt);
   }

   public static void k(int paramInt) {
      try {
         GlStateManager._glBindBuffer(34963, paramInt);
      } catch (Exception caughtException) {
         System.err.println("Error binding IBO: " + caughtException.getMessage());
      }
   }

   public static void l(int paramInt) {
      GlStateManager._glBindFramebuffer(36160, paramInt);
   }

   public static int i() {
      RenderTarget localRenderTarget = Minecraft.getInstance().getMainRenderTarget();
      GlTexture localGlTexture = a(localRenderTarget.getColorTexture());
      return localGlTexture != null && a(RenderSystem.getDevice()) instanceof GlDevice localGlDevice ? localGlTexture.getFbo(localGlDevice.directStateAccess(), a(localRenderTarget.getDepthTexture())) : 0;
   }

   public static int j() {
      RenderTarget localRenderTarget = Minecraft.getInstance().getMainRenderTarget();
      GlTexture localGlTexture = a(localRenderTarget.getColorTexture());
      return localGlTexture != null ? localGlTexture.glId() : -1;
   }

   public static GpuDevice a(GpuDevice paramGpuDevice) {
      return paramGpuDevice instanceof ValidationGpuDevice localValidationGpuDevice ? a(localValidationGpuDevice.getRealDevice()) : paramGpuDevice;
   }

   public static GlTexture a(GpuTexture paramGpuTexture) {
      if (paramGpuTexture instanceof GlTexture) {
         return (GlTexture)paramGpuTexture;
      } else {
         return paramGpuTexture instanceof ValidationGpuTexture localValidationGpuTexture ? a(localValidationGpuTexture.getRealTexture()) : null;
      }
   }

   public static void a(int paramInt, ByteBuffer paramByteBuffer, int paramInt2) {
      GlStateManager._glBufferData(paramInt, paramByteBuffer, paramInt2);
   }

   public static void a(int paramInt, int paramInt2, int paramInt3) {
      GlStateManager._drawElements(paramInt, paramInt2, paramInt3, 0L);
   }

   public static void m(int paramInt) {
      RenderSystem.assertOnRenderThread();
      GL20.glEnableVertexAttribArray(paramInt);
   }

   public static void a(int paramInt, int paramInt2, int paramInt3, boolean paramBoolean, int paramInt4, long paramLong) {
      GlStateManager._vertexAttribPointer(paramInt, paramInt2, paramInt3, paramBoolean, paramInt4, paramLong);
   }

   public static int n(int paramInt) {
      return GlStateManager.glCreateShader(paramInt);
   }

   public static void a(int paramInt, String paramString) {
      GlStateManager.glShaderSource(paramInt, paramString);
   }

   public static String o(int paramInt) {
      GlStateManager.glCompileShader(paramInt);
      return GlStateManager.glGetShaderi(paramInt, 35713) == 0 ? GlStateManager.glGetShaderInfoLog(paramInt, 512) : null;
   }

   public static int k() {
      return GlStateManager.glCreateProgram();
   }

   public static String b(int paramInt, int paramInt2, int paramInt3) {
      GlStateManager.glAttachShader(paramInt, paramInt2);
      GlStateManager.glAttachShader(paramInt, paramInt3);
      GlStateManager.glLinkProgram(paramInt);
      return GlStateManager.glGetProgrami(paramInt, 35714) == 0 ? GlStateManager.glGetProgramInfoLog(paramInt, 512) : null;
   }

   public static void p(int paramInt) {
      GlStateManager._glUseProgram(paramInt);
   }

   public static void a(int paramInt, int paramInt2, int paramInt3, int paramInt4) {
      GlStateManager._viewport(paramInt, paramInt2, paramInt3, paramInt4);
   }

   public static int b(int paramInt, String paramString) {
      return GlStateManager._glGetUniformLocation(paramInt, paramString);
   }

   public static void a(int paramInt, int paramInt2) {
      GlStateManager._glUniform1i(paramInt, paramInt2);
   }

   public static void a(int paramInt, float paramFloat) {
      GL32C.glUniform1f(paramInt, paramFloat);
   }

   public static void a(int paramInt, float paramFloat, float paramFloat2) {
      GL32C.glUniform2f(paramInt, paramFloat, paramFloat2);
   }

   public static void a(int paramInt, float paramFloat, float paramFloat2, float paramFloat3) {
      GL32C.glUniform3f(paramInt, paramFloat, paramFloat2, paramFloat3);
   }

   public static void a(int paramInt, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4) {
      GL32C.glUniform4f(paramInt, paramFloat, paramFloat2, paramFloat3, paramFloat4);
   }

   public static void a(int paramInt, float[] paramFloatArray) {
      GL32C.glUniform3fv(paramInt, paramFloatArray);
   }

   public static void a(int paramInt, Matrix4f paramMatrix4f) {
      b.clear();
      paramMatrix4f.get(b);
      b.flip();
      GL20.glUniformMatrix4fv(paramInt, false, b);
   }

   public static void b(int paramInt, int paramInt2) {
      GlStateManager._pixelStore(paramInt, paramInt2);
   }

   public static void c(int paramInt, int paramInt2, int paramInt3) {
      GlStateManager._texParameter(paramInt, paramInt2, paramInt3);
   }

   public static void a(int paramInt, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8, ByteBuffer paramByteBuffer) {
      GL32C.glTexImage2D(paramInt, paramInt2, paramInt3, paramInt4, paramInt5, paramInt6, paramInt7, paramInt8, paramByteBuffer);
   }

   public static void l() {
      b(3312, 0);
      b(3313, 0);
      b(3314, 0);
      b(32878, 0);
      b(3315, 0);
      b(3316, 0);
      b(32877, 0);
      b(3317, 4);
   }

   public static void q(int paramInt) {
      GL32C.glGenerateMipmap(paramInt);
   }

   public static void a(int paramInt, int paramInt2, int paramInt3, int paramInt4, int paramInt5) {
      GlStateManager._glFramebufferTexture2D(paramInt, paramInt2, paramInt3, paramInt4, paramInt5);
   }

   public static void r(int paramInt) {
      GL11.glClearColor(0.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager._clear(paramInt);
   }

   public static void m() {
      GlStateManager._enableDepthTest();
   }

   public static void n() {
      GlStateManager._disableDepthTest();
   }

   public static void o() {
      GlStateManager._enableBlend();
      GlStateManager._blendFuncSeparate(770, 771, 770, 771);
   }

   public static void p() {
      GlStateManager._disableBlend();
   }

   public static void q() {
      GlStateManager._enableCull();
   }

   public static void r() {
      GlStateManager._disableCull();
   }

   public static void s() {
      GlStateManager._enableScissorTest();
   }

   public static void t() {
      GlStateManager._disableScissorTest();
   }

   public static void u() {
      GL32C.glEnable(2848);
      GL32C.glLineWidth(1.0F);
   }

   public static void v() {
      GL32C.glDisable(2848);
   }

   public static void a(ResourceLocation paramResourceLocation) {
      GlStateManager._activeTexture(33984);

      try {
         AbstractTexture localAbstractTexture = Minecraft.getInstance().getTextureManager().getTexture(paramResourceLocation);
         if (localAbstractTexture.getTexture() instanceof GlTexture localGlTexture) {
            GlStateManager._bindTexture(localGlTexture.glId());
         }
      } catch (Exception caughtException) {
         System.err.println("Error binding texture " + paramResourceLocation + ": " + caughtException.getMessage());
      }
   }

   public static void c(int paramInt, int paramInt2) {
      GlStateManager._activeTexture(33984 + paramInt2);
      GlStateManager._bindTexture(paramInt);
   }

   public static void s(int paramInt) {
      c(paramInt, 0);
   }

   public static void w() {
      GlStateManager._activeTexture(33984);
   }

   public static Matrix4f x() {
      int localInt = Minecraft.getInstance().getWindow().getGuiScaledWidth();
      int localInt2 = Minecraft.getInstance().getWindow().getGuiScaledHeight();
      return e.identity().setOrtho(0.0F, (float)localInt, (float)localInt2, 0.0F, 1000.0F, 21000.0F);
   }

   public static Matrix4f y() {
      return g;
   }

   private static BooleanState t(int paramInt) {
      return new OpenGlCapability(paramInt);
   }
}
