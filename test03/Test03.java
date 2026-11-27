import java.util.Scanner;

public class Test03 {
  public static void main(String[] args) {
    // コマンドライン引数のチェック
    if (args.length < 3) {
      System.out.println("「使い方」 java Test03 <heroes.csv> <monsters.csv> <events.csv>");
      return;
    }

    Scanner scanner = null;
    try {
      // CSVファイルの読み込み
      HeroTableT03 heroTable = new HeroTableT03(args[0]);
      MonsterTableT03 monsterTable = new MonsterTableT03(args[1]);
      EventTableT03 eventTable = new EventTableT03(args[2]);

      System.out.println("「" + heroTable.getHeroCount() + "人の勇者データを読み込みました」");
      System.out.println("「" + monsterTable.getMonsterCount() + "匹のモンスターデータを読み込みました」");
      System.out.println("「" + eventTable.getEventCount() + "個のイベントデータを読み込みました」");

      // CommandHandlerの各テーブルを渡す
      CommandHandlerT03 commandHandler = new CommandHandlerT03(heroTable, monsterTable, eventTable);

      // ユーザー入力
      scanner = new Scanner(System.in);
      while (true) {
        System.out.println("「コマンドを入力してください」");
        String command = scanner.nextLine();
        try {
          // trueが返された場合ループを抜ける
          if (commandHandler.handleCommand(command)) {
            break;
          }

        } catch (InvalidCommandExceptionT03 e) {
          System.out.println("「コマンドに指定された引数が正しくありません」");
        } catch (HeroNotFoundExceptionT03 e) {
          System.out.println(e.getMessage());
        } catch (MonsterNotFoundExceptionT03 e) {
          System.out.println(e.getMessage());
        } catch (Exception e) {
          System.out.println("「不明なコマンドです」");
        }
      }
    } finally {
      if (scanner != null) {
        scanner.close();
      }
    }
  }
}
