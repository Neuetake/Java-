public class Work2b {

  public static void main(String[] args) {

    System.out.print("  |  1  2  3  4  5  6  7  8  9\n");

    System.out.print("--+---------------------------\n");

    for (int i = 1; i < 10; i++) {
      System.out.printf("%d | ", i);/* 値1桁で右詰で表示 */
      for (int j = 1; j < 10; j++) {
        System.out.printf("%2d ", i * j);/* 値２桁で表示 */
      }
      System.out.println("");
    }

  }

}
