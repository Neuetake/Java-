import java.util.Scanner;

public class Test02 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    if (args.length < 3) {
      System.out.println("旅行の行先と片道の運賃と片道の移動距離を指定してください");

    } else if (args.length == 3) {
      String destination = args[0];
      int fare = Integer.parseInt(args[1]);
      int distance = Integer.parseInt(args[2]);
      double rate = 0;
      System.out.println("割引率を入力");
      rate = sc.nextDouble();

      BasePlanT02 Baseplan = new BasePlanT02(destination, fare, distance, rate);

      Baseplan.showplan();

    } else if (args.length == 4) {
      String destination = args[0];
      int fare = Integer.parseInt(args[1]);
      int distance = Integer.parseInt(args[2]);
      double rate = 0;
      System.out.println("割引率を入力");
      rate = sc.nextDouble();

      int optioncount = Integer.parseInt(args[3]);
      OptionT02[] option = new OptionT02[optioncount];

      SetPlanT02 setplan = new SetPlanT02(destination, fare, distance, rate, option);

      for (int i = 0; i < optioncount; i++) {

        System.out.println("オプション名と価格を入力");
        String optionname = (sc.next());
        int optionprice = Integer.parseInt(sc.next());

        option[i] = new OptionT02(optionname, optionprice);
      }

      setplan.showplan();

    }

    sc.close();
  }
}
