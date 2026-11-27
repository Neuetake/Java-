import java.util.Scanner;

public class GameBa {
  private TrumpBa trump;
  private PlayerBa player;
  private PlayerBa dealer;
  private Scanner sc;

  /* playerとdealerの初期化 */
  public GameBa(TrumpBa trump) {
    this.trump = trump;
    this.player = new PlayerBa();
    this.dealer = new PlayerBa();
    this.sc = new Scanner(System.in);
    dealInitialCards();

  }

  /* 初期カードを配るメソッド */ private void dealInitialCards() {
    player.addCard(trump.drawCard());
    player.addCard(trump.drawCard());
    dealer.addCard(trump.drawCard());
    dealer.addCard(trump.drawCard());
  }

  public void play() {
    System.out.println("ゲームを開始します");

    /* playerのターン */
    System.out.println("Playerのターンです");
    while (true) {
      System.out.println("現在の手札/" + player);
      System.out.println("HitまたはStandを入力してください");
      String action = sc.nextLine();
      if (action.equalsIgnoreCase("Hit")) {
        player.addCard(trump.drawCard());
        if (player.calculateTotal() > 21) {
          System.out.println("Playerのターンが終了しました");
          showFinalResult();
          System.out.println("Playerがバーストしました。Dealerの勝ちです");
          return;
        }

      } else if (action.equalsIgnoreCase("Stand")) {
        break;

      }

    }
    System.out.println("Playerのターンが終了しました");

    /* Dealerのターン */
    System.out.println("Dealerのターンです");
    while (dealer.calculateTotal() < 17) {
      dealer.addCard(trump.drawCard());

    }
    System.out.println("現在の手札/" + dealer);

    showFinalResult();

  }

  /* 最終結果を表示する */
  public void showFinalResult() {
    int playerScore = player.calculateTotal();
    int dealerScore = dealer.calculateTotal();
    System.out.println("Playerのスコア「" + playerScore + "」");
    System.out.println("Dealerのスコア「" + dealerScore + "」");
    if (dealerScore > 21 || playerScore > dealerScore) {
      System.out.println("Playerの勝ちです");
    } else if (playerScore < dealerScore) {
      System.out.println("Dealerの勝ちです");
    } else {
      System.out.println("引き分けです");
    }

  }

}
