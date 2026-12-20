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

public class bQ__6251 {
   private static final FloatBuffer b = BufferUtils.createFloatBuffer(16);
   private static final ByteBuffer c = BufferUtils.createByteBuffer(4);
   private static final IntBuffer d = BufferUtils.createIntBuffer(1);
   private static final Matrix4f e = new Matrix4f();
   private static final float f = -11000.0F;
   private static final Matrix4f g = new Matrix4f().translate(0.0F, 0.0F, -11000.0F);
   private static final v__76 h = t(2929);
   private static final v__76 i = t(3042);
   private static final v__76 j = t(2884);
   private static final v__76 k = t(3089);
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

   public static void a(float var0, float var1, float var2, float var3) {
      GL11.glClearColor(var0, var1, var2, var3);
   }

   public static void a(int var0) {
      GlStateManager._clear(var0);
   }

   public static void a(boolean var0, boolean var1, boolean var2, boolean var3) {
      GlStateManager._colorMask(var0, var1, var2, var3);
   }

   public static void a(boolean var0) {
      GlStateManager._depthMask(var0);
   }

   public static void g() {
      GlStateManager._blendFuncSeparate(770, 771, 770, 771);
   }

   public static void b(boolean var0) {
      if (var0) {
         GlStateManager._enableStencilTest();
      } else {
         GlStateManager._disableStencilTest();
      }
   }

   private static int b(int var0) {
      d.clear();
      GL11.glGetIntegerv(var0, d);
      return d.get(0);
   }

   public static bS__6253 h() {
      bS__6253 var0 = new bS__6253();
      var0.h = GL11.glGetInteger(36006);
      var0.i = GL11.glGetInteger(36010);
      GL11.glGetIntegerv(2978, var0.a);
      var0.j = GL11.glIsEnabled(3089);
      GL11.glGetIntegerv(3088, var0.b);
      GL11.glGetBooleanv(3107, c);

      for (int var1 = 0; var1 < 4; var1++) {
         var0.c[var1] = c.get(var1) != 0;
      }

      var0.k = GL11.glIsEnabled(2929);
      var0.l = GL11.glGetBoolean(2930);
      var0.m = GL11.glIsEnabled(3042);
      var0.d[0] = b(32969);
      var0.d[1] = b(32968);
      var0.d[2] = b(32971);
      var0.d[3] = b(32970);
      var0.n = GL11.glIsEnabled(2884);
      var0.p = GL11.glGetInteger(2885);
      var0.o = GL11.glIsEnabled(2960);
      var0.e[0] = GL11.glGetInteger(2962);
      var0.e[1] = GL11.glGetInteger(2967);
      var0.e[2] = GL11.glGetInteger(2963);
      var0.f[0] = GL11.glGetInteger(2964);
      var0.f[1] = GL11.glGetInteger(2965);
      var0.f[2] = GL11.glGetInteger(2966);
      var0.q = GL11.glGetInteger(2968);
      var0.r = GL11.glGetInteger(35725);
      var0.s = GL11.glGetInteger(34016);
      var0.t = GL11.glGetInteger(34229);
      var0.u = GL11.glGetInteger(34964);
      var0.v = GL11.glGetInteger(34965);

      for (int var2 = 0; var2 < var0.g.length; var2++) {
         GlStateManager._activeTexture(33984 + var2);
         var0.g[var2] = GL11.glGetInteger(32873);
      }

      GlStateManager._activeTexture(var0.s);
      return var0;
   }

