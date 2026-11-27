import java.util.ArrayList;

public class PlayerBa {
  private ArrayList<CardBa> cards = new ArrayList<>();
  // 各Playerに配られるカードのリスト

  /* cardsにCardBaオブジェクトを追加するメソッド */
  public void addCard(CardBa card) {
    cards.add(card);
  }

  // 手札の合計を計算するメソッド
  public int calculateTotal() {
    int total = 0;
    int aces = 0;

    for (CardBa card : cards) {
      String number = card.getNumber();
      switch (number) {
        case "A":
          aces++;
          total += 11;
          break;
        case "K":
        case "Q":
        case "J":
        case "10":
          total += 10;
          break;
        default:
          total += Integer.parseInt(number);
      }
    }
    // Aを1と11としてカウントするロジック
    while (total > 21 && aces > 0) {
      total -= 10;
      aces--;
    }
    return total;
  }

  // 手札を表示するためのtoStringメソッド @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    for (CardBa card : cards) {
      sb.append(card.toString()).append(" ");
    }
    return sb.toString().trim();
  }

}
