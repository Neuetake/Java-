import java.util.ArrayList;

public class TaskListB8 {
  private ArrayList<TaskB8> tasks = new ArrayList<>();

  // タスクを追加する。既に同じ名前または優先度のタスクが存在する場合は追加しない
  public void addTask(String taskName, double priorityLevel) {

    // 既存のタスク名または優先度を確認する
    for (TaskB8 T : tasks) {
      if (T.getPriorityLevel() == priorityLevel) {
        System.out.println("優先度は既に存在します");
        return;

      } else if (T.getTaskName().equals(taskName)) {
        System.out.println("タスクは既に存在します");
        return;

      }
    }

    // 新しいタスクを追加する
    TaskB8 task = new TaskB8();
    task.setTaskName(taskName);
    task.setPriorityLevel(priorityLevel);
    tasks.add(task);
  }

  // 優先度順にソートしてすべてのタスクを表示する
  public void printAllTasks() {
    // 優先度順にソート（バブルソート）
    for (int i = 0; i < tasks.size() - 1; i++) {
      for (int j = 0; j < tasks.size() - 1 - i; j++) {
        if (tasks.get(j).getPriorityLevel() > tasks.get(j + 1).getPriorityLevel()) { // 交換する
          TaskB8 temp = tasks.get(j);
          tasks.set(j, tasks.get(j + 1));
          tasks.set(j + 1, temp);
        }
      }

    }
    // すべてのタスクを表示
    for (int i = 0; i < tasks.size(); i++) {

      TaskB8 task = tasks.get(i);
      System.out.println((i + 1) + task.toString());
    }

  }
}
