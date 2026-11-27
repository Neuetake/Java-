public class WorkC3 {
  public static void main(String[] args) {
    RepeatMessageC3 rmsg;
    try {
      // RepeatMessageC3 rmsg = new RepeatMessageC3(args);
      // for (int i = 0; i < rmsg.getNum(); i++) {
      // System.out.print(rmsg);
      // if (i < rmsg.getNum() - 1) {
      // System.out.print("/");

      // }
      // }
      rmsg = new RepeatMessageC3(args);
      for (int i = 0; i < rmsg.getNum(); i++) {
        System.out.print(rmsg.getMessage());
        if (i < rmsg.getNum() - 1) {
          System.out.print("/");

        }
      }
    } catch (NumberFormatException e) {
      System.out.println("2つ目のコマンドライン引数にはメッセージを繰り返す回数を指定してください");

    } catch (IllegalArgumentException e) {
      System.out.println("表示するメッセージと繰り返す回数を指定してください");

    }
  }
}
