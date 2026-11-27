import java.util.ArrayList;
import java.util.Scanner;

public class WorkB2 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    ArrayList<Integer> num = new ArrayList<Integer>();

    System.out.println("要素の追加を行うので整数を入力してください");
    int n1 = Integer.parseInt(sc.next());
    num.add(n1);

    System.out.println("要素の追加を行うので整数を入力してください");
    int n2 = Integer.parseInt(sc.next());
    num.add(n2);

    System.out.println(num.indexOf(n1) + 1 + "番目の要素" + n1);
    System.out.println(num.indexOf(n2) + 1 + "番目の要素" + n2);
    sc.close();
  }
}
