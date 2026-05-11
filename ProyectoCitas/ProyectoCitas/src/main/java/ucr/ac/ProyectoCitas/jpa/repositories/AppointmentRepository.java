package ucr.ac.ProyectoCitas.jpa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ucr.ac.ProyectoCitas.jpa.entities.AppointmentEntity;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<AppointmentEntity, Long> {

    // Check if an appointment exists for the given doctor and time
    boolean existsByDoctorIdAndDateTime(Long doctorId, LocalDateTime dateTime);

    // Optionally, find appointments by student
    List<AppointmentEntity> findByStudentId(String studentId);
    // Optionally, find all appointments for a specific doctor
    List<AppointmentEntity> findByDoctorId(Long doctorId);
    List<AppointmentEntity> findByStudentIdOrderByDateTimeDesc(String studentId);
}
