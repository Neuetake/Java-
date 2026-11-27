import java.util.ArrayList;
import java.util.Scanner;

public class WorkB7 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    // ユーザーにアイテム名と価格を入力させ、それをItemB6クラスのインスタンスに設定します。
    ArrayList<BookB7> Books = new ArrayList<>();

    // "end"と入力されるまで繰り返します。

    while (true) {
      System.out.println("本のタイトルを入力してください「何も入力せずに改行すると入力を終了します」");
      String bookTitle = sc.nextLine();
      if (bookTitle.equalsIgnoreCase("")) {
        break;
      }

      System.out.println("著者名を入力してください");
      String bookAuthor = sc.nextLine();

      System.out.println("金額を入力してください");
      int price = Integer.parseInt(sc.nextLine());

      BookB7 Book = new BookB7();
      Book.setAuthor(bookAuthor);
      Book.setPrice(price);
      Book.setTitle(bookTitle);

      Books.add(Book);
    }

    // ArrayListの要素数（入力されたアイテムの数）を表示します。
    System.out.println("検索したい文字列を入力してください");
    String searchIndex = sc.nextLine();

    // 入力されたアイテムを表示します。

    for (BookB7 b : Books) {
      System.out.println(b);
      /* BookB7クラスでprint関数を使用するとtoStiringメソッドが勝手に呼び出されている */
    }

    // 平均のpriceを計算して表示します。
    int count = 0;
    int total = 0;
    for (BookB7 B : Books) {
      if (B.getTitle().contains(searchIndex)) {
        count++;
        total += B.getPrice();
      }
    }

    System.out.println("タイトルに「" + searchIndex + "」を含む本の数は" + count + "冊で合計金額は" + total + "円です");

    // Scannerクラスのインスタンスをクローズします。
    sc.close();
  }
}
