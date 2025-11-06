import student.entity.Student;
import student.entity.Validator;

public class Main {
    public static void main(String[] args) throws IllegalAccessException {
        Validator validator = new Validator();
        Student student = new Student("Tunar", "abc",15 );

           validator.validate(student);

    }
}