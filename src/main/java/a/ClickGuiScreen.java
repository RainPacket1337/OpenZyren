package a;

import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import tech.naven.c.a.Subscribe;

public class ClickGuiScreen extends Screen {
   private static final Minecraft client = Minecraft.getInstance();
   public static float c = 100.0F;
   public static float d = 100.0F;
   public static float e = 400.0F;
   public static float f = 250.0F;
   ModuleCategory g = null;
   Module h = null;
   int[] i = new int[]{-1, -1};
   boolean j = false;
   AnimatedFloat k = new AnimatedFloat(100.0F);
   AnimatedFloat l = new AnimatedFloat(140.0F);
   AnimatedFloat m = new AnimatedFloat(100.0F);
   AnimatedFloat n = new AnimatedFloat(0.0F);
   AnimatedFloat o = new AnimatedFloat(0.0F);
   AnimatedFloat p = new AnimatedFloat(0.0F);
   HashMap<ModuleCategory, AnimatedFloat> q = new CategoryHoverAnimationMap(this);
   HashMap<ModuleCategory, AnimatedFloat> r = new CategoryAnimationMap(this);
   HashMap<ModuleCategory, List<Module>> s = new CategoryModuleMap(this);
   HashMap<Module, AnimatedFloat> t = new ModuleHoverAnimationMap(this);
   HashMap<Module, AnimatedFloat> u = new ModuleAnimationMap(this);
   HashMap<Value, AnimatedFloat> v = new SettingAnimationMap(this);
   String w = "";
   float x;
   float y;
   boolean z = false;
   boolean A = false;
   boolean B = false;
   boolean C = false;
   boolean D = false;
   ModuleCategory E = null;
   Module F = null;
   Module G = null;
   AnimatedFloat H = new AnimatedFloat(0.0F);
   AnimatedFloat I = new AnimatedFloat(0.0F);
   List<Module> J;
   List<Value> K;
   BooleanValue L;
   FloatValue M;
   FloatValue N;
   ModeValue O;
   int P;
   String Q;
   private boolean S = false;
   private long T;
   private float U = 0.0F;
   private AnimatedFloat V = new AnimatedFloat(0.0F);
   private MillisTimer W = new MillisTimer();
   private float X = 0.0F;
   private AnimatedFloat Y = new AnimatedFloat(0.0F);
   private MillisTimer Z = new MillisTimer();

   public ClickGuiScreen() {
      super(Component.nullToEmpty("Zyren"));
   }

   private static boolean b(Value paramValue, String paramString) {
      if (paramValue == null) {
         return false;
      } else {
         ValueType localValueType = paramValue.getType();
         return localValueType instanceof Enum && localValueType.name().equals(paramString);
      }
   }

   public void onClose() {
      NavenClient.getInstance().getConfigManager().d();
      NavenClient.getInstance().getEventBus().unregister(this);
      super.onClose();
   }

   public boolean mouseClicked(MouseButtonEvent paramMouseButtonEvent, boolean paramBoolean) {
      double localDouble = paramMouseButtonEvent.x();
      double localDouble2 = paramMouseButtonEvent.y();
      int localInt = paramMouseButtonEvent.button();
      if (localInt == 0) {
         this.S = true;
      }

      if (this.G == null || localInt != 3 && localInt != 4) {
         if (localInt != 2 && this.G == null) {
            if (this.F != null) {
               if (localInt == 0) {
                  this.F.toggle();
               } else if (localInt == 1) {
                  this.h = this.F;
                  this.K = NavenClient.getInstance().getValueManager().getValues(this.F);
                  this.p.c = 0.0F;
                  this.p.a = 0.0F;
               }
            }

            if (localInt == 0) {
               if (this.j && !this.C && !this.D) {
                  this.g = null;
                  this.h = null;
                  this.K = null;
               }

               if (this.B && this.E != null) {
                  this.g = this.E;
                  this.o.a = 0.0F;
                  this.o.c = 0.0F;
                  this.H.c = 5.0F;
                  this.H.a = 255.0F;
                  this.B = false;
               }

               boolean localBoolean = this.g != null
                  ? RenderUtils.a((int)localDouble, (int)localDouble2, c, d, c + e, d + 25.0F)
                  : RenderUtils.a((int)localDouble, (int)localDouble2, c, d, c + 100.0F, d + 40.0F);
               if ((this.g == null || !this.j) && localBoolean) {
                  this.a(localDouble, localDouble2);
                  this.D = true;
               }

               if (RenderUtils.a((int)localDouble, (int)localDouble2, c + e - 10.0F, d + f - 10.0F, c + e, d + f)) {
                  this.a(localDouble, localDouble2);
                  this.C = true;
               }

               if (this.L != null) {
                  this.L.setValue(!this.L.getValue());
               }

               if (this.M != null) {
                  this.N = this.M;
               }

               if (this.O != null) {
                  this.O.setSelectedIndex(this.P);
                  AnimatedFloat localAnimatedFloat = this.v.get(this.O);
                  localAnimatedFloat.c = 0.0F;
                  localAnimatedFloat.a = 255.0F;
               }
            }
         } else if (localInt == 2 && this.F != null) {
            this.G = this.F;
            this.T = System.currentTimeMillis();
         }

         return true;
      } else {
         this.G.setMouseBind(-localInt);
         this.G = null;
         return true;
      }
   }

