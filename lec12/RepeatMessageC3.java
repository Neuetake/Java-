public class RepeatMessageC3 {
  private String message;
  private int num;

  public RepeatMessageC3() {
    message = "";
    num = 0;
  }

  public RepeatMessageC3(String[] args) {
    if (args.length < 2) {
      // argsが足りない場合には、IllegalArgumentExceptionを投げる
      throw new IllegalArgumentException("表示するメッセージと繰り返す回数を指定してください");
      /* スローしている */
    }

    // argsを解析し、messageとnumに値を代入する
    setMessage(args[0]);
    try {
      setNum(Integer.parseInt(args[1]));

    } catch (Exception e) {
      throw new NumberFormatException("2つ目のコマンドライン引数にはメッセージを繰り返す回数を指定してください");
    }

  }

  // toString()をオーバーライドする
  public String toString() {
    return this.message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  public void setNum(int num) {
    this.num = num;
  }

  public String getMessage() {
    return message;
  }

  public int getNum() {
    return num;
  }

}
