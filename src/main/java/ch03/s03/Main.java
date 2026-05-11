package ch03.s03;

import java.nio.file.*;
import java.util.*;

public class Main {
  public static void main(String[] args) throws Exception {
    Map<String, String> memtable = new HashMap();
    memtable.put("HDI-CLM-2026-003", "{\"amount\":5000}");
    memtable.put("HDI-CLM-2026-001", "{\"amount\":12000}");
    memtable.put("HDI-CLM-2026-002", "{\"amount\":7500}");

    SimpleSSTable writer = new SimpleSSTable();
    Path file = writer.flush(memtable, 1);

    System.out.println("Wrote " + file);
    System.out.println("Contents:");
    Files.lines(file).forEach(System.out::println);
  }
}
