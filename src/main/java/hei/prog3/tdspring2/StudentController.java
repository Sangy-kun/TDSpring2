package hei.prog3.tdspring2;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    // Stockage en mémoire vive mm que td2
    private List<Student> students = new ArrayList<>();

    //  A) GET /welcome
    @GetMapping("/welcome")
    public ResponseEntity<String> welcome(@RequestParam(value = "name", required = false) String name) {
        try {
            // Vérifier si le paramètre name est fourni correctement
            if (name == null || name.trim().isEmpty()) {
                // Retourner 400 Bad Request avec un message d'erreur'
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .header("Content-Type", "text/plain")
                        .header("X-Error-Reason", "Missing or empty name parameter")
                        .body("Erreur: Le paramètre 'name' est requis et ne peut pas être vide");
            }

            // Cas normal : retourner 200 OK
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .header("Content-Type", "text/plain")
                    .header("X-Welcome-Message", "Success")
                    .body("Welcome " + name);

        } catch (Exception e) {
            // En cas d'exception inattendue
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .header("Content-Type", "text/plain")
                    .header("X-Error-Reason", e.getMessage())
                    .body("Erreur interne du serveur");
        }
    }

    // B) POST /students
    @PostMapping("/students")
    public ResponseEntity<List<Student>> addStudents(@RequestBody List<Student> newStudents) {
        try {
            // Vérifier si la liste est null ou vide
            if (newStudents == null || newStudents.isEmpty()) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .header("X-Error-Reason", "Student list is empty or null")
                        .body(null);
            }

            // Ajouter les nouveaux étudiants à la mémoire
            students.addAll(newStudents);

            // Retourner 201 Created avec la liste complète des étudiants
            return ResponseEntity
                    .status(HttpStatus.CREATED)  // 201 Created
                    .header("Content-Type", "application/json")
                    .header("X-Students-Count", String.valueOf(students.size()))
                    .header("X-New-Students-Added", String.valueOf(newStudents.size()))
                    .body(students);  // Retourner la liste complète des étudiants

        } catch (Exception e) {
            // En cas d'exception, retourner 500 Internal Server Error
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .header("Content-Type", "application/json")
                    .header("X-Error-Reason", e.getMessage())
                    .body(null);
        }
    }

}