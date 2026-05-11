package ucr.ac.ProyectoCitas.api.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ucr.ac.ProyectoCitas.handlers.commands.StudentHandler;

import ucr.ac.ProyectoCitas.jpa.entities.StudentEntity;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentHandler studentHandler;

    public StudentController(StudentHandler studentHandler) {
        this.studentHandler = studentHandler;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerStudent(@RequestBody StudentEntity student) {
        try {
            String result = studentHandler.registerStudent(student);
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}