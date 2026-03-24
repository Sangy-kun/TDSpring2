package hei.prog3.tdspring2;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class StudentController {

    private List<Student> students = new ArrayList<>();

    // A) Route GET /welcome avc @RequestParam
    @GetMapping("/welcome")
    public String welcome(@RequestParam(value = "name", defaultValue = "Guest") String name) {
        return "Welcome " + name;
    }

    // B) Route POST /students avec @RequestBody
    @PostMapping("/students")
    public ResponseEntity<String> addStudents(@RequestBody List<Student> newStudents) {
        students.addAll(newStudents);

        String studentNames = students.stream()
                .map(Student::getFullName)
                .collect(Collectors.joining(", "));

        return ResponseEntity.ok(studentNames);
    }

    //C route  GET /students avec @RequestHeader
    @GetMapping("/students")
    public ResponseEntity<String> getStudents(@RequestHeader("Accept") String accept) {
        if ("text/plain".equalsIgnoreCase(accept)) {
            String result = students.stream()
                    .map(s -> s.getFirstName() + " " + s.getLastName())
                    .collect(Collectors.joining(", "));
            return ResponseEntity.ok(result);
        }

        return ResponseEntity
                .status(HttpStatus.UNSUPPORTED_MEDIA_TYPE)
                .body("Format non supporté");
    }

}