   public boolean mouseReleased(MouseButtonEvent paramMouseButtonEvent) {
      int localInt = paramMouseButtonEvent.button();
      if (localInt == 0) {
         this.S = false;
      }

      if (this.C) {
         this.C = false;
         this.a(-1, -1);
      }

      if (this.D) {
         this.D = false;
         this.a(-1, -1);
      }

      if (this.N != null) {
         this.N = null;
      }

      return true;
   }

   public boolean keyPressed(KeyEvent paramKeyEvent) {
      if (this.G != null) {
         int localInt = paramKeyEvent.key();
         if (localInt == 256) {
            this.G.setMouseBind(0);
            this.G = null;
            return true;
         }

         this.G.setMouseBind(localInt);
         this.G = null;
      }

      return super.keyPressed(paramKeyEvent);
   }

   protected void init() {
      NavenClient.getInstance().getEventBus().register(this);
      this.v.forEach((paramValue, paramAnimatedFloat) -> {
         if (b(paramValue, "MODE")) {
            paramAnimatedFloat.c = 0.0F;
            paramAnimatedFloat.a = 255.0F;
         }
      });
   }

   public boolean mouseScrolled(double paramDouble, double paramDouble2, double paramDouble3, double paramDouble4) {
      if (this.G == null && RenderUtils.b((int)paramDouble, (int)paramDouble2, c + 5.0F, d + 20.0F, 100.0F, f - 5.0F)) {
         this.o.a = (float)((double)this.o.a + paramDouble4 * 15.0);
         this.W.a();
      }

      if (this.K != null && this.G == null && RenderUtils.b((int)paramDouble, (int)paramDouble2, c + 140.0F, d + 20.0F, e - 155.0F, f - 25.0F)) {
         this.p.a = (float)((double)this.p.a + paramDouble4 * 15.0);
         this.Z.a();
      }

      return true;
   }

   @Subscribe
   public void onRenderHud(RenderHudEvent paramRenderHudEvent) {
      if (client.screen == this) {
         RenderUtils.b(paramRenderHudEvent.getGuiGraphics(), c, d, this.k.c, this.l.c, 5.0F, 1073741824);
      }
   }

   @Subscribe
   public void onPostProcessMask(PostProcessMaskEvent paramPostProcessMaskEvent) {
      if ((paramPostProcessMaskEvent.getPhase() == EventPhase.BLUR || paramPostProcessMaskEvent.getPhase() == EventPhase.SHADOW) && client.screen == this) {
         RenderUtils.b(paramPostProcessMaskEvent.getPoseStack(), c, d, this.k.c, this.l.c, 5.0F, 1073741824);
      }
   }

