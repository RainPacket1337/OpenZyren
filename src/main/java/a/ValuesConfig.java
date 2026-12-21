package a;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ValuesConfig extends ConfigFile {
   private static final Logger logger = LogManager.getLogger(ValuesConfig.class);

   public ValuesConfig() {
      super("values.cfg");
   }

   @Override
   public void a(BufferedReader paramBufferedReader) throws IOException {
      ValueManager localValueManager = NavenClient.getInstance().getValueManager();
      ComponentRegistry localComponentRegistry = NavenClient.getInstance().getComponentRegistry();

      String localString;
      while ((localString = paramBufferedReader.readLine()) != null) {
         try {
            String[] localStringArray = localString.split(":", 4);
            if (localStringArray.length != 4) {
               logger.error("Failed to read line {}!", localString);
            } else {
               String localString2 = localStringArray[0];
               String localString3 = localStringArray[1];
               String localString4 = localStringArray[2];
               String localString5 = localStringArray[3];
               NamedComponent localNamedComponent = localComponentRegistry.getComponent(localString3);
               switch (localString2) {
                  case "B":
                     localValueManager.getValue(localNamedComponent, localString4).asBoolean().setValue(Boolean.parseBoolean(localString5));
                     break;
                  case "F":
                     localValueManager.getValue(localNamedComponent, localString4).asFloat().setValue(Float.parseFloat(localString5));
                     break;
                  case "S":
                     localValueManager.getValue(localNamedComponent, localString4).asString().setValue(localString5);
                     break;
                  case "M":
                     int localInt = Integer.parseInt(localString5);
                     ModeValue localModeValue = localValueManager.getValue(localNamedComponent, localString4).asMode();
                     if (localInt >= 0 && localInt < localModeValue.getModes().length) {
                        localModeValue.setSelectedIndex(localInt);
                        break;
                     }

                     logger.error("Failed to read mode value {}!", localString);
                     break;
                  default:
                     logger.error("Unknown value type of {}!", localString3);
               }
            }
         } catch (Exception caughtException) {
            logger.error("Failed to read value {}!", localString);
         }
      }
   }

   @Override
   public void a(BufferedWriter paramBufferedWriter) throws IOException {
      ValueManager localValueManager = NavenClient.getInstance().getValueManager();

      for (Value localValue : localValueManager.getAllValues()) {
         try {
            ValueType localValueType = localValue.getType();
            switch (ValueTypeSwitchTable.a[localValueType.ordinal()]) {
               case 1:
                  paramBufferedWriter.write(String.format("B:%s:%s:%s\n", localValue.getOwner().getName(), localValue.getName(), localValue.asBoolean().getValue()));
                  break;
               case 2:
                  paramBufferedWriter.write(String.format("F:%s:%s:%s\n", localValue.getOwner().getName(), localValue.getName(), localValue.asFloat().getValue()));
                  break;
               case 3:
                  paramBufferedWriter.write(String.format("S:%s:%s:%s\n", localValue.getOwner().getName(), localValue.getName(), localValue.asString().getValue()));
                  break;
               case 4:
                  paramBufferedWriter.write(String.format("M:%s:%s:%s\n", localValue.getOwner().getName(), localValue.getName(), localValue.asMode().getSelectedIndex()));
                  break;
               default:
                  logger.error("Unknown value type of {}!", localValue.getOwner().getName());
            }
         } catch (Exception caughtException) {
            logger.error("Failed to save value {}!", localValue.getOwner().getName());
         }
      }
   }
}
