public class Work23 {
  public static void main(String[] args) {

    // 変数を作成
    String name = "工大花子";
    int japanese = 70;
    int mathematical = 87;
    double average;

    // 国語の点数と数学の点数の平均値を計算（変数名はaverageとする）
    average = (double) (japanese + mathematical) / 2;

    // 国語の点数を表示
    System.out.println(name + "さんの国語の点数は" + japanese + "点です。");

    // 数学の点数を表示
    System.out.println(name + "さんの数学の点数は" + mathematical + "点です。");

    // 国語と数学の平均点を表示
    System.out.println(name + "さんの平均点は" + average + "点です。");

    // 合格または不合格を表示
    if (average >= 80) {
      System.out.println("合格です。");
    } else {
      System.out.println("不合格です。");
    }

  }
}
