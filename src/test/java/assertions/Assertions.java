package assertions;

import java.util.Objects;
import java.util.function.Supplier;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Assertions {
    public static <T> void assertEqualsValue
            (T expected, T actual, Supplier<String> errorMessage) {
        assertEquals(Objects.requireNonNull(expected), actual, errorMessage);
    }

    public static void assertMatchesRegex(String regex, String actual, Supplier<String> message) {
        assertTrue(actual != null && Pattern.matches(regex, actual), message);
    }
}
