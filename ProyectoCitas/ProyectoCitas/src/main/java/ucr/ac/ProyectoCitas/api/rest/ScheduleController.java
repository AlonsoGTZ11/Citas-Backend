package ucr.ac.ProyectoCitas.api.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ucr.ac.ProyectoCitas.dto.DoctorScheduleDTO;
import ucr.ac.ProyectoCitas.handlers.commands.ScheduleHandler;
import ucr.ac.ProyectoCitas.jpa.entities.ScheduleEntity;

import java.util.List;

@RestController
@RequestMapping("/api/schedules")
@CrossOrigin(origins = "*")
public class ScheduleController {

    private final ScheduleHandler scheduleHandler;

    public ScheduleController(ScheduleHandler scheduleHandler) {
        this.scheduleHandler = scheduleHandler;
    }

    // Endpoint to modify a single schedule using the doctor's identificationNumber
    @PutMapping("/{identificationNumber}")
    public ResponseEntity<?> modifySingleSchedule(
            @PathVariable String identificationNumber,
            @RequestBody ScheduleEntity schedule) {
        try {
            if (schedule.getId() == null) {
                throw new IllegalArgumentException("Schedule ID is required for modification.");
            }
            String result = scheduleHandler.modifySingleSchedule(identificationNumber, schedule);
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error interno del servidor: " + e.getMessage());
        }
    }

    // Endpoint to register a new schedule
    @PostMapping("/{identificationNumber}")
    public ResponseEntity<?> registerSchedule(
            @PathVariable String identificationNumber,
            @RequestBody ScheduleEntity schedule) {
        try {
            String result = scheduleHandler.registerSchedule(identificationNumber, schedule);
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error interno del servidor: " + e.getMessage());
        }
    }

    // Endpoint to get schedules by the doctor's identificationNumber
    @GetMapping("/{identificationNumber}")
    public ResponseEntity<?> getSchedulesByDoctor(@PathVariable String identificationNumber) {
        try {
            List<DoctorScheduleDTO> schedules = scheduleHandler.getSchedulesByDoctor(identificationNumber);
            if (schedules.isEmpty()) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.ok(schedules);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error interno del servidor: " + e.getMessage());
        }
    }

    // Endpoint to get available slots by specialty
    @GetMapping("/availability/{specialty}")
    public ResponseEntity<?> getAvailableSlotsBySpecialty(
            @PathVariable String specialty) {
        try {
            List<ScheduleEntity> availableSchedules = scheduleHandler.getAvailableSlotsBySpecialty(specialty);
            if (availableSchedules.isEmpty()) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.ok(availableSchedules);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error interno del servidor: " + e.getMessage());
        }
    }
}
