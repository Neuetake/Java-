import java.lang.String;

public class Work36 {
  public static void main(String[] args) {
    // Scannerクラスのインスタンスを作成
    // 引数で標準入力System.inを指定する
    java.util.Scanner scanner = new java.util.Scanner(System.in);

    String str;
    System.out.println("文字を入力してください");
    str = scanner.nextLine();
    System.out.println("入力された文字列は" + str + "です");

    System.out.println(str.length() + "文字入力されました");

    // Scannerクラスのインスタンスをクローズ
    scanner.close();
  }
}
