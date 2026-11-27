public class Work48 {
  public static void main(String[] args) {
    // 処理対象の配列
    int[] numbers = { 37, 12, 5, 3, 4, 13, 1, 35, 6 };
    // 必要に応じて変数を定義してください。
    for (int i = 0; i < numbers.length - 2; i++) {
      for (int j = i + 1; j < numbers.length - 1; j++) {
        for (int k = j + 1; k < numbers.length; k++) {
          if (isRightTriangle(numbers[i], numbers[j], numbers[k])) {
            System.out.println("(" + numbers[i] + "," + numbers[j] + "," + numbers[k] + ")");
            // 実引数を指定しましょう。
            // ここに処理と結果出力のためのコードを書いてください。
          }
        }
      }
    }
  }

  // 数値を3つ与えると，その3つの数値を辺の長さとした直角三角形が作れるかどうかをtrue/falseで返すメソッド
  // 仮引数を指定し、内部の処理を実装しましょう。
  public static boolean isRightTriangle(int i, int j, int k) {
    int a = 0, b = 0, c = 0;
    if ((i < j) && (k < j)) {
      a = j;
      b = i;
      c = k;

    } else if ((j < i) && (k < i)) {
      a = i;
      b = j;
      c = k;
    } else {

      a = k;
      b = j;
      c = i;
    }

    if ((a * a) == (b * b + c * c)) {
      return true;
    } else {
      return false;
    }

  }
}
