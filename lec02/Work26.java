public class Work26 {

  public static void main(String[] args) {

    // Scannerクラスのインスタンスを作成
    // 引数で標準入力System.inを指定する
    java.util.Scanner scanner = new java.util.Scanner(System.in);

    System.out.println("中間試験と期末試験の点数をそれぞれ入力してください。");

    // 入力された内容をインスタンスから取得し、変数に代入(next()を使ってください)
    int score1 = Integer.parseInt(scanner.next());
    int score2 = Integer.parseInt(scanner.next());

    if ((score1 >= 60) && (score2 >= 60)) {
      System.out.println("合格");
    } else if ((score1 + score2) >= 130) {
      System.out.println("合格");
    } else if (((score1 + score2) >= 130) && (score1 >= 90) || (score2 >= 90)) {
      System.out.println("合格");
    } else {
      System.out.println("不合格");
    }

    // Scannerクラスのインスタンスをクローズ
    scanner.close();

  }

}
