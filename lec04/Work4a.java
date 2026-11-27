import java.util.Scanner;

public class Work4a {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    // 処理対象の配列
    int[] numbers = { 39, 8, 3, 30, 2, 22, 9 };

    for (int i = 0; i < numbers.length; i++) {
      System.out.print(numbers[i] + " ");
    }
    System.out.println();

    // 配列の右端から左端への入れ替え操作を(要素数-1)回繰り返します。
    for (int i = 0; i < numbers.length - 1; i++) {
      // 入れ替え操作：右から左方向へ順番に比較します。
      for (int j = numbers.length - 1; j > i; j--) {
        if (numbers[j] < numbers[j - 1]) {
          int temp = numbers[j];
          numbers[j] = numbers[j - 1];
          numbers[j - 1] = temp;

        }
      }
    }
    System.out.print(numbers[0]);
    for (int i = 1; i < numbers.length; i++) {
      System.out.print(" " + numbers[i]);

    }
    System.out.println();
    System.out.println("小さい順に並び替えた配列の要素番号0-6の中から2個の整数を入力してください");
    int a = sc.nextInt();
    int b = sc.nextInt();
    System.out
        .println("入力した2要素に対応する配列値の積は" + calcProduct(numbers, a, b) + "で商は" + (int) calcQuotient(numbers, a, b) + "です");
    sc.close();
  }

  public static int calcProduct(int[] numbers, int a, int b) {
    int cp;

    cp = numbers[a] * numbers[b];

    return cp;
  }

  public static double calcQuotient(int[] numbers, int a, int b) {
    double cq;

    if (a > b) {

      cq = numbers[a] / numbers[b];
    } else {
      int temp = a;
      a = b;
      b = temp;
      cq = numbers[a] / numbers[b];
    }

    return cq;
  }
}
