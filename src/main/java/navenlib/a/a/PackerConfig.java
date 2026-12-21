package navenlib.a.a;

import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;

public class PackerConfig implements Cloneable {
   private int b = 512;
   private int c = 8192;
   private int d = 8192;
   private boolean e = true;

   public PackerConfig() {
   }

   private PackerConfig(PackerConfig paramPackerConfig) {
      this.b = paramPackerConfig.b;
      this.c = paramPackerConfig.c;
      this.d = paramPackerConfig.d;
      this.e = paramPackerConfig.e;
   }

   public PackerConfig b() {
      return new PackerConfig(this);
   }

   @Override
   public int hashCode() {
      int localInt = this.b;
      localInt = 31 * localInt + this.c;
      localInt = 31 * localInt + this.d;
      return 31 * localInt + (this.e ? 1 : 0);
   }

   @Override
   public boolean equals(Object paramObject) {
      return paramObject instanceof PackerConfig localPackerConfig ? this.b == localPackerConfig.b && this.c == localPackerConfig.c && this.d == localPackerConfig.d && this.e == localPackerConfig.e : false;
   }

   public MessagePacker newPacker(navenlib.a.a.b.MessageBufferOutput paramMessageBufferOutput) {
      return new MessagePacker(paramMessageBufferOutput, this);
   }

   public MessagePacker newPacker(OutputStream paramOutputStream) {
      return this.newPacker(new navenlib.a.a.b.OutputStreamBufferOutput(paramOutputStream, this.d));
   }

   public MessagePacker newPacker(WritableByteChannel paramWritableByteChannel) {
      return this.newPacker(new navenlib.a.a.b.ChannelBufferOutput(paramWritableByteChannel, this.d));
   }

   public MessageBufferPacker newBufferPacker() {
      return new MessageBufferPacker(this);
   }

   public PackerConfig b(int paramInt) {
      PackerConfig localPackerConfig = this.b();
      localPackerConfig.b = paramInt;
      return localPackerConfig;
   }

   public int d() {
      return this.b;
   }

   public PackerConfig c(int paramInt) {
      PackerConfig localPackerConfig = this.b();
      localPackerConfig.c = paramInt;
      return localPackerConfig;
   }

   public int e() {
      return this.c;
   }

   public PackerConfig d(int paramInt) {
      PackerConfig localPackerConfig = this.b();
      localPackerConfig.d = paramInt;
      return localPackerConfig;
   }

   public int f() {
      return this.d;
   }

   public PackerConfig b(boolean paramBoolean) {
      PackerConfig localPackerConfig = this.b();
      localPackerConfig.e = paramBoolean;
      return localPackerConfig;
   }

   public boolean g() {
      return this.e;
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public Object clone() throws CloneNotSupportedException {
      return this.b();
   }
}

