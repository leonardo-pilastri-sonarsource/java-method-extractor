package samples;

import java.time.Duration;
import java.util.Optional;

/**
 * Autoscan check (JDK 25 + java.version), driven by java:S2201 (ignored return value).
 * S2201 only fires when the called method resolves against the API level in use.
 * Kept outside src/main on purpose: it does not compile with --release 17.
 */
public class ApiLevelSample {

  public static void main(String[] args) {
    "abc".trim();                              // API 8
    Optional.of("a").stream();                 // API 9
    "abc".strip();                             // API 11
    "abc".indent(2);                           // API 12
    "abc".stripIndent();                       // API 15
    "abc".indexOf('a', 0, 2);                  // API 21
    "abc".splitWithDelimiters("b", 0);         // API 21
  }
}
