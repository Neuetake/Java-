public class Work2a {

  public static void main(String[] args) {
    int fNum = 0;
    int sNum = 1;
    int fibo;

    System.out.print(fNum + ",");

    while (sNum < 5000) {/* 最終的にsNumを見るためにsNum<5000にする **/
      System.out.print(sNum + ",");
      fibo = fNum + sNum;

      fNum = sNum;
      sNum = fibo;// 実質sNum=Sn-1+Sn-2になっている
    }

  }

}
