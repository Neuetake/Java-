public class Work25 {

  public static void main(String[] args) {

    // Scannerクラスのインスタンスを作成
    // 引数で標準入力System.inを指定する
    java.util.Scanner scanner = new java.util.Scanner(System.in);

    // 入力された内容をインスタンスから取得し、変数に代入(next()を使ってください)
    String str1 = scanner.next();
    String str2 = scanner.next();

    if (str1.equals(str2)) {
      System.out.println("1番目と2番目の文字列は等しいです。");
    } else {
      System.out.println("1番目と2番目の文字列は違います。");
    }

    // Scannerクラスのインスタンスをクローズ
    scanner.close();

  }

}
