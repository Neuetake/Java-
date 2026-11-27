import java.util.ArrayList;
import java.util.Scanner;

public class WorkB5 {
  public static void main(String[] args) {
    // Scannerクラスのインスタンスを作成
    // 引数で標準入力System.inを指定する
    Scanner sc = new Scanner(System.in);

    // ArrayListのインスタンスを作成
    ArrayList<Integer> position = new ArrayList<Integer>();

    // 入力を促すメッセージ
    System.out.println("文字列を入力してください");
    String inputString = sc.nextLine();
    System.out.println("検索する文字を入力してください");
    String searchChar = sc.next();
    System.out.println("置換後の文字を入力してください");
    String replaceChar = sc.next();

    int index = inputString.indexOf(searchChar);
    while (index != -1) {
      position.add(index);
      index = inputString.indexOf(searchChar, index + 1);
    }

    String replacedString = inputString;

    if (!(position.isEmpty())) {
      System.out.print("文字「" + searchChar + "」は位置");
      for (int i = 0; i < position.size(); i++) {
        if (i > 0) {
          System.out.print("と");
        }
        System.out.print(position.get(i));
      }
      System.out.print("に存在します\n");

      replacedString = inputString.replace(searchChar, replaceChar);

    } else {
      System.out.println("文字「" + searchChar + "」は文字列に存在しません");
    }

    System.out.println("置換後の文字列「" + replacedString + "」");

    // Scannerクラスのインスタンスをクローズ
    sc.close();
  }
}
