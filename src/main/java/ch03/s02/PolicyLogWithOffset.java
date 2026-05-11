package ch03.s02;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class PolicyLogWithOffset {
  private final Path logFile = Paths.get("policy.log");
  private final Map<String, Long> index = new HashMap<>(); // key -> byte offset
  private RandomAccessFile raf;

  public PolicyLogWithOffset() throws IOException {
    raf = new RandomAccessFile(logFile.toFile(), "rw");
  }

  // why we store offset BEFORE writing
  public void append(String policyId, String json) throws IOException {
    long offset = raf.length(); // current end of file
    raf.seek(offset);
    String record = policyId + "|" + json + "\n";
    raf.writeBytes(record);
    index.put(policyId, offset); // update in-memory card catalog
  }

  // rebuild only offsets, not values
  public void recover() throws IOException {
    index.clear();
    raf.seek(0);
    long pos = 0;
    String line;
    while ((line = raf.readLine()) != null) {
      String[] parts = line.split("\\|", 2);
      if (parts.length == 2) {
        index.put(parts[0], pos); // last offset wins
      }
      pos = raf.getFilePointer(); // start of next line
    }
  }

  public String get(String policyId) throws IOException {
    Long offset = index.get(policyId);
    if (offset == null)
      return null;
    raf.seek(offset);
    String line = raf.readLine();
    return line.split("\\|", 2)[1];
  }
}