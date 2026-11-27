public class Work22 {
  public static void main(String[] args) {

    // 以下の変数を作成してください
    String name = "すっきりわかるjava入門第4版";
    int bookPrice = 2600;
    int howMany = 20;
    double taxRate = 0.10;

    // xxxxを適切な変数名に変更してください
    System.out.println(name + "を" + howMany + "冊購入します。");
    // xxxxを適切な変数名に変更してください
    System.out.println("合計は" + (bookPrice * howMany) + "円です。");

    // 税込み価格を表示する計算式をxxxxに記述してください
    // ただし、小数点は表示しないものとします
    System.out.println("税込み価格は" + ((bookPrice * howMany) + (int) (bookPrice * howMany * taxRate)) + "円です。");
  }
}
