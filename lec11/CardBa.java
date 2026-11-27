public class CardBa {
  private String number;

  public CardBa(String number) {
    this.setNumber(number);
  }

  public void setNumber(String number) {
    this.number = number;
  }

  public String getNumber() {
    return number;
  }

  public String toString() {
    return "[" + this.number + "]";
  }

}
