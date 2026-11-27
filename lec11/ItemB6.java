public class ItemB6 {
  private String itemName;
  private double price;

  public void setItemName(String itemName) {
    this.itemName = itemName;
  }

  public String getItemName() {
    return itemName;
  }

  public void setPrice(double price) {
    this.price = price;
  }

  public double getPrice() {
    return this.price;
  }

  public String toString() {

    return "アイテム「" + this.itemName + "」価格「" + this.price + "円」";
  }

}
