package cgpa;

import java.util.ArrayList;

public class CGPACalculator {

     private ArrayList<Course> courses;

     public CGPACalculator() {
          courses = new ArrayList<>();
    }

     public void addCourse(Course course) {
        courses.add(course);
    }

     public double getGradePoint(String grade) {

         switch (grade) {
            case "A+":
            case "A":
                return 4.00;

             case "A-":
                return 3.67;

             case "B+":
                return 3.33;

             case "B":
                return 3.00;

             case "B-":
                return 2.67;

             case "C+":
                return 2.33;

             case "C":
                return 2.00;

             case "D":
                return 1.00;

             case "F":
                return 0.00;

            default:
                return 0.00;
        }
    }

    public double calculateCGPA() {

        double totalPoints = 0;
        double totalCredits = 0;

        for (Course course : courses) {

            double gradePoint = getGradePoint(course.getGrade());

            totalPoints += gradePoint * course.getCredit();

            totalCredits += course.getCredit();
        }

        if (totalCredits == 0) {
            return 0;
        }

        return totalPoints / totalCredits;
    }

    public ArrayList<Course> getCourses() {
        return courses;
    }
}