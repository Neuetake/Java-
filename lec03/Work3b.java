
public class Work3b {
  public static void main(String[] args) {
    // Scannerクラスのインスタンスを作成
    // 引数で標準入力System.inを指定する
    java.util.Scanner scanner = new java.util.Scanner(System.in);

    System.out.println("二等辺三角形の段数を入力してください");
    int dan = scanner.nextInt();

    for (int i = 0; i < dan; i++) {
      for (int k = 0; k < i; k++) {
        System.out.print("-");
      }

      for (int l = (2 * dan - 1); l > (2 * i - 1) + 1; l--) {
        System.out.print("*");

      }

      for (int j = 0; j < i; j++) {
        System.out.print("-");
      }

      System.out.println("");
    }

    // Scannerクラスのインスタンスをクローズ
    scanner.close();
  }
}
