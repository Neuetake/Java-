import java.util.ArrayList;
import java.util.Scanner;

public class WorkB6 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    // ユーザーにアイテム名と価格を入力させ、それをItemB6クラスのインスタンスに設定します。
    ArrayList<ItemB6> items = new ArrayList<>();

    // "end"と入力されるまで繰り返します。

    while (true) {
      System.out.println("アイテム名を入力してください（「end」で終了）");
      String itemName = sc.nextLine();
      if (itemName.equalsIgnoreCase("end")) {
        break;
      }
      System.out.println("価格を入力してください");
      double price = Integer.parseInt(sc.nextLine());

      ItemB6 item = new ItemB6();
      item.setItemName(itemName);
      item.setPrice(price);

      items.add(item);
    }

    // ArrayListの要素数（入力されたアイテムの数）を表示します。
    System.out.println("入力されたアイテムの数" + items.size());

    // 入力されたアイテムを表示します。
    System.out.println("入力されたアイテム一覧");
    for (ItemB6 i : items) {
      System.out.println(i);
      /* toStiringメソッドが勝手に呼び出されている */
    }

    // 平均のpriceを計算して表示します。
    double total = 0;
    int count = 0;
    for (ItemB6 i : items) {
      total += i.getPrice();
      count++;
    }
    double ave = total / count;
    System.out.printf("平均価格「%.1f円」\n", ave);

    // Scannerクラスのインスタンスをクローズします。
    sc.close();
  }
}
