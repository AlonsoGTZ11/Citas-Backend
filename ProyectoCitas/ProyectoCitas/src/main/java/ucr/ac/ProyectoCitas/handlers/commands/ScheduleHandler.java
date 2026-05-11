package ucr.ac.ProyectoCitas.handlers.commands;

import ucr.ac.ProyectoCitas.dto.DoctorScheduleDTO;
import ucr.ac.ProyectoCitas.jpa.entities.ScheduleEntity;

import java.util.List;

public interface ScheduleHandler {
    String modifySingleSchedule(String identificationNumber, ScheduleEntity schedule);
    String registerSchedule(String identificationNumber, ScheduleEntity schedule);

    List<ScheduleEntity> getAvailableSlotsBySpecialty(String specialty);


    List<DoctorScheduleDTO> getSchedulesByDoctor(String identificationNumber);
}
