package utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;

public final class JsonDataReader {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private static InputStream openResource(String resourcePath) {
        InputStream is = JsonDataReader.class.getClassLoader().getResourceAsStream(resourcePath);
        if (is == null) {
            throw new IllegalArgumentException("Test resource not found: " + resourcePath);
        }
        return is;
    }

    //Deserialize into a class POJO, directly
    public static <T> T readAndMapToClass(String resourcePath, Class<T> targetType) {
        try (InputStream is = openResource(resourcePath)) {
            return MAPPER.readValue(is, targetType);
        } catch (IOException e) {
            throw new RuntimeException("Failed to deserialize JSON resource: " + resourcePath, e);
        }
    }

    // Read the raw JSON file as a String
    public static String readAsString(String resourcePath) {
        try (InputStream is = openResource(resourcePath)) {
            return new String(is.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to read JSON resource: " + resourcePath, e);
        }
    }
}