import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class StudentRankingB9 {
  private ArrayList<StudentB9> students = new ArrayList<>();
  private Scanner sc = new Scanner(System.in);

  void registerStudents() {
    while (true) {
      System.out.println("学生名を入力してください「何も入力せずに改行すると入力を終了します」");
      String name = sc.nextLine();
      if (name.equalsIgnoreCase("")) {
        break;
      }
      boolean a = true;
      for (StudentB9 S : students) {

        if (S.getName().equalsIgnoreCase(name)) {
          System.out.println("既に登録されています");
          a = false;
          break;
        }
      }
      if (a) {

        StudentB9 student = new StudentB9(name);
        students.add(student);
      }
    }

  }

  public void inputGrades() {
    for (StudentB9 s : students) {
      while (true) {
        System.out.println(s.getName() + "の成績を入力してください「0-100の範囲で入力してください」");
        int score = Integer.parseInt(sc.nextLine());
        if (0 <= score && score <= 100) {
          s.setGrade(score);
          break;

        } else {

          System.out.println("成績が範囲外です「0-100の範囲で入力してください」");
        }

      }

    }
  }

  void showStudents() {
    Collections.sort(students, Comparator.comparingInt(StudentB9::getGrade).reversed());
    System.out.println("成績順に学生を表示します");
    for (StudentB9 student : students) {
      System.out.println(student);
    }

  }
}
