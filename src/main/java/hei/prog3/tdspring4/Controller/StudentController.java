package hei.prog3.tdspring4.Controller;

import hei.prog3.tdspring4.Entity.Student;
import hei.prog3.tdspring4.Exception.BadRequestException;
import hei.prog3.tdspring4.Service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    private final StudentService studentService;

    // Injection par constructeur (pas besoin de @Autowired)
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/students")
    public ResponseEntity<?> addStudents(@RequestBody List<Student> newStudents) {
        try {
            List<Student> allStudents = studentService.addStudents(newStudents);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .contentType(MediaType.APPLICATION_JSON)
                    .header("X-Students-Count", String.valueOf(allStudents.size()))
                    .body(allStudents);

        } catch (BadRequestException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .contentType(MediaType.TEXT_PLAIN)
                    .header("X-Error-Field", e.getFieldName() != null ? e.getFieldName() : "validation")
                    .body(e.getErrorMessage());

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .contentType(MediaType.TEXT_PLAIN)
                    .body("Erreur interne du serveur: " + e.getMessage());
        }
    }
}