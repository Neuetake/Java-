public class HeroT03 {
  private String name;
  private int hp;
  private int power;
  private int defense;

  public HeroT03(String name, int hp, int power, int defense) {
    this.name = name;
    this.hp = hp;
    this.power = power;
    this.defense = defense;
  }

  public String toString() {
    return String.format("「勇者」%-10s「HP」%5d「攻撃力」%5d「防御力」%5d", this.name, this.hp, this.power, this.defense);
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

  public int getDefense() {
    return defense;
  }
  // ok
}
