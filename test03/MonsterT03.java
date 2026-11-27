public class MonsterT03 {
  private String name;
  private int hp;
  private int power;

  public MonsterT03(String name, int hp, int power) {
    this.name = name;
    this.hp = hp;
    this.power = power;
  }

  public String toString() {
    return String.format("「モンスター」%-10s「HP」%5d「攻撃力」%5d", this.name, this.hp, this.power);
  }

  public String getName() {
    return name;
  }

  public int getHp() {
    return hp;
  }

  public int getPower() {
    return power;
  }
  // ok

}
