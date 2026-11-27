public class Work29 {

  public static void main(String[] args) {

    // Scannerクラスのインスタンスを作成
    // 引数で標準入力System.inを指定する
    java.util.Scanner scanner = new java.util.Scanner(System.in);
    double ave = 0;

    System.out.println("数字の個数を入力してください。");

    // 入力された内容をインスタンスから取得し、変数に代入(nextLine()を使ってください)
    int num = Integer.parseInt(scanner.nextLine());

    System.out.println(num + "個の数字を入力してください。");

    for (int i = 0; i < num; i++) {
      int numi = Integer.parseInt(scanner.next());
      ave += (double) numi;
    }
    System.out.println("平均は" + (double) (ave / num) + "です。");

    // Scannerクラスのインスタンスをクローズ
    scanner.close();

  }

}