   public void render(GuiGraphics paramGuiGraphics, int paramInt, int paramInt2, float paramFloat) {
      this.F = null;
      this.B = false;
      this.A = false;
      this.z = false;
      FontRenderer localFontRenderer = FontRegistry.a;
      if (this.g == null) {
         this.k.a = 100.0F;
         this.l.a = 140.0F;
      } else {
         this.k.a = e;
         this.l.a = f;
      }

      this.k.a(true);
      this.l.a(true);
      RenderUtils.b(paramGuiGraphics, c, d, this.k.c, this.l.c, 5.0F, ColorUtils.a(0, 0, 0, 40));

      for (ModuleCategory localModuleCategory : ModuleCategory.values()) {
         AnimatedFloat localAnimatedFloat = this.q.get(localModuleCategory);
         AnimatedFloat localAnimatedFloat2 = this.r.get(localModuleCategory);
         localAnimatedFloat2.a = this.g == null ? 255.0F : 0.0F;
         localAnimatedFloat.a(true);
         localAnimatedFloat2.a(true);
         float localFloat = (float)(localModuleCategory.ordinal() * 25) * (localAnimatedFloat2.c / 255.0F);
         if (localAnimatedFloat2.a >= 4.0F) {
            localFontRenderer.a(localAnimatedFloat2.c / 255.0F);
            FontRegistry.d.a(paramGuiGraphics, localModuleCategory.b(), (double)(c + 8.0F + localAnimatedFloat.c), (double)(d + 41.0F + localFloat), Color.WHITE, true, 0.4);
            localFontRenderer.a(paramGuiGraphics, localModuleCategory.a(), (double)(c + 25.0F + localAnimatedFloat.c), (double)(d + 40.0F + localFloat), Color.WHITE, true, 0.4);
            localFontRenderer.a(1.0F);
         }

         boolean localBoolean;
         float localFloat2 = localAnimatedFloat.a = (localBoolean = RenderUtils.a(paramInt, paramInt2, c, d + 40.0F + localFloat, c + 100.0F, d + 40.0F + localFloat + 20.0F)) ? 5.0F : 0.0F;
         if (localAnimatedFloat2.c >= 250.0F && localBoolean) {
            this.E = localModuleCategory;
            this.B = true;
         }
      }

      this.m.a(true);
      this.n.a(true);
      if (this.m.c > 5.0F) {
         localFontRenderer.a(this.m.c / 255.0F);
         localFontRenderer.a(paramGuiGraphics, this.w, (double)(c + 6.0F + this.n.c), (double)(d + 3.0F), Color.WHITE, true, 0.4);
      }

      localFontRenderer.a((255.0F - this.m.c) / 255.0F);
      localFontRenderer.a(paramGuiGraphics, "Zyren", (double)(c + 50.0F - localFontRenderer.a("Zyren", 0.75) / 2.0F), (double)(d + 5.0F), Color.WHITE, true, 0.75);
      localFontRenderer.a(1.0F);
      this.a(paramGuiGraphics, c, d);
      if (this.g != null) {
         this.m.a = 255.0F;
         this.w = "< " + this.g.a() + (this.h != null ? " / " + this.h.getName() + " - " + this.h.getDescription() : "");
         this.j = RenderUtils.a(paramInt, paramInt2, c + 8.0F, d + 5.0F, c + 5.0F + localFontRenderer.a(this.w, 0.4), (float)((double)(d + 5.0F) + localFontRenderer.a(true, 0.4F)));
         float localFloat3 = this.n.a = this.j && !this.C && !this.D ? -2.0F : 0.0F;
         if (this.o.a < -this.x) {
            this.o.a = -this.x;
         }

         if (this.o.a > 0.0F) {
            this.o.a = 0.0F;
         }

         this.o.a(true);
      } else {
         this.m.a = 4.0F;
      }

      PolygonClipper.beginMask(false);
      RenderUtils.b(paramGuiGraphics, c, d, this.k.c, this.l.c, 5.0F, Integer.MIN_VALUE);
      PolygonClipper.beginClip(true);
      float localFloat4 = c;
      float localFloat5 = d + 20.0F;
      float localFloat6 = this.k.c;
      float localFloat7 = Math.max(0.0F, this.l.c - 20.0F);
      paramGuiGraphics.enableScissor(
         (int)Math.floor((double)localFloat4), (int)Math.floor((double)localFloat5), (int)Math.ceil((double)(localFloat4 + localFloat6)), (int)Math.ceil((double)(localFloat5 + localFloat7))
      );
      List localList = this.s.get(this.g);
      if (localList != null) {
         this.J = localList;
         this.H.a = 255.0F;
      } else {
         this.H.a = 5.0F;
      }

      this.H.a(true);
      if (localList == null && this.H.c < 8.0F) {
         this.J = null;
      }

      if (this.J != null) {
         float localFloat8 = 0.0F;
         this.U = f - 25.0F;

         for (Module localModule : this.J) {
            boolean localBoolean2 = RenderUtils.b(paramInt, paramInt2, c + 5.0F, d + 20.0F, 120.0F, f - 25.0F)
               && RenderUtils.b(paramInt, paramInt2, c + 5.0F, d + 20.0F + localFloat8 + this.o.c, 120.0F, 25.0F)
               && this.H.c > 250.0F
               && this.G == null;
            AnimatedFloat localAnimatedFloat3 = this.u.get(localModule);
            localAnimatedFloat3.a = localModule.isEnabled() ? this.H.c : 6.0F;
            localAnimatedFloat3.a(true);
            int localInt = (int)this.H.c;
            int localInt2 = ColorUtils.a(54, 98, 236, (int)localAnimatedFloat3.c);
            int localInt3 = ColorUtils.a(36, 36, 36, localInt);
            RenderUtils.b(paramGuiGraphics, c + 5.0F, d + 20.0F + localFloat8 + this.o.c, 120.0F, 25.0F, 5.0F, localInt3);
            RenderUtils.b(paramGuiGraphics, c + 5.0F, d + 20.0F + localFloat8 + this.o.c, 120.0F, 25.0F, 5.0F, localInt2);
            Object localObject = this.t.get(localModule);
            if (localBoolean2) {
               ((AnimatedFloat)localObject).a = 150.0F;
               this.F = localModule;
            } else {
               ((AnimatedFloat)localObject).a = 5.0F;
            }

            ((AnimatedFloat)localObject).a(true);
            int localInt4 = ColorUtils.a(255, 255, 255, (int)((AnimatedFloat)localObject).c / 3);
            RenderUtils.b(paramGuiGraphics, c + 5.0F, d + 20.0F + localFloat8 + this.o.c, 120.0F, 25.0F, 5.0F, localInt4);
            localFontRenderer.a((float)localInt / 255.0F);
            localFontRenderer.a(paramGuiGraphics, localModule.getName(), (double)(c + 13.0F), (double)(d + 25.0F + localFloat8 + this.o.c), Color.WHITE, true, 0.4);
            localFontRenderer.a(1.0F);
            localFloat8 += 30.0F;
         }

         this.x = localFloat8 + 20.0F - f;
         this.U -= localFloat8 - 5.0F;
         float localFloat9 = this.x + f;
         if (localFloat9 > f - 25.0F) {
            this.V.a(true);
            this.V.a = this.W.a(1000.0) ? 0.0F : 255.0F;
            float localFloat10 = f - 25.0F;
            float localFloat11 = (float)MathUtils.a((double)(-this.o.c / -this.U), 0.0, 1.0);
            float localFloat12 = localFloat10 / localFloat9 * localFloat10;
            float localFloat13 = Math.max(localFloat12, 20.0F);
            float localFloat14 = localFloat11 * (localFloat10 - localFloat13);
            RenderUtils.b(paramGuiGraphics, c + 127.0F, d + 20.0F + localFloat14, 3.0F, localFloat13, 1.5F, RenderUtils.a(3630060, this.V.c / 255.0F));
         }
      }

      if (this.K != null) {
         boolean localBoolean3 = RenderUtils.b(paramInt, paramInt2, c + 140.0F, d + 20.0F, e - 155.0F, f - 25.0F);
         float localFloat15 = this.p.c;
         if (this.p.a < -this.y) {
            this.p.a = -this.y;
         }

         if (this.p.a > 0.0F) {
            this.p.a = 0.0F;
         }

         this.p.a(true);
         float localFloat16 = 0.0F;
         float localFloat17 = 0.0F;
         this.X = f - 25.0F;
         this.L = null;

         for (Value localValue : this.K) {
            if (localValue.isVisible() && b(localValue, "BOOLEAN")) {
               BooleanValue localBooleanValue = localValue.asBoolean();
               Object localObject2 = this.v.get(localBooleanValue);
               ((AnimatedFloat)localObject2).a = localBooleanValue.getValue() ? 255.0F : 0.0F;
               ((AnimatedFloat)localObject2).a(true);
               float localFloat18 = 0.4F;
               FontRenderer localFontRenderer2 = FontRegistry.a;
               byte localByte = 0;
               if (TextCharacterUtils.a(localValue.getName())) {
                  localFontRenderer2 = FontRegistry.c;
                  localFloat18 = 0.325F;
                  localByte = 2;
               }

               float localFloat19 = localFontRenderer2.a(localValue.getName(), (double)localFloat18) + 23.0F;
               if (localFloat16 + localFloat19 + 20.0F > e - 155.0F) {
                  localFloat16 = 0.0F;
                  localFloat17 += 20.0F;
               }

               if (localBoolean3 && RenderUtils.b(paramInt, paramInt2, c + 130.0F + localFloat16, d + localFloat17 + localFloat15 + 20.0F, localFloat19, 13.0F)) {
                  this.L = localBooleanValue;
               }

               int localInt5 = RotationTurnCalculator.b(localValue.getName(), (int)((AnimatedFloat)localObject2).c);
               RenderUtils.b(paramGuiGraphics, c + 140.0F + localFloat16, d + localFloat17 + localFloat15 + 20.0F, 12.0F, 12.0F, 2.0F, ColorUtils.a(0, 0, 0, 150));
               RenderUtils.b(paramGuiGraphics, c + 142.0F + localFloat16, d + localFloat17 + localFloat15 + 22.0F, 8.0F, 8.0F, 2.0F, localInt5);
               localFontRenderer2.a(paramGuiGraphics, localValue.getName(), (double)(c + 155.0F + localFloat16), (double)(d + localFloat17 + localFloat15 + 19.0F + (float)localByte), Color.WHITE, true, (double)localFloat18);
               localFloat16 += localFloat19;
            }
         }

         localFloat17 += 10.0F;
         this.M = null;

         for (Value localValue2 : this.K) {
            if (localValue2.isVisible() && b(localValue2, "FLOAT")) {
               FloatValue localFloatValue = localValue2.asFloat();
               AnimatedFloat localAnimatedFloat4 = this.v.get(localFloatValue);
               if (localBoolean3 && RenderUtils.b(paramInt, paramInt2, c + 140.0F, d + localFloat17 + localFloat15 + 39.5F, e - 155.0F, 10.0F)) {
                  this.M = localFloatValue;
               }

               localFontRenderer.a(paramGuiGraphics, localValue2.getName(), (double)(c + 140.0F), (double)(d + localFloat17 + localFloat15 + 25.0F), Color.WHITE, true, 0.4);
               String localString = (float)Math.round(localFloatValue.getValue() * 100.0F) / 100.0F + " / " + localFloatValue.getMaximum();
               localFontRenderer.a(paramGuiGraphics, localString, (double)(c + e - localFontRenderer.a(localString, 0.4) - 15.0F), (double)(d + localFloat17 + localFloat15 + 25.0F), Color.WHITE, true, 0.4);
               float localFloat20 = (localFloatValue.getValue() - localFloatValue.getMinimum()) / (localFloatValue.getMaximum() - localFloatValue.getMinimum());
               int localInt6 = RotationTurnCalculator.d(localValue2.getName(), 255);
               RenderUtils.b(paramGuiGraphics, c + 140.0F, d + localFloat17 + localFloat15 + 42.0F, e - 155.0F, 5.0F, 3.0F, ColorUtils.a(0, 0, 0, 150));
               localAnimatedFloat4.a = (e - 155.0F) * localFloat20;
               localAnimatedFloat4.a(true);
               RenderUtils.b(paramGuiGraphics, c + 140.0F, d + localFloat17 + localFloat15 + 42.0F, localAnimatedFloat4.c, 5.0F, 3.0F, localInt6);
               RenderUtils.b(paramGuiGraphics, c + 135.0F + localAnimatedFloat4.c, d + localFloat17 + localFloat15 + 39.5F, 10.0F, 10.0F, 5.0F, ColorUtils.a(255, 255, 255, 255));
               localFloat17 += 25.0F;
            }
         }

         this.O = null;

         for (Value localValue3 : this.K) {
            if (localValue3.isVisible() && b(localValue3, "MODE")) {
               ModeValue localModeValue = localValue3.asMode();
               AnimatedFloat localAnimatedFloat5 = this.v.get(localModeValue);
               localAnimatedFloat5.a(true);
               localFontRenderer.a(paramGuiGraphics, localValue3.getName(), (double)(c + 140.0F), (double)(d + localFloat17 + localFloat15 + 25.0F), Color.WHITE, true, 0.4);
               localFloat16 = 0.0F;
               localFloat17 += 15.0F;

               for (int index = 0; index < localModeValue.getModes().length; index++) {
                  String localString2 = localModeValue.getModes()[index];
                  float localFloat21 = localFontRenderer.a(localString2, 0.4) + 20.0F;
                  if (localFloat16 + localFloat21 + 20.0F > e - 155.0F) {
                     localFloat16 = 0.0F;
                     localFloat17 += 20.0F;
                  }

                  if (localBoolean3 && RenderUtils.b(paramInt, paramInt2, c + 140.0F + localFloat16, d + localFloat17 + localFloat15 + 25.0F, localFloat21, 13.0F)) {
                     this.O = localModeValue;
                     this.P = index;
                  }

                  int localInt7 = ColorUtils.a(54, 98, 236, localModeValue.isMode(localString2) ? (int)localAnimatedFloat5.c : 10);
                  RenderUtils.b(paramGuiGraphics, c + 140.0F + localFloat16, d + localFloat17 + localFloat15 + 27.0F, 10.0F, 10.0F, 5.0F, ColorUtils.a(0, 0, 0, 150));
                  RenderUtils.b(paramGuiGraphics, c + 141.0F + localFloat16, d + localFloat17 + localFloat15 + 28.0F, 8.0F, 8.0F, 5.0F, localInt7);
                  localFontRenderer.a(paramGuiGraphics, localString2, (double)(c + 152.0F + localFloat16), (double)(d + localFloat17 + localFloat15 + 25.0F), Color.WHITE, true, 0.4);
                  localFloat16 += localFloat21;
               }

               localFloat17 += 20.0F;
            }
         }

         this.y = localFloat17 - f + 25.0F;
         this.X -= localFloat17;
         float localFloat22 = this.y + f;
         if (localFloat22 > f - 25.0F) {
            this.Y.a(true);
            this.Y.a = this.Z.a(1000.0) ? 0.0F : 255.0F;
            float localFloat23 = f - 25.0F;
            float localFloat24 = (float)MathUtils.a((double)(-this.p.c / -this.X), 0.0, 1.0);
            float localFloat25 = localFloat23 / localFloat22 * localFloat23;
            float localFloat26 = Math.max(localFloat25, 20.0F);
            float localFloat27 = localFloat24 * (localFloat23 - localFloat26);
            RenderUtils.b(paramGuiGraphics, c + e - 8.0F, d + 20.0F + localFloat27, 3.0F, localFloat26, 1.5F, RenderUtils.a(3630060, this.Y.c / 255.0F));
         }
      }

      if (this.N != null) {
         float localFloat28 = ((float)paramInt - c - 140.0F) / (e - 160.0F);
         float localFloat29 = this.N.getMinimum() + (this.N.getMaximum() - this.N.getMinimum()) * localFloat28;
         if (localFloat29 < this.N.getMinimum()) {
            localFloat29 = this.N.getMinimum();
         }

         if (localFloat29 > this.N.getMaximum()) {
            localFloat29 = this.N.getMaximum();
         }

         localFloat29 = (float)Math.round(localFloat29 / this.N.getIncrement()) * this.N.getIncrement();
         this.N.setValue(localFloat29);
      }

      if (this.D && this.S) {
         c = c + (float)(paramInt - this.i[0]);
         d = d + (float)(paramInt2 - this.i[1]);
         this.a(paramInt, paramInt2);
      }

      if (this.J != null && !this.j && this.C && this.S) {
         e = e + (float)(paramInt - this.i[0]);
         f = f + (float)(paramInt2 - this.i[1]);
         if (e < 500.0F) {
            e = 500.0F;
         }

         if (f < 300.0F) {
            f = 300.0F;
         }

         this.a(paramInt, paramInt2);
      }

      paramGuiGraphics.disableScissor();
      if (this.G != null) {
         this.I.a = 250.0F;
         this.Q = this.G.getName();
      } else {
         this.I.a = 5.0F;
      }

      this.I.a(true);
      if (this.I.c > 6.0F) {
         float localFloat30 = this.I.c / 255.0F;
         RenderUtils.b(paramGuiGraphics, 0.0F, 0.0F, (float)this.width, (float)this.height, 0.0F, ColorUtils.a(124, 124, 124, (int)(13.0F * localFloat30)));
         float localFloat31 = 400.0F;
         float localFloat32 = 180.0F;
         float localFloat33 = ((float)this.width - localFloat31) / 2.0F;
         float localFloat34 = ((float)this.height - localFloat32) / 2.0F;

         for (int index2 = 3; index2 >= 1; index2--) {
            RenderUtils.b(
               paramGuiGraphics,
               localFloat33 - (float)(index2 * 4),
               localFloat34 - (float)(index2 * 4),
               localFloat31 + (float)(index2 * 8),
               localFloat32 + (float)(index2 * 8),
               12.0F + (float)(index2 * 2),
               ColorUtils.a(0, 0, 0, (int)(12.0F * localFloat30))
            );
         }

         RenderUtils.b(paramGuiGraphics, localFloat33, localFloat34, localFloat31, localFloat32, 12.0F, ColorUtils.a(10, 10, 14, (int)(220.0F * localFloat30)));
         String localString3 = "KEYBIND";
         float localFloat35 = 0.75F;
         float localFloat36 = FontRegistry.f.a(localString3, (double)localFloat35);
         this.b(paramGuiGraphics, FontRegistry.f, localString3, localFloat33 + (localFloat31 - localFloat36) / 2.0F, localFloat34 + 45.0F, 16777215, localFloat35, (int)(150.0F * localFloat30), 3);
         String localString4 = "Module: " + this.Q;
         float localFloat37 = 0.5625F;
         float localFloat38 = FontRegistry.e.a(localString4, (double)localFloat37);
         FontRegistry.e
            .a(
               paramGuiGraphics,
               localString4,
               (double)(localFloat33 + (localFloat31 - localFloat38) / 2.0F),
               (double)(localFloat34 + 75.0F),
               new Color(255, 255, 255, (int)(255.0F * localFloat30)),
               false,
               (double)localFloat37
            );
         String localString5 = "Press any key to bind";
         float localFloat39 = 0.5F;
         float localFloat40 = FontRegistry.e.a(localString5, (double)localFloat39);
         FontRegistry.e
            .a(
               paramGuiGraphics,
               localString5,
               (double)(localFloat33 + (localFloat31 - localFloat40) / 2.0F),
               (double)(localFloat34 + 105.0F),
               new Color(204, 204, 204, (int)(255.0F * localFloat30)),
               false,
               (double)localFloat39
            );
         this.b(paramGuiGraphics, localFloat33, localFloat34, localFloat31, localFloat30);
         String localString6 = "Press ESC to cancel";
         float localFloat41 = 0.4375F;
         float localFloat42 = FontRegistry.e.a(localString6, (double)localFloat41);
         FontRegistry.e
            .a(
               paramGuiGraphics,
               localString6,
               (double)(localFloat33 + (localFloat31 - localFloat42) / 2.0F),
               (double)(localFloat34 + 155.0F),
               new Color(204, 204, 204, (int)(255.0F * localFloat30)),
               false,
               (double)localFloat41
            );
      }

      if (this.g != null) {
         FontRegistry.d.a(0.5F);
         FontRegistry.d.a(paramGuiGraphics, IconGlyphs.a, (double)(c + this.k.c - 10.0F), (double)(d + this.l.c - 10.0F), Color.WHITE, false, 0.3);
         FontRegistry.d.a(1.0F);
      }

      PolygonClipper.reset();
   }

