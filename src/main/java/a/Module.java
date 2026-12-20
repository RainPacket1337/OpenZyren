package a;

import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvents;
import tech.naven.d.ModuleInfo;

public class Module extends NamedComponent {
   protected static final Minecraft b = Minecraft.getInstance();
   public static boolean c = true;
   private final bJ__624a d = new bJ__624a(100.0F);
   private String e;
   private String f;
   private String g;
   private String h;
   private ModuleCategory i;
   private boolean j;
   private int k = 0;
   private int l;

   public Module(String var1, String var2, ModuleCategory var3) {
      this.e = var1;
      this.g = var2;
      this.i = var3;
      super.b(var1);
      this.a();
   }

   public void a(String var1) {
      if (var1 == null) {
         this.h = null;
         c = true;
      } else if (!var1.equals(this.h)) {
         this.h = var1;
         c = true;
      }
   }

   private void a() {
      StringBuilder var1 = new StringBuilder();
      char[] var2 = this.e.toCharArray();

      for (int var3 = 0; var3 < var2.length - 1; var3++) {
         if (Character.isLowerCase(var2[var3]) && Character.isUpperCase(var2[var3 + 1])) {
            var1.append(var2[var3]).append(" ");
         } else {
            var1.append(var2[var3]);
         }
      }

      var1.append(var2[var2.length - 1]);
      this.f = var1.toString();
   }

   protected void d() {
      if (this.getClass().isAnnotationPresent(ModuleInfo.class)) {
         ModuleInfo var1 = this.getClass().getAnnotation(ModuleInfo.class);
         this.e = var1.b();
         this.g = var1.c();
         this.i = var1.d();
         super.b(this.e);
         this.a();
         NavenClient.b().f().a(this);
      }
   }

   public void e() {
   }

   public void f() {
   }

   public void a(boolean var1) {
      try {
         NavenClient var2 = NavenClient.b();
         if (var1) {
            this.j = true;
            var2.c().a(this);
            this.e();
            if (!(this instanceof ClickGUIModule)) {
               HUDModule var3 = (HUDModule)NavenClient.b().h().a(HUDModule.class);
               if (var3.t.l()) {
                  b.player.playSound(SoundEvents.WOODEN_BUTTON_CLICK_ON, 0.5F, 1.3F);
               }

               dE__6445 var4 = new dE__6445(f__66.SUCCESS, this.e + " Enabled!", 3000L);
               var2.k().a(var4);
            }
         } else {
            this.j = false;
            var2.c().b(this);
            this.f();
            if (!(this instanceof ClickGUIModule)) {
               HUDModule var6 = (HUDModule)NavenClient.b().h().a(HUDModule.class);
               if (var6.t.l()) {
                  b.player.playSound(SoundEvents.WOODEN_BUTTON_CLICK_OFF, 0.5F, 0.8F);
               }

               dE__6445 var7 = new dE__6445(f__66.ERROR, this.e + " Disabled!", 3000L);
               var2.k().a(var7);
            }
         }
      } catch (Throwable var5) {
      }
   }

   public void g() {
      this.a(!this.j);
   }

   public bJ__624a h() {
      return this.d;
   }

   @Override
   public String b() {
      return this.e;
   }

   public String i() {
      return this.f;
   }

   public String j() {
      return this.g;
   }

   public String k() {
      return this.h;
   }

   public ModuleCategory l() {
      return this.i;
   }

   public boolean m() {
      return this.j;
   }

   public int n() {
      return this.k;
   }

   public int o() {
      return this.l;
   }

   public Module() {
   }

   public void a(int var1) {
      this.k = var1;
   }

   public void b(int var1) {
      this.l = var1;
   }
}
