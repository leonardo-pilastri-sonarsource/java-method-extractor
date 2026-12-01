package samples;

/**
 * Autoscan check (JDK 25 with --release 17), driven by java:S2201 (ignored return value of a String method).
 * S2201 only fires when the called method resolves against the JDK API in use.
 *
 * Kept outside src/main on purpose: the Java 21 call below does not compile with --release 17.
 */
public class ApiLevelSample {

  public static void main(String[] args) {
    // String.strip() exists since Java 11: resolves at API level 17 -> S2201 MUST be reported.
    "abc".strip();

    // String.indexOf(int, int, int) was added in Java 21: only resolves if the API level is > 17.
    // Reported => analysis is NOT using the Java 17 API. Not reported => Java 17 API is applied.
    "abc".indexOf('a', 0, 2);
  }
}
