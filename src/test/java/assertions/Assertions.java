package assertions;

import java.util.Objects;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Assertions {
    public static <T> void assertEqualsValue(T expected, T actual, Supplier<String> errorMessage) {
        assertEquals(Objects.requireNonNull(expected), actual, errorMessage);
    }
}
