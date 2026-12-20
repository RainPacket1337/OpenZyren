package navenlib.a.a;

import java.nio.charset.CharacterCodingException;

public class t extends o {
   public t(String var1, CharacterCodingException var2) {
      super(var1, var2);
   }

   public t(CharacterCodingException var1) {
      super(var1);
   }

   public CharacterCodingException b() {
      return (CharacterCodingException)super.getCause();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public Throwable getCause() {
      return this.b();
   }
}

