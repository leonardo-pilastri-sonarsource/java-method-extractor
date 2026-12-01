package org.sonarsource.java;

import java.net.URL;
import java.util.Locale;

/**
 * Sample used to check that autoscan analysis (JDK 25, --release 17) only reports
 * APIs deprecated as of Java 17.
 */
public class DeprecationSample {

  public static void main(String[] args) throws Exception {
    // Deprecated (for removal) in Java 17: must be reported.
    SecurityManager sm = System.getSecurityManager();

    // Deprecated after 17 (Java 19): not deprecated under --release 17, must NOT be reported.
    Locale locale = new Locale("en");

    // Deprecated after 17 (Java 20): not deprecated under --release 17, must NOT be reported.
    URL url = new URL("https://example.org");

    System.out.println(sm + " " + locale + " " + url);
  }
}
