package navenlib.a.a;

public final class MessagePackCode {
   public static final byte b = -128;
   public static final byte c = -128;
   public static final byte d = -112;
   public static final byte e = -96;
   public static final byte f = -64;
   public static final byte g = -63;
   public static final byte h = -62;
   public static final byte i = -61;
   public static final byte j = -60;
   public static final byte k = -59;
   public static final byte l = -58;
   public static final byte m = -57;
   public static final byte n = -56;
   public static final byte o = -55;
   public static final byte p = -54;
   public static final byte q = -53;
   public static final byte r = -52;
   public static final byte s = -51;
   public static final byte t = -50;
   public static final byte u = -49;
   public static final byte v = -48;
   public static final byte w = -47;
   public static final byte x = -46;
   public static final byte y = -45;
   public static final byte z = -44;
   public static final byte A = -43;
   public static final byte B = -42;
   public static final byte C = -41;
   public static final byte D = -40;
   public static final byte E = -39;
   public static final byte F = -38;
   public static final byte G = -37;
   public static final byte H = -36;
   public static final byte I = -35;
   public static final byte J = -34;
   public static final byte K = -33;
   public static final byte L = -32;
   public static final byte M = -1;

   public static final boolean b(byte paramByte) {
      int localInt = paramByte & 255;
      return localInt <= 127 || localInt >= 224;
   }

   public static final boolean c(byte paramByte) {
      return (paramByte & -128) == 0;
   }

   public static final boolean d(byte paramByte) {
      return (paramByte & -32) == -32;
   }

   public static final boolean e(byte paramByte) {
      return (paramByte & -32) == -96;
   }

   public static final boolean f(byte paramByte) {
      return (paramByte & -16) == -112;
   }

   public static final boolean g(byte paramByte) {
      return (paramByte & -16) == -128;
   }

   public static final boolean h(byte paramByte) {
      return (paramByte & -32) == -96;
   }
}


