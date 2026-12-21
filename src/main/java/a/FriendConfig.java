package a;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

public class FriendConfig extends ConfigFile {
   public FriendConfig() {
      super("friend.cfg");
   }

   @Override
   public void a(BufferedReader paramBufferedReader) throws IOException {
      String localString;
      while ((localString = paramBufferedReader.readLine()) != null) {
         FriendList.b(localString);
      }
   }

   @Override
   public void a(BufferedWriter paramBufferedWriter) throws IOException {
      for (String localString : FriendList.a()) {
         paramBufferedWriter.write(localString + "\n");
      }
   }
}
