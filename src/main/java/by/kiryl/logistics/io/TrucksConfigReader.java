package by.kiryl.logistics.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class TrucksConfigReader {
  public static List<Boolean> loadTruckFlags(String resourceName) throws IOException {
    List<Boolean> flags = new ArrayList<>();

    try (InputStream is =
        TrucksConfigReader.class.getClassLoader().getResourceAsStream(resourceName)) {
      if (is == null) {
        throw new IOException("Файл не найден в classpath: " + resourceName);
      }
      try (BufferedReader reader =
          new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
        String line;
        while ((line = reader.readLine()) != null) {
          String stripped = line.strip();
          if (!stripped.isEmpty()) {
            flags.add(Boolean.parseBoolean(stripped));
          }
        }
      }
    }

    return flags;
  }
}
