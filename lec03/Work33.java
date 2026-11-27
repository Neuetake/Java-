
public class Work33 {

  public static void main(String[] args) {

    // Scannerクラスのインスタンスを作成
    // 引数で標準入力System.inを指定する
    java.util.Scanner scanner = new java.util.Scanner(System.in);

    String year = "2024";
    int y;
    y = Integer.parseInt(year);

    System.out.println("あなたの年齢を入力してください");

    int age = scanner.nextInt();

    System.out.println("今年誕生日が来ている場合は0をまだ来ていない場合は1を入力してください");
    int inp = scanner.nextInt();

    System.out.println("あなたは" + (y - age - inp) + "年生まれですね");

    // Scannerクラスのインスタンスをクローズ
    scanner.close();

  }

}
