import java.util.Random;

public class WorkC2 {
  private static int seed = 0;

  public static void main(String[] args) {
    // try-catchを利用して例外処理を実装する
    try {
      parseCommandLineArguments(args);
      Random random = new Random(seed);
      int answer = random.nextInt(99) + 1;
      /*
       * random.nextInt(99) は、0から98までの整数の乱数を生成します。nextInt(int bound) メソッドは、0
       * (inclusive) から指定された値 bound (exclusive) までの範囲の乱数を返します。
       * + 1 を追加することで、生成される乱数の範囲が 1 から 99 になります。これは、元々 0 から 98 までの範囲に +1 をすることによって、1から
       * 99 までの範囲に調整しています。
       */
      System.out.println(answer);

    } catch (NumberFormatException e) {
      System.out.println("乱数の種に整数値以外が指定されました");
      /* 整数じゃない例外 */

    } catch (IllegalArgumentException e) {
      System.out.println("乱数の種を指定してください");
      /* コマンドライン上の例外 */

    }

  }

  // コマンドライン引数の1つ目を数値に変換してseedに代入するメソッド
  // このメソッドはそのまま使用する（変更してはいけない）
  public static void parseCommandLineArguments(String[] args) {
    if (args.length < 1) {
      throw new IllegalArgumentException("コマンドライン引数が指定されていません");
      /* スローしている */
    }
    seed = Integer.parseInt(args[0]);
  }
}
