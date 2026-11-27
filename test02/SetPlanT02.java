public class SetPlanT02 extends BasePlanT02 {
  OptionT02[] option;

  public SetPlanT02(String destination, int fare, int distance, double rate, OptionT02[] option) {
    super(destination, fare, distance, rate);
    this.option = option;

  }

  public int calcTotalCost() {
    double cost = super.fare * 2;
    double optioncost = 0;
    if (super.distance > 600) {
      cost *= 0.9;
    }

    for (OptionT02 op : option) {
      optioncost += op.price;
    }
    optioncost *= 0.8;

    double totalcost = cost + optioncost;

    totalcost *= (1 - super.rate);
    return (int) totalcost;
  }

  public void showplan() {
    System.out.printf("%10s/%8.1f/%8d円\n", super.area, super.rate, this.calcTotalCost());
    for (OptionT02 op : option) {
      System.out.printf("%10s/%8d円\n", op.name, op.price);
    }

  }

}
