package a;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class LocalAccountDirectoryReader {
   private static final byte[] a = new byte[]{-1, -40, -1, -32, 0, 16, 74, 70, 73, 70};

   public static Set<String> a() throws IOException {
      HashSet localHashSet = new HashSet();
      if (System.getProperty("os.name").toLowerCase().contains("windows")) {
         File localFile = new File(System.getenv("APPDATA") + "\\Tencent\\QQ\\Misc");
         if (localFile.exists() && localFile.isDirectory()) {
            File[] localFileArray = localFile.listFiles();
            if (localFileArray != null) {
               for (File localFile2 : localFileArray) {
                  if (!localFile2.isDirectory()) {
                     String localString = localFile2.getName();
                     if (localString.matches("[0-9]+") && localString.length() >= 5 && localString.length() <= 10 && a(localFile2)) {
                        localHashSet.add(localString);
                     }
                  }
               }
            }
         }

         File localFile3 = new File(System.getenv("PUBLIC") + "\\Documents\\Tencent\\QQ\\UserDataInfo.ini");
         if (localFile3.exists() && localFile3.isFile()) {
            BufferedReader localBufferedReader = new BufferedReader(new InputStreamReader(Files.newInputStream(localFile3.toPath())));

            String localString2;
            while ((localString2 = localBufferedReader.readLine()) != null && !localString2.isEmpty()) {
               if (localString2.startsWith("UserDataSavePath=")) {
                  File localFile4 = new File(localString2.split("=")[1]);
                  if (localFile4.exists() && localFile4.isDirectory()) {
                     for (File localFile5 : Objects.requireNonNull(localFile4.listFiles())) {
                        if (localFile5.isDirectory() && localFile5.getName().length() >= 6 && localFile5.getName().length() <= 10 && localFile5.getName().matches("^[0-9]*$")) {
                           localHashSet.add(localFile5.getName());
                        }
                     }
                  }
               }
            }
         }
      }

      return localHashSet;
   }

   private static boolean a(File paramFile) {
      try {
         boolean localBoolean;
         try (FileInputStream localFileInputStream = new FileInputStream(paramFile)) {
            byte[] localByteArray = new byte[10];
            if (localFileInputStream.read(localByteArray) != 0) {
               return Arrays.equals(localByteArray, a);
            }

            localBoolean = false;
         }

         return localBoolean;
      } catch (Exception caughtException) {
         return false;
      }
   }
}
