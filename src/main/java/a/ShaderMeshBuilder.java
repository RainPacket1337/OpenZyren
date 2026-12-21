package a;

public class ShaderMeshBuilder extends MeshBuilder {
   private final ShaderProgram s;

   public ShaderMeshBuilder(ShaderProgram paramShaderProgram, MeshPrimitive paramMeshPrimitive, MeshAttribute... paramMeshAttributeArray) {
      super(paramMeshPrimitive, paramMeshAttributeArray);
      this.s = paramShaderProgram;
   }

   @Override
   protected void f() {
      this.s.a();
   }
}
