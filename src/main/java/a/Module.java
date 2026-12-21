package a;

import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvents;
import tech.naven.d.ModuleInfo;

public class Module extends NamedComponent {
   protected static final Minecraft minecraft = Minecraft.getInstance();
   public static boolean moduleListDirty = true;
   private final AnimatedFloat animation = new AnimatedFloat(100.0F);
   private String name;
   private String displayName;
   private String description;
   private String suffix;
   private ModuleCategory category;
   private boolean enabled;
   private int keyBind = 0;
   private int mouseBind;

   public Module(String paramString, String paramString2, ModuleCategory paramModuleCategory) {
      this.name = paramString;
      this.description = paramString2;
      this.category = paramModuleCategory;
      super.setName(paramString);
      this.buildDisplayName();
   }

   public void setSuffix(String paramString) {
      if (paramString == null) {
         this.suffix = null;
         moduleListDirty = true;
      } else if (!paramString.equals(this.suffix)) {
         this.suffix = paramString;
         moduleListDirty = true;
      }
   }

   private void buildDisplayName() {
      StringBuilder localStringBuilder = new StringBuilder();
      char[] localCharArray = this.name.toCharArray();

      for (int index = 0; index < localCharArray.length - 1; index++) {
         if (Character.isLowerCase(localCharArray[index]) && Character.isUpperCase(localCharArray[index + 1])) {
            localStringBuilder.append(localCharArray[index]).append(" ");
         } else {
            localStringBuilder.append(localCharArray[index]);
         }
      }

      localStringBuilder.append(localCharArray[localCharArray.length - 1]);
      this.displayName = localStringBuilder.toString();
   }

   protected void initializeModule() {
      if (this.getClass().isAnnotationPresent(ModuleInfo.class)) {
         ModuleInfo localModuleInfo = this.getClass().getAnnotation(ModuleInfo.class);
         this.name = localModuleInfo.name();
         this.description = localModuleInfo.description();
         this.category = localModuleInfo.category();
         super.setName(this.name);
         this.buildDisplayName();
         NavenClient.getInstance().getComponentRegistry().register(this);
      }
   }

   public void onEnable() {
   }

   public void onDisable() {
   }

   public void setEnabled(boolean paramBoolean) {
      try {
         NavenClient localNavenClient = NavenClient.getInstance();
         if (paramBoolean) {
            this.enabled = true;
            localNavenClient.getEventBus().register(this);
            this.onEnable();
            if (!(this instanceof ClickGUIModule)) {
               HUDModule localHUDModule = (HUDModule)NavenClient.getInstance().getModuleManager().getModule(HUDModule.class);
               if (localHUDModule.settingModuleToggleSound.getValue()) {
                  minecraft.player.playSound(SoundEvents.WOODEN_BUTTON_CLICK_ON, 0.5F, 1.3F);
               }

               Notification localNotification = new Notification(NotificationLevel.SUCCESS, this.name + " Enabled!", 3000L);
               localNavenClient.getNotificationManager().a(localNotification);
            }
         } else {
            this.enabled = false;
            localNavenClient.getEventBus().unregister(this);
            this.onDisable();
            if (!(this instanceof ClickGUIModule)) {
               HUDModule localHUDModule2 = (HUDModule)NavenClient.getInstance().getModuleManager().getModule(HUDModule.class);
               if (localHUDModule2.settingModuleToggleSound.getValue()) {
                  minecraft.player.playSound(SoundEvents.WOODEN_BUTTON_CLICK_OFF, 0.5F, 0.8F);
               }

               Notification localNotification2 = new Notification(NotificationLevel.ERROR, this.name + " Disabled!", 3000L);
               localNavenClient.getNotificationManager().a(localNotification2);
            }
         }
      } catch (Throwable caughtThrowable) {
      }
   }

   public void toggle() {
      this.setEnabled(!this.enabled);
   }

   public AnimatedFloat getAnimation() {
      return this.animation;
   }

   @Override
   public String getName() {
      return this.name;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public String getDescription() {
      return this.description;
   }

   public String getSuffix() {
      return this.suffix;
   }

   public ModuleCategory getCategory() {
      return this.category;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public int getKeyBind() {
      return this.keyBind;
   }

   public int getMouseBind() {
      return this.mouseBind;
   }

   public Module() {
   }

   public void setKeyBind(int paramInt) {
      this.keyBind = paramInt;
   }

   public void setMouseBind(int paramInt) {
      this.mouseBind = paramInt;
   }
}
