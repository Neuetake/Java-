public class Work27 {

  public static void main(String[] args) {

    // Scannerクラスのインスタンスを作成
    // 引数で標準入力System.inを指定する
    java.util.Scanner scanner = new java.util.Scanner(System.in);

    System.out.println("西暦を入力してください。");

    // 入力された内容をインスタンスから取得し、変数に代入(nextLine()を使ってください)
    int year = Integer.parseInt(scanner.nextLine());

    if (year < 0) {
      System.out.println("正の値を入力してください。");

    } else if (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)) {
      System.out.println(year + "年はうるう年です。");
    } else {
      System.out.println(year + "年はうるう年ではありません。");
    }

    // Scannerクラスのインスタンスをクローズ
    scanner.close();

  }

}