   public static void a(bS__6253 var0) {
      if (var0 != null) {
         GlStateManager._glBindVertexArray(var0.t);
         GlStateManager._glBindBuffer(34962, var0.u);
         if (var0.t != 0) {
            GlStateManager._glBindBuffer(34963, var0.v);
         }

         GlStateManager._glUseProgram(var0.r);

         for (int var1 = 0; var1 < var0.g.length; var1++) {
            GlStateManager._activeTexture(33984 + var1);
            GlStateManager._bindTexture(var0.g[var1]);
         }

         GlStateManager._activeTexture(var0.s);
         GlStateManager._blendFuncSeparate(var0.d[0], var0.d[1], var0.d[2], var0.d[3]);
         if (var0.m) {
            GlStateManager._enableBlend();
         } else {
            GlStateManager._disableBlend();
         }

         GlStateManager._depthMask(var0.l);
         if (var0.k) {
            GlStateManager._enableDepthTest();
         } else {
            GlStateManager._disableDepthTest();
         }

         GlStateManager._colorMask(var0.c[0], var0.c[1], var0.c[2], var0.c[3]);
         if (var0.n) {
            GlStateManager._enableCull();
         } else {
            GlStateManager._disableCull();
         }

         GL11.glCullFace(var0.p);
         GlStateManager._stencilFunc(var0.e[0], var0.e[1], var0.e[2]);
         GlStateManager._stencilOp(var0.f[0], var0.f[1], var0.f[2]);
         GlStateManager._stencilMask(var0.q);
         b(var0.o);
         if (var0.j) {
            GlStateManager._enableScissorTest();
         } else {
            GlStateManager._disableScissorTest();
         }

         GlStateManager._scissorBox(var0.b[0], var0.b[1], var0.b[2], var0.b[3]);
         a(var0.a[0], var0.a[1], var0.a[2], var0.a[3]);
         GlStateManager._glBindFramebuffer(36009, var0.h);
         GlStateManager._glBindFramebuffer(36008, var0.i);
      }
   }

   public static void c(int var0) {
      GlStateManager._glDeleteBuffers(var0);
   }

   public static void d(int var0) {
      GL30.glDeleteVertexArrays(var0);
   }

   public static void e(int var0) {
      GlStateManager.glDeleteShader(var0);
   }

   public static void f(int var0) {
      GlStateManager._deleteTexture(var0);
   }

   public static void g(int var0) {
      GlStateManager._glDeleteFramebuffers(var0);
   }

   public static void h(int var0) {
      GlStateManager.glDeleteProgram(var0);
   }

   public static void i(int var0) {
      if (var0 >= 0) {
         try {
            GlStateManager._glBindVertexArray(var0);
         } catch (Exception var2) {
            System.err.println("Error binding VAO " + var0 + ": " + var2.getMessage());
         }
      } else {
         System.err.println("WARNING: Attempted to bind invalid VAO: " + var0);
      }
   }

   public static void j(int var0) {
      GlStateManager._glBindBuffer(34962, var0);
   }

   public static void k(int var0) {
      try {
         GlStateManager._glBindBuffer(34963, var0);
      } catch (Exception var2) {
         System.err.println("Error binding IBO: " + var2.getMessage());
      }
   }

   public static void l(int var0) {
      GlStateManager._glBindFramebuffer(36160, var0);
   }

   public static int i() {
      RenderTarget var0 = Minecraft.getInstance().getMainRenderTarget();
      GlTexture var1 = a(var0.getColorTexture());
      return var1 != null && a(RenderSystem.getDevice()) instanceof GlDevice var3 ? var1.getFbo(var3.directStateAccess(), a(var0.getDepthTexture())) : 0;
   }

   public static int j() {
      RenderTarget var0 = Minecraft.getInstance().getMainRenderTarget();
      GlTexture var1 = a(var0.getColorTexture());
      return var1 != null ? var1.glId() : -1;
   }

   public static GpuDevice a(GpuDevice var0) {
      return var0 instanceof ValidationGpuDevice var1 ? a(var1.getRealDevice()) : var0;
   }

   public static GlTexture a(GpuTexture var0) {
      if (var0 instanceof GlTexture) {
         return (GlTexture)var0;
      } else {
         return var0 instanceof ValidationGpuTexture var1 ? a(var1.getRealTexture()) : null;
      }
   }

   public static void a(int var0, ByteBuffer var1, int var2) {
      GlStateManager._glBufferData(var0, var1, var2);
   }

   public static void a(int var0, int var1, int var2) {
      GlStateManager._drawElements(var0, var1, var2, 0L);
   }

   public static void m(int var0) {
      RenderSystem.assertOnRenderThread();
      GL20.glEnableVertexAttribArray(var0);
   }

