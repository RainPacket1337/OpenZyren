package a;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ModulesConfig extends ConfigFile {
   private static final Logger logger = LogManager.getLogger(ModulesConfig.class);

   public ModulesConfig() {
      super("modules.cfg");
   }

   @Override
   public void a(BufferedReader paramBufferedReader) throws IOException {
      ModuleManager localModuleManager = NavenClient.getInstance().getModuleManager();

      String localString;
      while ((localString = paramBufferedReader.readLine()) != null) {
         String[] localStringArray = localString.split(":", 3);
         if (localStringArray.length != 3) {
            logger.error("Failed to read line {}!", localString);
         } else {
            String localString2 = localStringArray[0];
            int localInt = Integer.parseInt(localStringArray[1]);
            boolean localBoolean = Boolean.parseBoolean(localStringArray[2]);

            try {
               Module localModule = localModuleManager.getModule(localString2);
               localModule.setMouseBind(localInt);
               localModule.setEnabled(localBoolean);
            } catch (ModuleNotFoundException caughtModuleNotFoundException) {
               logger.error("Failed to find module {}!", localString2);
            }
         }
      }
   }

   @Override
   public void a(BufferedWriter paramBufferedWriter) throws IOException {
      ModuleManager localModuleManager = NavenClient.getInstance().getModuleManager();

      for (Module localModule : new ArrayList<>(localModuleManager.getModules())) {
         paramBufferedWriter.write(String.format("%s:%d:%s\n", localModule.getName(), localModule.getMouseBind(), localModule.isEnabled()));
      }
   }
}
