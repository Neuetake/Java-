public class BookB7 {
  private String author;
  private String title;
  private int price;

  public void setAuthor(String author) {
    this.author = author;
  }

  public void setPrice(int price) {
    this.price = price;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getAuthor() {
    return this.author;
  }

  public int getPrice() {
    return this.price;
  }

  public String getTitle() {
    return this.title;
  }

  public String toString() {
    return "本「" + this.title + "」著者「" + this.author + "」金額「" + this.price + "円」";
  }

}
