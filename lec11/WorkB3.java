import java.util.ArrayList;
import java.util.Scanner;

public class WorkB3 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    ArrayList<Integer> num = new ArrayList<Integer>();

    int n = Integer.parseInt(sc.next());
    for (int i = 0; i < n; i++) {
      int a = Integer.parseInt(sc.next());
      num.add(a);
    }
    int target = Integer.parseInt(sc.next());

    int count = 0;

    for (int f : num) {
      if (f == target) {
        count++;

      }

    }
    if (count > 0) {
      System.out.println(target + "はリストに" + count + "回存在します");

    } else {
      System.out.println(target + "はリストに存在しません");
    }

    sc.close();
  }
}