   public void a(double paramDouble, double paramDouble2) {
      this.a((int)paramDouble, (int)paramDouble2);
   }

   public void a(int paramInt, int paramInt2) {
      this.i[0] = paramInt;
      this.i[1] = paramInt2;
   }

   private void b(GuiGraphics paramGuiGraphics, FontRenderer paramFontRenderer, String paramString, float paramFloat, float paramFloat2, int paramInt, float paramFloat3, int paramInt2, int paramInt3) {
      int localInt = paramInt >> 16 & 0xFF;
      int localInt2 = paramInt >> 8 & 0xFF;
      int localInt3 = paramInt & 0xFF;
      int localInt4 = Math.min(255, Math.max(0, paramInt2) / 3);
      Color localColor = new Color(localInt, localInt2, localInt3, localInt4);

      for (int index = -paramInt3; index <= paramInt3; index += paramInt3) {
         for (int index2 = -paramInt3; index2 <= paramInt3; index2 += paramInt3) {
            if (index != 0 || index2 != 0) {
               paramFontRenderer.a(paramGuiGraphics, paramString, (double)(paramFloat + (float)index), (double)(paramFloat2 + (float)index2), localColor, false, (double)paramFloat3);
            }
         }
      }

      paramFontRenderer.a(paramGuiGraphics, paramString, (double)paramFloat, (double)paramFloat2, new Color(255, 255, 255, Math.max(0, paramInt2)), true, (double)paramFloat3);
   }

