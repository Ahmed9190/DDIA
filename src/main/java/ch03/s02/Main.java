package ch03.s02;
public class Main {
  public static void main(String[] args) throws Exception {
    PolicyLogWithOffset log = new PolicyLogWithOffset();
    log.recover();
  }
}
