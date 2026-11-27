public class HeroNotFoundExceptionT03 extends Exception {
  public HeroNotFoundExceptionT03(String name) {
    super("「勇者が見つかりません」" + name);
  }
}
