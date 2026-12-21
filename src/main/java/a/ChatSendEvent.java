package a;

public class ChatSendEvent extends CancelableClientEvent {
   private final String message;

   public String getMessage() {
      return this.message;
   }

   public ChatSendEvent(String paramString) {
      this.message = paramString;
   }
}
