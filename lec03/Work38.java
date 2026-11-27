public class Work38 {
  public static void main(String[] args) {
    // Scannerクラスのインスタンスを作成
    // 引数で標準入力System.inを指定する
    java.util.Scanner scanner = new java.util.Scanner(System.in);

    int a, m;

    m = 999;
    for (int i = 0; i < 4; i++) {
      System.out.println("整数の値を入力してください");
      a = scanner.nextInt();
      if (a < m) {
        m = a;
      }
    }

    System.out.println("4つの整数で最小は" + m);

    // Scannerクラスのインスタンスをクローズ
    scanner.close();
  }
}
