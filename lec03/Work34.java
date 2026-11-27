
public class Work34 {

  public static void main(String[] args) {

    // Scannerクラスのインスタンスを作成
    // 引数で標準入力System.inを指定する
    java.util.Scanner scanner = new java.util.Scanner(System.in);

    System.out.println("あなたの名前を入力してください");

    String name = scanner.nextLine();

    System.out.println("あなたの年齢を入力してください");
    int age = scanner.nextInt();

    if (age >= 18) {
      System.out.println(name + "さんは選挙権がありますね");

    } else {
      System.out.println(name + "さんは選挙権がありません");

    }

    // Scannerクラスのインスタンスをクローズ
    scanner.close();

  }

}
