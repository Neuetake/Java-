import java.util.Scanner;

public class Work93 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    // キーボードから入力した値を変数に格納する
    int n1 = Integer.parseInt(sc.next());
    int n2 = Integer.parseInt(sc.next());
    int n3 = Integer.parseInt(sc.next());
    int n4 = Integer.parseInt(sc.next());

    // 全ての値が0より大きい場合に演算する、そうでない場合はエラーメッセージを出力する
    if (n1 > 0 && n2 > 0 && n3 > 0 && n4 > 0) {
      // Fraction93型のインスタンスf1、f2を生成する
      Fraction93 F1 = new Fraction93(n1, n2);
      Fraction93 F2 = new Fraction93(n3, n4);
      Fraction93 F3 = new Fraction93(n1, n2);
      Fraction93 F4 = new Fraction93(n3, n4);
      // 必要に応じて、他にインスタンスを生成しても良い

      // 生成したインスタンス、および各種メソッドを利用して演算し、実行例どおりに出力する

      Fraction93 resultsub = F1.calcSub(F2);

      // 小数を表示する際は、printfを利用して小数点以下4桁まで表示する
      System.out.printf(
          n1 + "/" + n2 + "と" + n3 + "/" + n4 + "の差は" + resultsub.num + "/" + resultsub.den + "または%.4f\n",
          (double) F1.num / F1.den);

      Fraction93 resultmulti = F3.calcMulti(F4);
      System.out.printf(
          n1 + "/" + n2 + "と" + n3 + "/" + n4 + "の積は" + resultmulti.num + "/" + resultmulti.den + "または%.4f\n",
          (double) F3.num / F3.den);

    } else {
      System.out.println("ERROR");

    }

    // Scannerクラスのインスタンスをクローズする
    sc.close();

  }
}
