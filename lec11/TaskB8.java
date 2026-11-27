public class TaskB8 {
  private String taskName;
  private double priorityLevel;

  public TaskB8() {

  }

  public void setTaskName(String taskName) {
    this.taskName = taskName;
  }

  public void setPriorityLevel(double priorityLevel) {
    this.priorityLevel = priorityLevel;
  }

  public String getTaskName() {
    return taskName;
  }

  public double getPriorityLevel() {
    return priorityLevel;
  }

  public String toString() {

    return this.taskName + "[優先度]" + String.format("%.1f", this.priorityLevel);
  }

}
