import java.util.Scanner;

public class WorkB8 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    TaskListB8 tasks = new TaskListB8();

    Taskway(sc, tasks);

    while (true) {

      System.out.println("タスクを追加しますか[y/n]");
      String answer = sc.nextLine();
      if (answer.equals("y")) {
        Taskway(sc, tasks);

      } else {
        break;
      }
    }

    sc.close();
  }

  public static void Taskway(Scanner sc, TaskListB8 tasks) {

    while (true) {
      System.out.println("タスク名を入力してください「終了するには空のまま Enter キーを押してください」");
      String task = sc.nextLine();
      if (task.equalsIgnoreCase("")) {
        break;
      }
      // ユーザーが空の行を入力した場合、タスクリストを表示する
      System.out.println("優先度を入力してください");
      double priority = Double.parseDouble(sc.nextLine());

      tasks.addTask(task, priority);

    }
    tasks.printAllTasks();
  }
}
