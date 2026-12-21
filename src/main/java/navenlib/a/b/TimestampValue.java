package navenlib.a.b;

import java.time.Instant;

public interface TimestampValue extends ExtensionValue {
   long getEpochSecond();

   int getNano();

   long toEpochMilli();

   Instant toInstant();
}


