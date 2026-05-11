package ucr.ac.ProyectoCitas.handlers.commands;

import ucr.ac.ProyectoCitas.dto.AppointmentHistoryDTO;
import ucr.ac.ProyectoCitas.jpa.entities.AppointmentEntity;

import java.util.List;

public interface AppointmentHandler {
    String registerAppointment(AppointmentEntity appointment);
    List<AppointmentHistoryDTO> getStudentAppointmentHistory(String studentId);
    //String cancelAppointment(Long appointmentId);  // Declarar el método en la interfaz

}
