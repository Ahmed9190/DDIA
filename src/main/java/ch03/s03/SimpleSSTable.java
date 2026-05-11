package ch03.s03;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class SimpleSSTable {
  private final Path dir = Paths.get("sstable");

  public Path flush(Map<String, String> memtable, int id) throws IOException {
    Files.createDirectories(dir);
    Path set = dir.resolve(String.format("claims-%04d.sst", id));

    try (BufferedWriter w = Files.newBufferedWriter(set)) {
      new TreeMap<>(memtable).forEach((claimId, json) -> {
        try {
          w.write(claimId + "|" + json + "\n");
        } catch (IOException e) {
          throw new UncheckedIOException(e);
        }
      });
    }

    return set;
  }
}
