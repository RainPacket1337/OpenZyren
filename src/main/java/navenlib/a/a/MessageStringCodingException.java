package navenlib.a.a;

import java.nio.charset.CharacterCodingException;

public class MessageStringCodingException extends MessagePackException {
   public MessageStringCodingException(String paramString, CharacterCodingException paramCharacterCodingException) {
      super(paramString, paramCharacterCodingException);
   }

   public MessageStringCodingException(CharacterCodingException paramCharacterCodingException) {
      super(paramCharacterCodingException);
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

