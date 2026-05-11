package ch03.s01;
public class Main {
  public static void main(String[] args) throws Exception {
    PolicyLog log = new PolicyLog();
    // log.append("HDI-DE-2026-001", "{\"limit\":1000000}");
    // log.append("HDI-DE-2026-002", "{\"limit\":500000}");
    // log.append("HDI-DE-2026-001", "{\"limit\":2000000}");
    log.recover();
    System.out.println(log.get("HDI-DE-2026-001"));
  }
}
