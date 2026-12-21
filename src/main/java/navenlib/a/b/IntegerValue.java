package navenlib.a.b;

import navenlib.a.a.MessageFormat;
import java.math.BigInteger;

public interface IntegerValue extends NumberValue {
   boolean isInByteRange();

   boolean isInShortRange();

   boolean isInIntRange();

   boolean isInLongRange();

   MessageFormat getMostSuccinctMessageFormat();

   byte asByte();

   short asShort();

   int asInt();

   long asLong();

   BigInteger asBigInteger();
}


