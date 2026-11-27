
import java.util.List;

public class EventTableT03 extends BaseTableT03<EventT03> {
  public EventTableT03(String fileName) {
    super(fileName);
  }

  // オーバーライド
  protected void loadData(String fileName) {
    List<String> lines = readFile(fileName);

    for (String line : lines) {
      String[] parts = line.split(",");
      String eventName = parts[0];
      String monsterName = parts[1];
      String heroName = parts[2];
      String result = parts[3];

      EventT03 event = findEventByName(eventName);
      if (event == null) {
        event = new EventT03(eventName, monsterName, heroName, result);
        dataList.add(event);
      } else {
        event.addHero(heroName);
      }
    }
  }

  public int getEventCount() {
    return dataList.size();
  }

  public void addEvent(EventT03 event) {
    dataList.add(event);
  }

  public void listEventsByHero(String heroName) {
    for (EventT03 event : dataList) {
      if (event.getHeroName().contains(heroName)) {
        System.out.println(event);
      }
    }
  }

  private EventT03 findEventByName(String eventName) {
    for (EventT03 event : dataList) {
      if (event.getEvent().equals(eventName)) {
        return event;
      }
    }
    return null;
  }
}
