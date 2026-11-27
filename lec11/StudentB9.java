class StudentB9 {
  private String name;
  private int grade;

  public StudentB9(String name) {
    this.setName(name);
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setGrade(int grade) {
    this.grade = grade;
  }

  public String getName() {
    return name;
  }

  public int getGrade() {
    return grade;
  }

  public String toString() {

    return "名前「" + this.name + "」成績「" + this.grade + "」";
  }

}
