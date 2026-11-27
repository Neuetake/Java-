public class CommandHandlerT03 {
  // フィールド
  private HeroTableT03 heroTable;
  private MonsterTableT03 monsterTable;
  private EventTableT03 eventTable;

  // コンストラクタ
  public CommandHandlerT03(HeroTableT03 heroTable, MonsterTableT03 monsterTable, EventTableT03 eventTable) {
    this.heroTable = heroTable;
    this.monsterTable = monsterTable;
    this.eventTable = eventTable;
  }

  // コマンド処理
  public boolean handleCommand(String command)
      throws InvalidCommandExceptionT03, HeroNotFoundExceptionT03, MonsterNotFoundExceptionT03 {
    String[] parts = command.split(" ");
    if (parts.length == 0) {
      throw new InvalidCommandExceptionT03();
    }

    switch (parts[0]) {
      case "h":
        handleHeroCommand(parts);
        break;
      case "m":
        handleMonsterCommand(parts);
        break;
      case "e":
        handleEventCommand(parts);
        break;
      case "c":
        handleCreateEventCommand(parts);
        break;
      case "q":
        System.out.println("「プログラムを終了します」");
        return true;
      default:
        throw new InvalidCommandExceptionT03();
    }
    return false;
  }

  private void handleHeroCommand(String[] parts) throws MonsterNotFoundExceptionT03,
      HeroNotFoundExceptionT03, InvalidCommandExceptionT03 {
    if (parts.length < 2) {
      throw new InvalidCommandExceptionT03();
    }

    switch (parts[1]) {
      case "heroes":
        // 全勇者のデータを表示
        for (HeroT03 hero : heroTable.getDataList()) {
          System.out.println(hero);
        }
        break;
      case "find":
        // 指定された勇者のデータを表示
        if (parts.length < 3) {
          throw new InvalidCommandExceptionT03();
        }
        HeroT03 hero = heroTable.findHeroByName(parts[2]);
        System.out.println(hero);
        break;
      default:
        throw new InvalidCommandExceptionT03();
    }
  }

  private void handleMonsterCommand(String[] parts) throws MonsterNotFoundExceptionT03, InvalidCommandExceptionT03 {
    if (parts.length < 2) {
      throw new InvalidCommandExceptionT03();
    }

    switch (parts[1]) {
      case "monsters":
        // 全モンスターのデータを表示
        for (MonsterT03 monster : monsterTable.getDataList()) {
          System.out.println(monster);
        }
        break;
      case "find":
        // 指定されたモンスターのデータを表示
        if (parts.length < 3) {

          throw new InvalidCommandExceptionT03();
        }
        MonsterT03 monster = monsterTable.findMonsterByName(parts[2]);
        System.out.println(monster);
        break;
      default:
        throw new InvalidCommandExceptionT03();
    }

  }

  private void handleEventCommand(String[] parts) throws MonsterNotFoundExceptionT03, InvalidCommandExceptionT03 {
    if (parts.length < 2) {
      throw new InvalidCommandExceptionT03();
    }

    switch (parts[1]) {
      case "events":
        // 全イベントのデータを表示
        for (EventT03 event : eventTable.getDataList()) {
          System.out.println(event);
        }
        break;
      case "find":
        // 指定された勇者が参加したイベントを表示
        if (parts.length < 3) {
          throw new InvalidCommandExceptionT03();
        }
        // 入力された勇者名を保持
        try {
          eventTable.listEventsByHero(parts[2]);
        } catch (Exception e) {
          // コマンドに含まれる引数をエラーメッセージに追加
          System.out.println("「勇者が見つかりません」" + e.getMessage());
        }
        break;
      default:
        throw new InvalidCommandExceptionT03();
    }
  }

  // 新しいイベントの作成
  private void handleCreateEventCommand(String[] parts) throws HeroNotFoundExceptionT03, MonsterNotFoundExceptionT03,
      InvalidCommandExceptionT03 {
    if (parts.length < 4) {
      throw new InvalidCommandExceptionT03();
    }

    String eventName = parts[1];
    String monsterName = parts[2];
    MonsterT03 monster = monsterTable.findMonsterByName(monsterName);
    StringBuilder heroNames = new StringBuilder();
    int totalpower = 0;

    for (int i = 3; i < parts.length; i++) {
      HeroT03 hero = heroTable.findHeroByName(parts[i]);
      heroNames.append(hero.getName()).append("/");
      totalpower += hero.getPower();
    }

    String result = totalpower >= monster.getHp() ? "成功" : "失敗";
    EventT03 event = new EventT03(eventName, monsterName, heroNames.toString(), result);
    eventTable.addEvent(event);
    System.out.println("「" + monsterName + "との戦いに" + (result.equals("成功") ? "勝利" : "敗北") + "しました」");
  }
}
(result.equals("sucsses")?yes:no)
