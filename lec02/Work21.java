public class Work21 {
  public static void main(String[] args) {
    // ここに変数の宣言と初期化をするコードを書いてください。

    boolean student = true;
    int age = 24;
    String msg = "大阪工業大学";
    double pai = 3;

    // 出力
    System.out.println("msg=" + msg);
    System.out.println("student=" + student);
    System.out.println("私の年齢は=" + age);
    // ここにageを再代入するコードを書いてください。
    age = 30;

    System.out.println("---いや本当の年齢は" + age);
    System.out.println("π=" + pai);
    // ここにpaiを再代入するコードを書いてください。
    pai = 3.14;

    System.out.println("---より正確には" + pai);
  }
}
