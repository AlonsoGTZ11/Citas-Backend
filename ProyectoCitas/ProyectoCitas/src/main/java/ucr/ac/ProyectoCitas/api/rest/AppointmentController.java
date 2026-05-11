package ucr.ac.ProyectoCitas.api.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ucr.ac.ProyectoCitas.dto.AppointmentHistoryDTO;
import ucr.ac.ProyectoCitas.handlers.commands.AppointmentHandler;
import ucr.ac.ProyectoCitas.jpa.entities.AppointmentEntity;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    private final AppointmentHandler appointmentHandler;

    public AppointmentController(AppointmentHandler appointmentHandler) {
        this.appointmentHandler = appointmentHandler;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerAppointment(@RequestBody AppointmentEntity appointment) {
        try {
            String result = appointmentHandler.registerAppointment(appointment);
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/history/{studentId}")
    public ResponseEntity<List<AppointmentHistoryDTO>> getStudentAppointmentHistory(@PathVariable String studentId) {
        List<AppointmentHistoryDTO> history = appointmentHandler.getStudentAppointmentHistory(studentId);
        return ResponseEntity.ok(history);
    }
}
