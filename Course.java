package cgpa;

public class Course {

    private String courseName;
    private double credit;
    private String grade;

    public Course(String courseName, double credit, String grade) {
        this.courseName = courseName;
        this.credit = credit;
        this.grade = grade;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
         this.courseName = courseName;
    }

    public double getCredit() {
         return credit;
    }

    public void setCredit(double credit) {
         this.credit = credit;
    }

    public String getGrade() {
          return grade;
    }

    public void setGrade(String grade) {
         this.grade = grade;
    }
}