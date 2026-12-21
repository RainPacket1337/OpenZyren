package a;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

public class ClickGuiConfig extends ConfigFile {
   public ClickGuiConfig() {
      super("clickgui.cfg");
   }

   @Override
   public void a(BufferedReader paramBufferedReader) throws IOException {
      try {
         ClickGuiScreen.c = (float)Integer.parseInt(paramBufferedReader.readLine());
         ClickGuiScreen.d = (float)Integer.parseInt(paramBufferedReader.readLine());
         ClickGuiScreen.e = (float)Integer.parseInt(paramBufferedReader.readLine());
         ClickGuiScreen.f = (float)Integer.parseInt(paramBufferedReader.readLine());
      } catch (Exception caughtException) {
      }
   }

   @Override
   public void a(BufferedWriter paramBufferedWriter) throws IOException {
      paramBufferedWriter.write((int)ClickGuiScreen.c + "\n");
      paramBufferedWriter.write((int)ClickGuiScreen.d + "\n");
      paramBufferedWriter.write((int)ClickGuiScreen.e + "\n");
      paramBufferedWriter.write((int)ClickGuiScreen.f + "\n");
   }
}
