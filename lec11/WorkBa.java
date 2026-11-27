import java.util.ArrayList;

import java.util.Scanner;

public class WorkBa {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    if (args.length != 13) {
      System.out.println("エラー「13枚のカードを引数として指定してください」");
      String[] validCards = { "A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K" };
      ArrayList<String> inputCards = new ArrayList<>();
      ArrayList<String> missingCards = new ArrayList<>();

      for (String card : validCards) {
        missingCards.add(card);
      }
      for (String arg : args) {
        if (missingCards.contains(arg)) {
          inputCards.add(arg);
          missingCards.remove(arg);
        } else {
          System.out.println("無効なカード: " + arg);
          return;
        }
      }
      System.out.print("不足しているカード");
      for (String card : missingCards) {
        System.out.print("[" + card + "]");
      }
      System.out.println();
      return;
    }
    String[] validCards = { "A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K" };
    ArrayList<String> inputCards = new ArrayList<>();
    for (String arg : args) {
      boolean isValid = false;
      for (String card : validCards) {
        if (arg.equals(card)) {
          isValid = true;
          inputCards.add(arg);
          break;
        }
      }
      if (!isValid) {
        System.out.println("無効なカードが含まれています");
        return;
      }
    }
    TrumpBa deck = new TrumpBa(inputCards.toArray(new String[0]));
    GameBa game = new GameBa(deck);
    game.play();
  }

}
