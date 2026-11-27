
public class Work3a {
  public static void main(String[] args) {
    // Scannerクラスのインスタンスを作成
    // 引数で標準入力System.inを指定する
    java.util.Scanner scanner = new java.util.Scanner(System.in);

    int dan;

    System.out.println("直角三角形の段数を入力してください");
    dan = scanner.nextInt();

    for (int i = 0; i < dan; i++) {

      for (int j = 0; j <= i; j++) {
        System.out.print("*");
      }
      System.out.println("");
    }

    // Scannerクラスのインスタンスをクローズ
    scanner.close();
  }
}
