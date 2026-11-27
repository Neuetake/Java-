public class BasePlanT02 {
  String area;
  int fare;
  int distance;
  double rate;

  public BasePlanT02() {

  }

  public BasePlanT02(String destination, int fare, int distance, double rate) {
    this.area = destination;
    this.fare = fare;
    this.distance = distance;
    this.rate = rate;
  }

  public void showplan() {

    System.out.printf("%10s/%8.1f/%8d円\n", this.area, this.rate, calcTotalCost());

  }

  public int calcTotalCost() {
    double cost = this.fare * 2;
    if (this.distance > 600) {
      cost *= 0.9;
    }
    cost *= (1 - this.rate);
    return (int) cost;
  }

}
