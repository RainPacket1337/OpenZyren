package a;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import org.apache.commons.io.FileUtils;

public class HttpUtils {
   public static final String a = "Mozilla/5.0 (Windows NT 6.1; WOW64; rv:25.0) Gecko/20100101 Firefox/25.0";

   public HttpUtils() {
      HttpURLConnection.setFollowRedirects(true);
   }

   public static HttpURLConnection a(String paramString, String paramString2, String paramString3) throws IOException {
      HttpURLConnection localHttpURLConnection = (HttpURLConnection)new URL(paramString).openConnection();
      localHttpURLConnection.setRequestMethod(paramString2);
      localHttpURLConnection.setConnectTimeout(5000);
      localHttpURLConnection.setReadTimeout(10000);
      localHttpURLConnection.setRequestProperty("User-Agent", paramString3);
      localHttpURLConnection.setInstanceFollowRedirects(true);
      localHttpURLConnection.setDoOutput(true);
      return localHttpURLConnection;
   }

   public static String b(String paramString, String paramString2, String paramString3) {
      try {
         HttpURLConnection localHttpURLConnection = a(paramString, paramString2, paramString3);
         BufferedReader localBufferedReader = new BufferedReader(new InputStreamReader(localHttpURLConnection.getInputStream()));
         StringBuilder localStringBuilder = new StringBuilder();

         String localString;
         while ((localString = localBufferedReader.readLine()) != null) {
            localStringBuilder.append(localString).append("\n");
         }

         localBufferedReader.close();
         return localStringBuilder.toString();
      } catch (SocketTimeoutException caughtSocketTimeoutException) {
         System.err.println("Read timed out");
         return null;
      } catch (IOException caughtIOException) {
         System.err.println("Error while making request");
         return null;
      }
   }

   public static String c(String paramString, String paramString2, String paramString3) {
      try {
         HttpURLConnection localHttpURLConnection = a(paramString, paramString2, paramString3);
         BufferedReader localBufferedReader = new BufferedReader(new InputStreamReader(localHttpURLConnection.getInputStream()));
         StringBuilder localStringBuilder = new StringBuilder();

         String localString;
         while ((localString = localBufferedReader.readLine()) != null) {
            localStringBuilder.append(localString);
         }

         localBufferedReader.close();
         return localStringBuilder.toString();
      } catch (SocketTimeoutException caughtSocketTimeoutException) {
         System.err.println("Read timed out");
         return null;
      } catch (IOException caughtIOException) {
         System.err.println("Error while making request");
         return null;
      }
   }

   public static String a(String paramString) throws IOException {
      return b(paramString, "GET", "Mozilla/5.0 (Windows NT 6.1; WOW64; rv:25.0) Gecko/20100101 Firefox/25.0");
   }

   public static String b(String paramString) throws IOException {
      return c(paramString, "GET", "Mozilla/5.0 (Windows NT 6.1; WOW64; rv:25.0) Gecko/20100101 Firefox/25.0");
   }

   public static void a(String paramString, File paramFile) throws IOException {
      FileUtils.copyInputStreamToFile(a(paramString, "GET", "Mozilla/5.0 (Windows NT 6.1; WOW64; rv:25.0) Gecko/20100101 Firefox/25.0").getInputStream(), paramFile);
   }

   public static String a(InputStream paramInputStream) throws IOException {
      BufferedReader localBufferedReader = new BufferedReader(new InputStreamReader(paramInputStream));
      StringBuilder localStringBuilder = new StringBuilder();

      String localString;
      while ((localString = localBufferedReader.readLine()) != null) {
         localStringBuilder.append(localString);
      }

      return localStringBuilder.toString();
   }
}
