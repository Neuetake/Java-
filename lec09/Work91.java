public class Work91 {
  public static void main(String[] args) {
    if (args.length > 1) {
      int t = 0;
      int count = 0;
      t = Integer.parseInt(args[0]);
      count = countString(args);

      System.out.println(t + "より小さい数は" + count + "個");
    } else {
      System.out.println("コマンドライン引数が2個以上必要");
    }
  }

  public static int countString(String args[]) {
    int count = 0;

    for (int i = 1; i < args.length; i++) {
      if (Integer.parseInt(args[0]) > Integer.parseInt(args[i])) {
        count++;

      }
    }
    return count;

  }
}
