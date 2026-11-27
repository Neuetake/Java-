import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public abstract class BaseTableT03<T> {
  protected List<T> dataList;

  public BaseTableT03(String fileName) {
    dataList = new ArrayList<>();
    loadData(fileName);
  }

  // 指定されたCSVファイルからデータを読み込むサブクラス
  protected abstract void loadData(String fileName);

  // 指定されたCSVファイルを読み込み、各行をリストとして返す
  protected List<String> readFile(String fileName) {
    List<String> lines = new ArrayList<>();
    try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

      String line;
      while ((line = br.readLine()) != null) {
        lines.add(line);
      }
      // 入出力操作中に発生する例外
    } catch (IOException e) {
      // 例外が発生したメソッドの呼び出し履歴を示す
      e.printStackTrace();
    }
    return lines;
  }

  public List<T> getDataList() {
    return dataList;
  }
}
