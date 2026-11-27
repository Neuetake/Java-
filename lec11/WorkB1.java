import java.util.ArrayList;

public class WorkB1 {

  public static void main(String[] args) {
    // 配列を宣言，初期化する
    String[] fruits = { "Apple", "Banana", "Cherry", "Elderberry" };

    // ArrayListを宣言，初期化する
    ArrayList<String> fruitList = new ArrayList<String>();

    // 配列の要素をArrayListに追加する

    for (String f : fruits) {/* fに格納したい変数、fruitsはforで回したいものを書く */
      fruitList.add(f);
    }

    // ArrayListの要素を取り出して出力する
    for (String f : fruitList) {
      System.out.println("フルーツ" + "「" + f + "」");
    }
  }
}
