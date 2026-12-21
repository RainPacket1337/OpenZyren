package a;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import net.minecraft.client.multiplayer.prediction.PredictiveAction;
import tech.mixin.accessors.ClientLevelAccessor;

public class BlockPredictionUtils {
   private static final Minecraft client = Minecraft.getInstance();

   public static void a(PredictiveAction paramPredictiveAction) {
      if (client.getConnection() != null && client.level != null) {
         BlockStatePredictionHandler localBlockStatePredictionHandler = ((ClientLevelAccessor)client.level).getBlockStatePredictionHandler().startPredicting();

         try {
            int localInt = localBlockStatePredictionHandler.currentSequence();
            client.getConnection().send(paramPredictiveAction.predict(localInt));
         } catch (Throwable caughtThrowable) {
            if (localBlockStatePredictionHandler != null) {
               try {
                  localBlockStatePredictionHandler.close();
               } catch (Throwable caughtThrowable2) {
                  caughtThrowable.addSuppressed(caughtThrowable2);
               }
            }

            throw caughtThrowable;
         }

         if (localBlockStatePredictionHandler != null) {
            localBlockStatePredictionHandler.close();
         }
      }
   }
}
