package a;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ModeValue extends Value {
   private final String[] modes;
   private final Consumer<Value> changeListener;
   private int selectedIndex;

   public ModeValue(NamedComponent paramNamedComponent, String paramString, String[] paramStringArray, int paramInt, Consumer<Value> paramConsumer, Supplier<Boolean> paramSupplier) {
      super(paramNamedComponent, paramString, paramSupplier);
      this.changeListener = paramConsumer;
      this.modes = paramStringArray;
      this.selectedIndex = paramInt;
   }

   public boolean isMode(String paramString) {
      return this.getValue().equalsIgnoreCase(paramString);
   }

   @Override
   public ValueType getType() {
      return ValueType.MODE;
   }

   @Override
   public ModeValue asMode() {
      return this;
   }

   public String getValue() {
      return this.modes[this.selectedIndex];
   }

   public void setSelectedIndex(int paramInt) {
      this.selectedIndex = paramInt;
      if (this.changeListener != null) {
         this.changeListener.accept(this);
      }
   }

   public String[] getModes() {
      return this.modes;
   }

   public Consumer<Value> getChangeListener() {
      return this.changeListener;
   }

   public int getSelectedIndex() {
      return this.selectedIndex;
   }
}