   public static void a(int var0, int var1, int var2, boolean var3, int var4, long var5) {
      GlStateManager._vertexAttribPointer(var0, var1, var2, var3, var4, var5);
   }

   public static int n(int var0) {
      return GlStateManager.glCreateShader(var0);
   }

   public static void a(int var0, String var1) {
      GlStateManager.glShaderSource(var0, var1);
   }

   public static String o(int var0) {
      GlStateManager.glCompileShader(var0);
      return GlStateManager.glGetShaderi(var0, 35713) == 0 ? GlStateManager.glGetShaderInfoLog(var0, 512) : null;
   }

   public static int k() {
      return GlStateManager.glCreateProgram();
   }

   public static String b(int var0, int var1, int var2) {
      GlStateManager.glAttachShader(var0, var1);
      GlStateManager.glAttachShader(var0, var2);
      GlStateManager.glLinkProgram(var0);
      return GlStateManager.glGetProgrami(var0, 35714) == 0 ? GlStateManager.glGetProgramInfoLog(var0, 512) : null;
   }

   public static void p(int var0) {
      GlStateManager._glUseProgram(var0);
   }

   public static void a(int var0, int var1, int var2, int var3) {
      GlStateManager._viewport(var0, var1, var2, var3);
   }

   public static int b(int var0, String var1) {
      return GlStateManager._glGetUniformLocation(var0, var1);
   }

   public static void a(int var0, int var1) {
      GlStateManager._glUniform1i(var0, var1);
   }

   public static void a(int var0, float var1) {
      GL32C.glUniform1f(var0, var1);
   }

   public static void a(int var0, float var1, float var2) {
      GL32C.glUniform2f(var0, var1, var2);
   }

   public static void a(int var0, float var1, float var2, float var3) {
      GL32C.glUniform3f(var0, var1, var2, var3);
   }

   public static void a(int var0, float var1, float var2, float var3, float var4) {
      GL32C.glUniform4f(var0, var1, var2, var3, var4);
   }

   public static void a(int var0, float[] var1) {
      GL32C.glUniform3fv(var0, var1);
   }

   public static void a(int var0, Matrix4f var1) {
      b.clear();
      var1.get(b);
      b.flip();
      GL20.glUniformMatrix4fv(var0, false, b);
   }

   public static void b(int var0, int var1) {
      GlStateManager._pixelStore(var0, var1);
   }

   public static void c(int var0, int var1, int var2) {
      GlStateManager._texParameter(var0, var1, var2);
   }

   public static void a(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, ByteBuffer var8) {
      GL32C.glTexImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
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

   public static void q(int var0) {
      GL32C.glGenerateMipmap(var0);
   }

   public static void a(int var0, int var1, int var2, int var3, int var4) {
      GlStateManager._glFramebufferTexture2D(var0, var1, var2, var3, var4);
   }

   public static void r(int var0) {
      GL11.glClearColor(0.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager._clear(var0);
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

   public static void a(ResourceLocation var0) {
      GlStateManager._activeTexture(33984);

      try {
         AbstractTexture var1 = Minecraft.getInstance().getTextureManager().getTexture(var0);
         if (var1.getTexture() instanceof GlTexture var2) {
            GlStateManager._bindTexture(var2.glId());
         }
      } catch (Exception var4) {
         System.err.println("Error binding texture " + var0 + ": " + var4.getMessage());
      }
   }

   public static void c(int var0, int var1) {
      GlStateManager._activeTexture(33984 + var1);
      GlStateManager._bindTexture(var0);
   }

   public static void s(int var0) {
      c(var0, 0);
   }

   public static void w() {
      GlStateManager._activeTexture(33984);
   }

   public static Matrix4f x() {
      int var0 = Minecraft.getInstance().getWindow().getGuiScaledWidth();
      int var1 = Minecraft.getInstance().getWindow().getGuiScaledHeight();
      return e.identity().setOrtho(0.0F, (float)var0, (float)var1, 0.0F, 1000.0F, 21000.0F);
   }

   public static Matrix4f y() {
      return g;
   }

   private static v__76 t(int var0) {
      return new bR__6252(var0);
   }
}
