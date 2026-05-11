package ucr.ac.ProyectoCitas.api.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ucr.ac.ProyectoCitas.handlers.commands.DoctorHandler;
import ucr.ac.ProyectoCitas.jpa.entities.DoctorEntity;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin(origins = "*")
public class DoctorController {

    private final DoctorHandler doctorHandler;

    public DoctorController(DoctorHandler doctorHandler) {
        this.doctorHandler = doctorHandler;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerDoctor(@RequestBody DoctorEntity doctor) {
        try {
            String result = doctorHandler.registerDoctor(doctor);
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
