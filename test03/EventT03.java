import java.util.ArrayList;
import java.util.List;

public class EventT03 {
  private String event;
  private String monsterName;
  private List<String> heroName;
  private String result;

  public EventT03(String event, String monsterName, String heroName, String result) {
    this.event = event;
    this.monsterName = monsterName;
    this.heroName = new ArrayList<>();
    this.heroName.add(heroName);
    this.result = result;
  }

  public String toString() {
    String displayResult = "失敗"; // デフォルトを失敗とする
    if (this.result.equals("success")) {
      displayResult = "成功";
    }
    return String.format(
        "「イベント」%-15s「モンスター」%-10s「勇者」%s「結果」%s", this.event, this.monsterName, String.join("/", heroName), displayResult);
  }

  public String getEvent() {
    return event;
  }

  public String getMonsterName() {
    return monsterName;
  }

  public List<String> getHeroName() {
    return heroName;
  }

  public String getResult() {
    return result;
  }

  public void addHero(String heroName) {
    this.heroName.add(heroName);
  }

  // ok
}