   private void b(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4) {
      FontRenderer localFontRenderer = FontRegistry.f;
      float localFloat = 0.625F;
      String localString = "•";
      float localFloat2 = localFontRenderer.a(localString, (double)localFloat);
      float localFloat3 = 10.0F;
      float localFloat4 = localFloat2 * 3.0F + localFloat3 * 2.0F;
      float localFloat5 = paramFloat + (paramFloat3 - localFloat4) / 2.0F;
      long localLong = (System.currentTimeMillis() - this.T) % 1400L;

      for (int index = 0; index < 3; index++) {
         float localFloat6 = localFloat5 + (float)index * (localFloat2 + localFloat3);
         float localFloat7 = 0.0F;
         long localLong2 = (long)index * 150L;
         long localLong3 = localLong2 + 300L;
         if (localLong >= localLong2 && localLong <= localLong3) {
            float localFloat8 = (float)(localLong - localLong2) / 300.0F;
            localFloat7 = (float)(Math.sin((double)(localFloat8 * (float) Math.PI)) * 6.0);
         }

         localFontRenderer.a(paramGuiGraphics, localString, (double)localFloat6, (double)(paramFloat2 + 125.0F - localFloat7), new Color(255, 255, 255, (int)(255.0F * paramFloat4)), false, (double)localFloat);
      }
   }

