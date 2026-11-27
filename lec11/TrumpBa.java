import java.util.ArrayList;

public class TrumpBa {
  private ArrayList<CardBa> deck = new ArrayList<>();

  /* トランプのカードの作成・登録 */
  public TrumpBa(String[] args) {
    for (String cards : args) {
      CardBa card = new CardBa(cards);
      deck.add(card);
    }
  }

  /* カードの引き渡し */
  public CardBa drawCard() {
    if (!deck.isEmpty()) {
      return deck.remove(0);

    }
    return null;
  }

  public void showAllCards() {
    for (CardBa card : deck) {
      System.out.print(card + " ");
    }
    System.out.println();

  }

}
