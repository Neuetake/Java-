import java.util.ArrayList;
import java.util.Scanner;

public class WorkB4 {
  public static void main(String[] args) {
    // Scannerクラスのインスタンスを作成
    // 引数で標準入力System.inを指定する
    Scanner sc = new Scanner(System.in);

    // ArrayListのインスタンスを作成
    ArrayList<String> name = new ArrayList<String>();

    // 入力を促すメッセージ
    System.out.println("学生名を入力してください");
    System.out.println("endと入力すると終了します");

    // 入力された学生名をArrayListに追加（endが入力されるまで）
    while (!(name.contains("end"))) {
      String n = sc.next();
      name.add(n);

    }
    name.remove("end");
    // ArrayListの要素の調査
    System.out.println("学生名一覧");
    for (String N : name) {
      System.out.println(N);
    }

    // 入力を促すメッセージ
    System.out.println("削除する学生名を入力してください");

    // 入力された学生名（文字列）を取得
    String removeName = sc.next();

    // ArrayListから指定された学生名を削除
    if (!(name.contains(removeName))) {
      System.out.println("指定された学生名はArrayListに存在しません");

    } else {
      name.remove(removeName);
      System.out.println(removeName + "を削除しました");
    }

    // ArrayListの要素の調査
    System.out.println("学生名一覧「削除後」");
    for (String n : name) {
      System.out.println(n);
    }

    // Scannerクラスのインスタンスをクローズ
    sc.close();
  }
}
