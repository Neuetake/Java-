public class Work28 {

  public static void main(String[] args) {

    // Scannerクラスのインスタンスを作成
    // 引数で標準入力System.inを指定する
    java.util.Scanner scanner = new java.util.Scanner(System.in);
    char rank;

    System.out.println("点数を入力してください。");

    // 入力された内容をインスタンスから取得し、変数に代入(nextLine()を使ってください)
    int score = Integer.parseInt(scanner.nextLine());

    switch (score / 10) {
      case 10:
        rank = 'S';
        break;

      case 9:
        rank = 'A';
        break;

      case 8:
        rank = 'B';
        break;

      case 7:
        rank = 'C';
        break;

      case 6:
        rank = 'D';
        break;

      default:
        rank = 'F';
        break;
    }
    System.out.println(score + "点は" + rank + "です。");

    // Scannerクラスのインスタンスをクローズ
    scanner.close();

  }

}
