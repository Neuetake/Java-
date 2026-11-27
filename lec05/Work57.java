public class Work57 {
  public static void main(String[] args) {
    if (args.length > 0) {
      int[] array = new int[args.length];
      parseArray(args, array);
      System.out.println("---処理対象の配列---");
      printArray(array);
      selectionSort(array);
      System.out.println("--- selectionSort の結果---");
      printArray(array);
    } else {
      System.out.println("コマンドライン引数を1個以上指定してください。");
    }
  }

  public static void parseArray(String[] args, int[] array) {
    for (int i = 0; i < args.length; i++) {

      array[i] = Integer.parseInt(args[i]);
    }
  }

  public static void printArray(int[] array) {
    System.out.print("[" + array[0]);
    for (int i = 1; i < array.length; i++) {
      System.out.print(" " + array[i]);
    }
    System.out.println("]");
  }

  public static void selectionSort(int[] array) {
    int n = array.length;
    for (int i = 0; i < n - 1; i++) {
      int minIndex = i;
      for (int j = i + 1; j < n; j++) {
        if (array[j] < array[minIndex]) {
          minIndex = j;
        }
      }
      int temp = array[minIndex];
      array[minIndex] = array[i];
      array[i] = temp;
    }

  }
}
