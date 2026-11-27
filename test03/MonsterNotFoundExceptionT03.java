public class MonsterNotFoundExceptionT03 extends Exception {
  public MonsterNotFoundExceptionT03(String name) {
    super("「モンスターが見つかりません」" + name);
  }
}
