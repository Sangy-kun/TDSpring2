package hei.prog3.tdspring4.Service;

import hei.prog3.tdspring4.Entity.Student;
import hei.prog3.tdspring4.Validator.StudentValidator;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private final StudentValidator validator;
    private final List<Student> students = new ArrayList<>();


    public StudentService(StudentValidator validator) {
        this.validator = validator;
    }

    public List<Student> addStudents(List<Student> newStudents) {

        validator.validate(newStudents);


        students.addAll(newStudents);


        return new ArrayList<>(students);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public boolean isEmpty() {
        return students.isEmpty();
    }

    public int count() {
        return students.size();
    }

    public void clear() {
        students.clear();
    }
}