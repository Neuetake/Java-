
public class Work39 {
  public static void main(String[] args) {
    // Scannerクラスのインスタンスを作成
    // 引数で標準入力System.inを指定する
    java.util.Scanner scanner = new java.util.Scanner(System.in);

    int len;
    String str;
    String overline;

    System.out.println("文字列を入力してください");
    str = scanner.nextLine();

    len = str.length();

    System.out.println("上線の文字を入力してください");
    overline = scanner.nextLine();

    for (int i = 0; i < len - 1; i++) {
      System.out.print(overline);

    }
    System.out.println(overline);
    System.out.println(str);

    // Scannerクラスのインスタンスをクローズ
    scanner.close();
  }
}
