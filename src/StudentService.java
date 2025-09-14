import java.util.List;

public class StudentService {
    public static void StudentAdd(List<Student> student, Student newStudent) {
        student.add(newStudent);
        System.out.println("Добавлен студент: " + newStudent.getName());
    }

    public static void StudentDelete(List<Student> student, int id) {
        for (Student s : student) {
            if (s.getId() == id) {
                student.remove(s);
                System.out.println("Студент удалён: " + s.getName());
                return;
            }
        }
    }

    public static void StudentSearch (List<Student> students, String name) {
        for (Student student : students) {
            if (student.getName().equals(name)) {
                System.out.println(student);
            }else {
                return;
            }
        }
    }

    public static void SearchStudentByGrade(List<Student> students, int grade) {
        for (Student student : students) {
            if (student.getGrade() < grade) {
                System.out.println(student);
            }else{
                System.out.println("Студент не найден");
            }
        }
    }
}
