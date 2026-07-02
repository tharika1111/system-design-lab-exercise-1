import java.util.ArrayList;

public class StudentService {

    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {

        students.add(s);

        System.out.println("Student Added Successfully!");
    }

    public void displayStudents() {

        if (students.isEmpty()) {

            System.out.println("No Students Found");

            return;
        }

        for (Student s : students) {

            s.display();
        }
    }

    public void searchStudent(int id) {

        for (Student s : students) {

            if (s.getId() == id) {

                s.display();

                return;
            }
        }

        System.out.println("Student Not Found");
    }

}