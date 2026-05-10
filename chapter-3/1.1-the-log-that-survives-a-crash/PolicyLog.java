import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class PolicyLog {
  private final Path logFile = Paths.get(System.getProperty("user.dir"), "chapter-3",
      "1.1-the-log-that-survives-a-crash", "policy.log");
  private final Map<String, String> index = new HashMap<>();

  public void append(String policyId, String json) throws IOException {
    String record = policyId + "|" + json + "\n";
    Files.writeString(logFile, record, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
  }

  public void recover() throws IOException {
    if (!Files.exists(logFile))
      return;

    List<String> lines = Files.readAllLines(logFile);
    for (String line : lines) {
      String[] parts = line.split("\\|", 2);
      if (parts.length == 2) {
        index.put(parts[0], parts[1]);
      }
    }
  }

  public String get(String policyId) {
    return index.get(policyId);
  }
}