package ch03.s01;
import java.util.HashMap;
import java.util.Map;

public class PolicyCache {
  private final Map<String, String> memory = new HashMap<>();

  public void update(String policyId, String json) {
    memory.put(policyId, json);
  }

  public String get(String policyId) {
    return memory.get(policyId);
  }
}