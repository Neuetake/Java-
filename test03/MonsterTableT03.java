import java.util.List;

public class MonsterTableT03 extends BaseTableT03<MonsterT03> {
  public MonsterTableT03(String fileName) {
    super(fileName);
  }

  // オーバーライド
  protected void loadData(String fileName) {
    List<String> lines = readFile(fileName);
    for (String line : lines) {
      String[] parts = line.split(",");
      MonsterT03 monster = new MonsterT03(parts[0], Integer.parseInt(parts[1]), Integer.parseInt(parts[2]));
      dataList.add(monster);
    }
  }

  public int getMonsterCount() {
    return dataList.size();
  }

  public MonsterT03 findMonsterByName(String name) throws MonsterNotFoundExceptionT03 {
    for (MonsterT03 monster : dataList) {
      if (monster.getName().equals(name)) {
        return monster;
      }
    }
    throw new MonsterNotFoundExceptionT03(name);
  }
}
