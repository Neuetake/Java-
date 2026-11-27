
public class Work37 {
  public static void main(String[] args) {
    // Scannerクラスのインスタンスを作成
    // 引数で標準入力System.inを指定する
    java.util.Scanner scanner = new java.util.Scanner(System.in);

    int a, b, m;
    System.out.println("整数の値を入力してください");
    a = scanner.nextInt();
    System.out.println("整数の値を入力してください");
    b = scanner.nextInt();
    m = Math.min(a, b);

    System.out.println(a + "と" + b + "と比較して小さい方は" + m);

    // Scannerクラスのインスタンスをクローズ
    scanner.close();
  }
}
