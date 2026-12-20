package a;

import java.nio.ByteBuffer;
import org.lwjgl.BufferUtils;

public class C__43 {
   private int a = -1;

   public C__43(int var1, int var2, byte[] var3, d__64 var4, e__65 var5, e__65 var6) {
      ByteBuffer var7 = BufferUtils.createByteBuffer(var3.length);
      var7.put(var3);
      var7.flip();
      this.a(var1, var2, var7, var4, var5, var6);
   }

   public C__43(int var1, int var2, ByteBuffer var3, d__64 var4, e__65 var5, e__65 var6) {
      this.a(var1, var2, var3, var4, var5, var6);
   }

   private void a(int var1, int var2, ByteBuffer var3, d__64 var4, e__65 var5, e__65 var6) {
      this.a = bQ__6251.c();
      bQ__6251.s(this.a);
      bQ__6251.l();
      bQ__6251.c(3553, 10242, 10497);
      bQ__6251.c(3553, 10243, 10497);
      bQ__6251.c(3553, 10241, var5.a());
      bQ__6251.c(3553, 10240, var6.a());
      var3.rewind();
      bQ__6251.a(3553, 0, var4.a(), var1, var2, 0, var4.a(), 5121, var3);
      bQ__6251.s(0);
   }

   public int a() {
      return this.a;
   }

   public void b() {
      if (this.a != -1) {
         bQ__6251.f(this.a);
         this.a = -1;
      }
   }
}
