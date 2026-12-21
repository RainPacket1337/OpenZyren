package a;

import java.util.function.Supplier;

public abstract class Value {
   private final NamedComponent owner;
   private final String name;
   private final Supplier<Boolean> visibility;

   protected Value(NamedComponent paramNamedComponent, String paramString, Supplier<Boolean> paramSupplier) {
      this.owner = paramNamedComponent;
      this.name = paramString;
      this.visibility = paramSupplier;
      NavenClient.getInstance().getValueManager().register(this);
   }

   public abstract ValueType getType();

   public BooleanValue asBoolean() {
      throw new UnsupportedValueTypeException();
   }

   public FloatValue asFloat() {
      throw new UnsupportedValueTypeException();
   }

   public StringValue asString() {
      throw new UnsupportedValueTypeException();
   }

   public ModeValue asMode() {
      throw new UnsupportedValueTypeException();
   }

   public boolean isVisible() {
      return this.visibility == null || this.visibility.get();
   }

   public NamedComponent getOwner() {
      return this.owner;
   }

   public String getName() {
      return this.name;
   }

   public Supplier<Boolean> getVisibility() {
      return this.visibility;
   }
}
