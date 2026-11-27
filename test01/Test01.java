import java.util.Scanner;

public class Test01 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = 0;
    int count = 0;

    n = inputBallNumber(sc);

    String color = inputBallColor(sc, n);

    System.out.println("並べ替えゲームへようこそ");
    System.out.println("ボールをRGBYPの順に並べ替えてください");

    /* trueである間繰り返す */
    while (uncomplited(color, n)) {
      System.out.println("現在のボールの状態");
      printBall(color, n);

      int[] position = inputSwapPosition(sc, color, n);
      color = swapBall(color, position[0], position[1]);
      count++;

    }

    System.out.println("現在のボールの状態");
    printBall(color, n);
    System.out.println("正解です");
    System.out.println(count + "回の操作で正しい順に並べました");

    sc.close();
  }

  public static int inputBallNumber(Scanner sc) {
    System.out.println("ボールの数を入力してください(5以上)");
    int n = sc.nextInt();
    if (n < 5) {
      return inputBallNumber(sc);

    }
    return n;
  }

  /* ボールの色の入力を促す */
  public static String inputBallColor(Scanner sc, int n) {

    System.out.println("ボールの色を入力してください(例 pgrby)");

    String color = sc.next();
    sc.nextLine();

    /* プレイヤーが入力した文字数が指定したボールの数と異なっている */
    if (color.length() != n) {
      System.out.println("入力された文字列の長さが" + n + "ではありません");
      return inputBallColor(sc, n);

    }
    /* プレイヤーが入力した文字にrgbyp以外の異なる文字が含まれている */
    if (containBallColor(color)) {
      System.out.println("入力された文字列にrgbyp以外の文字が含まれています");
      return inputBallColor(sc, n);

    }
    /* プレイヤーが入力した文字にrgbypのいずれかが含まれていない */
    if (!(containValidColor(color))) {
      System.out.println("入力された文字列にrgbypすべてが含まれていません");
      return inputBallColor(sc, n);

    }
    return color;
  }

  /* プレイヤーが入力した文字にrgbyp以外の異なる文字が含まれているか確認する */
  public static boolean containBallColor(String color) {
    char[] array = color.toCharArray();
    for (char c : array) {
      if (c != 'r' && c != 'g' && c != 'b' && c != 'y' && c != 'p') {
        return true;
      }

    }
    return false;

  }

  /* プレイヤーが入力した文字にrgbypのすべてが含まれているか確認するプログラム */
  public static boolean containValidColor(String color) {
    char[] array = color.toCharArray();
    boolean R = false, G = false, B = false, Y = false, P = false;
    for (char c : array) {
      switch (c) {
        case 'r':
          R = true;
          break;
        case 'g':
          G = true;
          break;
        case 'b':
          B = true;
          break;
        case 'y':
          Y = true;
          break;
        case 'p':
          P = true;
          break;
        default:
          break;
      }
    }
    return R && G && B && Y && P;
  }

  public static boolean uncomplited(String color, int n) {
    int r_Num = 0, g_Num = 0, b_Num = 0, y_Num = 0, p_Num = 0;
    char[] c = color.toCharArray();
    char[] correctColor = { 'r', 'g', 'b', 'y', 'p' };

    for (int i = 0; i < n; i++) {
      if (c[i] == correctColor[0]) {
        r_Num = i;
      } else if (c[i] == correctColor[1]) {
        g_Num = i;
      } else if (c[i] == correctColor[2]) {
        b_Num = i;
      } else if (c[i] == correctColor[3]) {
        y_Num = i;
      } else if (c[i] == correctColor[4]) {
        p_Num = i;
      }
    }
    /* ここ間違っている！！ */
    if (r_Num < g_Num && g_Num < b_Num && b_Num < y_Num && y_Num < p_Num) {
      return false;
    }
    return true;
  }

  public static void printBall(String color, int n) {
    int r_Num = 0, g_Num = 0, b_Num = 0, y_Num = 0, p_Num = 0;
    int r_count = 0, g_count = 0, b_count = 0, y_count = 0, p_count = 0;
    char[] c = color.toCharArray();
    char[] correctColor = { 'r', 'g', 'b', 'y', 'p' };
    for (int i = 0; i < n; i++) {
      if (c[i] == correctColor[0]) {
        r_Num = i;
      } else if (c[i] == correctColor[1]) {
        g_Num = i;
      } else if (c[i] == correctColor[2]) {
        b_Num = i;
      } else if (c[i] == correctColor[3]) {
        y_Num = i;
      } else if (c[i] == correctColor[4]) {
        p_Num = i;
      }
    }
    r_count = countColor(correctColor[0], color);
    g_count = countColor(correctColor[1], color);
    b_count = countColor(correctColor[2], color);
    y_count = countColor(correctColor[3], color);
    p_count = countColor(correctColor[4], color);
    /* RGBYPか確認 */
    for (int i = 0; i < n; i++) {
      if (c[i] == c[r_Num] && i < r_count) {
        System.out.print(Character.toUpperCase(c[i]) + " ");
      } else if (c[i] == c[g_Num] && (r_count - 1) < i && i < n - (b_count + y_count + p_count)) {
        System.out.print(Character.toUpperCase(c[i]) + " ");
      } else if (c[i] == c[b_Num] && (r_count - 1) + g_count < i && i < (n - (y_count + p_count))) {
        System.out.print(Character.toUpperCase(c[i]) + " ");
      } else if (c[i] == c[y_Num] && (r_count - 1) + g_count + b_count < i && i < (n - p_count)) {
        System.out.print(Character.toUpperCase(c[i]) + " ");
      } else if (c[i] == c[p_Num] && (r_count - 1) + g_count + b_count + y_count < i) {
        System.out.print(Character.toUpperCase(c[i]) + " ");
      } else {
        System.out.print(Character.toLowerCase(c[i]) + " ");
      }

    }
    System.out.println("");

  }

  public static int[] inputSwapPosition(Scanner sc, String color, int n) {
    int[] position = new int[2];
    System.out.println("交換する位置(0から" + (n - 1) + "の番号)を2つ入力してください(例 0 1)");
    position[0] = sc.nextInt();
    position[1] = sc.nextInt();
    sc.nextLine();
    if (position[0] >= 0 && position[1] < n && position[1] >= 0 && position[0] < n) {
      return position;
    } else {
      System.out.println("入力された位置が範囲外です");
      System.out.println("現在のボールの状態");
      printBall(color, n);
      return inputSwapPosition(sc, color, n);
    }

  }

  public static String swapBall(String color, int pos1, int pos2) {
    char[] c = color.toCharArray();
    char temp = c[pos1];
    c[pos1] = c[pos2];
    c[pos2] = temp;
    return String.copyValueOf(c);
  }

  public static int countColor(char correctColor, String color) {
    char[] c = color.toCharArray();
    int count = 0;
    for (int i = 0; i < c.length; i++) {
      if (c[i] == correctColor) {
        count++;
      }

    }

    return count;
  }

}
