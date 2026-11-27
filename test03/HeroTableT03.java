import java.util.List;

public class HeroTableT03 extends BaseTableT03<HeroT03> {
  public HeroTableT03(String fileName) {
    super(fileName);
  }

  // オーバーライド
  protected void loadData(String fileName) {
    List<String> lines = readFile(fileName);
    for (String line : lines) {
      String[] parts = line.split(",");

      HeroT03 hero = new HeroT03(parts[0], Integer.parseInt(parts[1]), Integer.parseInt(parts[2]),
          Integer.parseInt(parts[3]));
      dataList.add(hero);
    }
  }

  public int getHeroCount() {
    return dataList.size();
  }

  public HeroT03 findHeroByName(String name) throws HeroNotFoundExceptionT03 {
    for (HeroT03 hero : dataList) {
      if (hero.getName().equals(name)) {
        return hero;
      }
    }
    throw new HeroNotFoundExceptionT03(name);
  }

}
