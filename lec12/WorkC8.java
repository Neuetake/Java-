
// 必要に応じてimport文を追加する
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class WorkC8 {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    CipherC8 cipher = parseCommandLineArguments(args);
    System.out.println("解読するファイル名を入力してください");
    String fname = sc.nextLine();
    Path inputFilePath = Paths.get(fname);

    // inputFilePathからすべての行を読み込む

    // 1行ずつ取り出し、デコードして出力する

    sc.close();

  }

  public static CipherC8 parseCommandLineArguments(String[] args) {
    if (args.length < 1) {
      throw new IllegalArgumentException("1つのコマンドライン引数が必要です");
    }
    return new CipherC8(args[0]);
  }

}
