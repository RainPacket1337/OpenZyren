package navenlib.a.a;

import navenlib.a.a.b.ArrayBufferInput;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.CodingErrorAction;

public class UnpackerConfig implements Cloneable {
   private boolean b = true;
   private boolean c = true;
   private CodingErrorAction d = CodingErrorAction.REPLACE;
   private CodingErrorAction e = CodingErrorAction.REPLACE;
   private int f = Integer.MAX_VALUE;
   private int g = 8192;
   private int h = 8192;

   public UnpackerConfig() {
   }

   private UnpackerConfig(UnpackerConfig paramUnpackerConfig) {
      this.b = paramUnpackerConfig.b;
      this.c = paramUnpackerConfig.c;
      this.d = paramUnpackerConfig.d;
      this.e = paramUnpackerConfig.e;
      this.f = paramUnpackerConfig.f;
      this.g = paramUnpackerConfig.g;
   }

   public UnpackerConfig b() {
      return new UnpackerConfig(this);
   }

   @Override
   public int hashCode() {
      int localInt = this.b ? 1 : 0;
      localInt = 31 * localInt + (this.c ? 1 : 0);
      localInt = 31 * localInt + (this.d != null ? this.d.hashCode() : 0);
      localInt = 31 * localInt + (this.e != null ? this.e.hashCode() : 0);
      localInt = 31 * localInt + this.f;
      localInt = 31 * localInt + this.g;
      return 31 * localInt + this.h;
   }

   @Override
   public boolean equals(Object paramObject) {
      return paramObject instanceof UnpackerConfig localUnpackerConfig
         ? this.b == localUnpackerConfig.b && this.c == localUnpackerConfig.c && this.d == localUnpackerConfig.d && this.e == localUnpackerConfig.e && this.f == localUnpackerConfig.f && this.h == localUnpackerConfig.h && this.g == localUnpackerConfig.g
         : false;
   }

   public MessageUnpacker newUnpacker(navenlib.a.a.b.MessageBufferInput paramMessageBufferInput) {
      return new MessageUnpacker(paramMessageBufferInput, this);
   }

   public MessageUnpacker newUnpacker(InputStream paramInputStream) {
      return this.newUnpacker(new navenlib.a.a.b.InputStreamBufferInput(paramInputStream, this.g));
   }

   public MessageUnpacker newUnpacker(ReadableByteChannel paramReadableByteChannel) {
      return this.newUnpacker(new navenlib.a.a.b.ChannelBufferInput(paramReadableByteChannel, this.g));
   }

   public MessageUnpacker newUnpacker(byte[] paramByteArray) {
      return this.newUnpacker(new ArrayBufferInput(paramByteArray));
   }

   public MessageUnpacker newUnpacker(byte[] paramByteArray, int paramInt, int paramInt2) {
      return this.newUnpacker(new ArrayBufferInput(paramByteArray, paramInt, paramInt2));
   }

   public MessageUnpacker newUnpacker(ByteBuffer paramByteBuffer) {
      return this.newUnpacker(new navenlib.a.a.b.ByteBufferInput(paramByteBuffer));
   }

   public UnpackerConfig b(boolean paramBoolean) {
      UnpackerConfig localUnpackerConfig = this.b();
      localUnpackerConfig.b = paramBoolean;
      return localUnpackerConfig;
   }

   public boolean c() {
      return this.b;
   }

   public UnpackerConfig c(boolean paramBoolean) {
      UnpackerConfig localUnpackerConfig = this.b();
      localUnpackerConfig.c = paramBoolean;
      return localUnpackerConfig;
   }

   public boolean d() {
      return this.c;
   }

   public UnpackerConfig b(CodingErrorAction paramCodingErrorAction) {
      UnpackerConfig localUnpackerConfig = this.b();
      localUnpackerConfig.d = paramCodingErrorAction;
      return localUnpackerConfig;
   }

   public CodingErrorAction e() {
      return this.d;
   }

   public UnpackerConfig c(CodingErrorAction paramCodingErrorAction) {
      UnpackerConfig localUnpackerConfig = this.b();
      localUnpackerConfig.e = paramCodingErrorAction;
      return localUnpackerConfig;
   }

   public CodingErrorAction f() {
      return this.e;
   }

   public UnpackerConfig b(int paramInt) {
      UnpackerConfig localUnpackerConfig = this.b();
      localUnpackerConfig.f = paramInt;
      return localUnpackerConfig;
   }

   public int g() {
      return this.f;
   }

   public UnpackerConfig c(int paramInt) {
      UnpackerConfig localUnpackerConfig = this.b();
      localUnpackerConfig.h = paramInt;
      return localUnpackerConfig;
   }

   public int h() {
      return this.h;
   }

   public UnpackerConfig d(int paramInt) {
      UnpackerConfig localUnpackerConfig = this.b();
      localUnpackerConfig.g = paramInt;
      return localUnpackerConfig;
   }

   public int i() {
      return this.g;
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public Object clone() throws CloneNotSupportedException {
      return this.b();
   }
}

