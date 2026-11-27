public class WorkA1 {
  public static void main(String[] args) {
    AnimalA1 animal1 = new DogA1();// 多態性
    animal1.name = "ポチ";
    animal1.run();

    AnimalA1 animal2 = new CatA1();// 多態性
    animal2.name = "タマ";
    animal2.run();
  }
}