   private void b(GuiGraphics paramGuiGraphics, Module paramModule, float paramFloat, float paramFloat2, float paramFloat3, boolean paramBoolean) {
      int localInt = paramModule.getMouseBind();
      if (localInt != 0) {
         String localString = KeyNames.a(localInt);
         if (localString != null && !localString.equalsIgnoreCase("None")) {
            boolean localBoolean = paramModule.isEnabled();
            FontRenderer localFontRenderer = localBoolean ? FontRegistry.f : FontRegistry.e;
            float localFloat = 0.5F;
            float localFloat2 = localFontRenderer.a(localString, (double)localFloat);
            float localFloat3 = paramFloat + paramFloat3 - localFloat2 - 10.0F;
            float localFloat4 = paramFloat2 + 4.5F;
            int localInt2 = localBoolean ? 16777215 : (paramBoolean ? 13421772 : 11184810);
            int localInt3 = localBoolean ? 150 : (paramBoolean ? 100 : 0);
            if (localInt3 > 0) {
               int localInt4 = localInt2 >> 16 & 0xFF;
               int localInt5 = localInt2 >> 8 & 0xFF;
               int localInt6 = localInt2 & 0xFF;
               int localInt7 = Math.min(255, localInt3 / 3);
               Color localColor = new Color(localInt4, localInt5, localInt6, localInt7);

               for (byte index = -2; index <= 2; index += 2) {
                  for (byte index2 = -2; index2 <= 2; index2 += 2) {
                     if (index != 0 || index2 != 0) {
                        localFontRenderer.a(paramGuiGraphics, localString, (double)(localFloat3 + (float)index), (double)(localFloat4 + (float)index2), localColor, false, (double)localFloat);
                     }
                  }
               }
            }

            localFontRenderer.a(paramGuiGraphics, localString, (double)localFloat3, (double)localFloat4, new Color(localInt2), true, (double)localFloat);
         }
      }
   }

   private void a(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2) {
      String localString = "B站关注657568864";
      FontRenderer localFontRenderer = FontRegistry.c != null ? FontRegistry.c : FontRegistry.a;
      float localFloat = 0.28F;
      float localFloat2 = paramFloat + 50.0F - localFontRenderer.a(localString, (double)localFloat) / 2.0F;
      float localFloat3 = paramFloat2 + 29.0F;
      float localFloat4 = (float)(System.currentTimeMillis() % 4000L) / 4000.0F;
      localFontRenderer.a(1.0F);

      for (int index = 0; index < localString.length(); index++) {
         String localString2 = String.valueOf(localString.charAt(index));
         int localInt = Color.HSBtoRGB((localFloat4 + (float)index * 0.04F) % 1.0F, 0.75F, 1.0F);
         localFontRenderer.a(paramGuiGraphics, localString2, (double)localFloat2, (double)localFloat3, new Color(localInt), true, (double)localFloat);
         localFloat2 += localFontRenderer.a(localString2, (double)localFloat);
      }
   }
}
