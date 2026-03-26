package hei.prog3.tdspring4.Validator;

import hei.prog3.tdspring4.Entity.Student;
import hei.prog3.tdspring4.Exception.BadRequestException;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StudentValidator {

    public void validate(List<Student> students) {
        if (students == null) {
            throw new BadRequestException("La liste d'étudiants ne peut pas être nulle");
        }

        if (students.isEmpty()) {
            throw new BadRequestException("La liste d'étudiants ne peut pas être vide");
        }

        for (int i = 0; i < students.size(); i++) {
            Student student = students.get(i);
            validateStudent(student, i);
        }
    }

    private void validateStudent(Student student, int index) {
        // Validation de la référence
        if (student.getReference() == null || student.getReference().trim().isEmpty()) {
            throw new BadRequestException(
                    "reference",
                    "L'étudiant à l'index " + index + " a une référence invalide (null ou vide)"
            );
        }

        // Validation du prénom
        if (student.getFirstName() == null || student.getFirstName().trim().isEmpty()) {
            throw new BadRequestException(
                    "firstName",
                    "L'étudiant à l'index " + index + " a un prénom invalide (null ou vide)"
            );
        }

        // Validation du nom
        if (student.getLastName() == null || student.getLastName().trim().isEmpty()) {
            throw new BadRequestException(
                    "lastName",
                    "L'étudiant à l'index " + index + " a un nom invalide (null ou vide)"
            );
        }

        // Validation supplémentaire : âge
        if (student.getAge() != null && (student.getAge() < 0 || student.getAge() > 150)) {
            throw new BadRequestException(
                    "age",
                    "L'étudiant à l'index " + index + " a un âge invalide: " + student.getAge()
            );
        }
    }
}