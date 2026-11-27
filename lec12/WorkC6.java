import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class WorkC6 {
  private static String fname = null;
  /*
   * staticを入れることでインスタンス作成無しで使用できる
   * this.fname=~~~
   */

  public static void main(String[] args) {
    try {
      parseCommandLineArguments(args);
      /* ファイル名取得 */
      Path inputFilePath = Paths.get(fname);
      /* 残りの文字列のリスト linesとして取得 */
      List<String> lines = Files.readAllLines(inputFilePath);

      /* linesに含まれる1行ごとに以下の処理を実行 */
      int i = 1;
      for (String line : lines) {
        ArrayList<Integer> data = new ArrayList<Integer>();

        for (String cell : line.split(",")) {

          data.add(Integer.parseInt(cell));

        }
        System.out.printf("%d: %.1f\n", i, calcAverage(data));
        i++;
      }

    } catch (IOException e) {
      System.out.println("ファイルの読み込みに失敗しました");
    } catch (NumberFormatException e) {
      System.out.println("整数値以外のデータが含まれています");

    } catch (IllegalArgumentException e) {
      System.out.println("CSVファイルのファイル名を指定してください");
    }
  }

  // データ（整数値のリスト）を受け取って平均を計算するメソッド
  public static double calcAverage(ArrayList<Integer> data) {
    double ave = 0.0;
    double count = 0.0;
    double total = 0.0;

    for (int d : data) {
      total += d;
      count++;
    }
    ave = total / count;

    return ave;
  }

  // コマンドライン引数の1つ目の文字列を取得して返すメソッド
  // このメソッドはそのまま使用する（変更してはいけない）
  public static void parseCommandLineArguments(String[] args) {
    if (args.length < 1) {
      throw new IllegalArgumentException("コマンドライン引数が指定されていません");
    }
    fname = args[0];
  }
}
