public class PointCard87 extends Card87 {
  private int point = 0;

  public PointCard87(String name) {
    super(name);

  }

  public PointCard87(String name, int p) {
    super(name);
    this.point = p;

  }

  public void show() {
    super.show();
    System.out.println(this.point + "ポイント");
  }

  public void addPoint(int p) {
    this.point += (p * 0.1);
    int ap = p * 1 / 10;
    System.out.println(ap + "ポイント追加");
  }

}
