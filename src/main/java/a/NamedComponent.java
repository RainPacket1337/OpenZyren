package a;

public abstract class NamedComponent {
   private String componentName;

   public String getName() {
      return this.componentName;
   }

   public void setName(String paramString) {
      this.componentName = paramString;
   }
}
