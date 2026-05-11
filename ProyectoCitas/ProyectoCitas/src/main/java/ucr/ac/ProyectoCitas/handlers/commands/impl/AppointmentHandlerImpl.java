package ucr.ac.ProyectoCitas.handlers.commands.impl;

import org.springframework.stereotype.Service;
import ucr.ac.ProyectoCitas.dto.AppointmentHistoryDTO;
import ucr.ac.ProyectoCitas.handlers.commands.AppointmentHandler;
import ucr.ac.ProyectoCitas.jpa.entities.AppointmentEntity;
import ucr.ac.ProyectoCitas.jpa.entities.AppointmentStatus;
import ucr.ac.ProyectoCitas.jpa.repositories.AppointmentRepository;
import ucr.ac.ProyectoCitas.jpa.repositories.DoctorRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AppointmentHandlerImpl implements AppointmentHandler {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;

    public AppointmentHandlerImpl(AppointmentRepository appointmentRepository, DoctorRepository doctorRepository) {
        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
    }

    @Override
    public String registerAppointment(AppointmentEntity appointment) {
        validateFields(appointment);
        validateAvailability(appointment);
        appointmentRepository.save(appointment);
        sendConfirmationEmail(appointment);
        return "Appointment confirmed successfully.";
    }

    private void validateFields(AppointmentEntity appointment) {
        if (appointment.getStudentId() == null || appointment.getStudentId().isBlank()) {
            throw new IllegalArgumentException("Student ID cannot be empty.");
        }
        if (appointment.getDoctor() == null || !doctorRepository.existsById(appointment.getDoctor().getId())) {
            throw new IllegalArgumentException("Selected doctor does not exist.");
        }
        if (appointment.getDateTime() == null || appointment.getDateTime().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Appointment date and time must be valid and in the future.");
        }
        if (appointment.getReason() == null || appointment.getReason().isBlank()) {
            throw new IllegalArgumentException("Reason for appointment cannot be empty.");
        }
    }

    private void validateAvailability(AppointmentEntity appointment) {
        boolean isAvailable = appointmentRepository.existsByDoctorIdAndDateTime(
                appointment.getDoctor().getId(),
                appointment.getDateTime()
        );
        if (isAvailable) {
            throw new IllegalArgumentException("The selected time is not available for this doctor.");
        }
    }

    private void sendConfirmationEmail(AppointmentEntity appointment) {
        // Simulating email sending logic
        System.out.println("Email sent to student: Appointment confirmed.");
    }

    @Override
    public List<AppointmentHistoryDTO> getStudentAppointmentHistory(String studentId) {
        return appointmentRepository.findByStudentIdOrderByDateTimeDesc(studentId)
                .stream()
                .map(appointment -> {
                    // Formatear el consultorio
                    String consultingRoom = (appointment.getConsultingRoom().getRoomNumber() != null) ?
                            String.format("('%s', '%s')",
                                    appointment.getConsultingRoom().getRoomNumber(),
                                    appointment.getConsultingRoom().getLocation())
                            : "No asignado";

                    // Crear el DTO
                    return new AppointmentHistoryDTO(
                            appointment.getId(),
                            appointment.getStudentId(),
                            appointment.getDoctor().getFullName(), // Nombre del doctor
                            appointment.getReason(),
                            appointment.getDateTime(),
                            consultingRoom
                    );
                })
                .collect(Collectors.toList());
    }

//    @Override
//    public String cancelAppointment(Long appointmentId) {
//        // Buscar la cita por ID
//        AppointmentEntity appointment = appointmentRepository.findById(appointmentId)
//                .orElseThrow(() -> new IllegalArgumentException("Appointment not found."));
//
//        // Validar que la cita no esté ya cancelada
//        if (appointment.getStatus() == AppointmentStatus.CANCELED) {
//            throw new IllegalArgumentException("The appointment is already canceled.");
//        }
//
//        // Cambiar el estado a CANCELED
//        appointment.setStatus(AppointmentStatus.CANCELED);
//        appointmentRepository.save(appointment);
//
//        // Simular el envío de correo de cancelación
//        sendCancellationEmail(appointment);
//
//        return "Appointment canceled successfully.";
//    }
//
//    private void sendCancellationEmail(AppointmentEntity appointment) {
//        // Lógica de envío de correo (simulada por ahora)
//        System.out.println("Cancellation email sent to student: Appointment canceled.");
//    }
}
