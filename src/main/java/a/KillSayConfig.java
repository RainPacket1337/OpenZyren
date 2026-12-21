package a;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

public class KillSayConfig extends ConfigFile {
   public KillSayConfig() {
      super("killsays.cfg");
   }

   @Override
   public void a(BufferedReader paramBufferedReader) throws IOException {
      while (paramBufferedReader.readLine() != null) {
      }
   }

   @Override
   public void a(BufferedWriter paramBufferedWriter) throws IOException {
      for (String localString : KillSayModule.m) {
         paramBufferedWriter.write(localString + "\n");
      }
   }
}
