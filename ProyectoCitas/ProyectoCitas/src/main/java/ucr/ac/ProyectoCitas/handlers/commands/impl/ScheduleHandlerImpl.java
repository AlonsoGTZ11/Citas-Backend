package ucr.ac.ProyectoCitas.handlers.commands.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ucr.ac.ProyectoCitas.dto.DoctorScheduleDTO;
import ucr.ac.ProyectoCitas.dto.ScheduleDTO;
import ucr.ac.ProyectoCitas.handlers.commands.ScheduleHandler;
import ucr.ac.ProyectoCitas.jpa.entities.DoctorEntity;
import ucr.ac.ProyectoCitas.jpa.entities.ScheduleEntity;
import ucr.ac.ProyectoCitas.jpa.repositories.DoctorRepository;
import ucr.ac.ProyectoCitas.jpa.repositories.ScheduleRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ScheduleHandlerImpl implements ScheduleHandler {

    private final ScheduleRepository scheduleRepository;
    private final DoctorRepository doctorRepository;

    public ScheduleHandlerImpl(ScheduleRepository scheduleRepository, DoctorRepository doctorRepository) {
        this.scheduleRepository = scheduleRepository;
        this.doctorRepository = doctorRepository;
    }


    @Override
    @Transactional
    public String modifySingleSchedule(String identificationNumber, ScheduleEntity schedule) {
        if (identificationNumber == null || schedule == null) {
            throw new IllegalArgumentException("Doctor identification number and schedule cannot be null.");
        }

        // Buscar el doctor por identificationNumber
        DoctorEntity doctor = doctorRepository.findByIdentificationNumber(identificationNumber)
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found with identification number: " + identificationNumber));

        if (schedule.getId() != null) {
            // Actualizar horario existente
            ScheduleEntity existingSchedule = scheduleRepository.findById(schedule.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Schedule with ID " + schedule.getId() + " not found."));
            existingSchedule.setDayOfWeek(schedule.getDayOfWeek());
            existingSchedule.setStartTime(schedule.getStartTime());
            existingSchedule.setEndTime(schedule.getEndTime());
            existingSchedule.setDoctor(doctor);
            scheduleRepository.save(existingSchedule);
        } else {
            // Crear nuevo horario
            schedule.setDoctor(doctor);
            scheduleRepository.save(schedule);
        }

        return "Schedule modified successfully.";
    }


    @Override
    @Transactional
    public String registerSchedule(String identificationNumber, ScheduleEntity schedule) {
        if (identificationNumber == null || schedule == null) {
            throw new IllegalArgumentException("Doctor identification number and schedule cannot be null.");
        }

        // Buscar el doctor por identificationNumber
        DoctorEntity doctor = doctorRepository.findByIdentificationNumber(identificationNumber)
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found with identification number: " + identificationNumber));

        // Asignar el doctor al horario y guardar
        schedule.setDoctor(doctor);
        scheduleRepository.save(schedule);

        return "Schedule registered successfully.";
    }


    @Override
    public List<DoctorScheduleDTO> getSchedulesByDoctor(String identificationNumber) {
        var doctor = doctorRepository.findByIdentificationNumber(identificationNumber)
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found with identification number: " + identificationNumber));

        List<ScheduleEntity> schedules = scheduleRepository.findSchedulesByDoctorIdentification(doctor.getIdentificationNumber());

        // Map each ScheduleEntity to DoctorScheduleDTO
        return schedules.stream()
                .map(schedule -> new DoctorScheduleDTO(
                        schedule.getDayOfWeek(),
                        schedule.getStartTime().toString(),
                        schedule.getEndTime().toString(),
                        doctor.getFullName(),
                        doctor.getSpecialty().getName()))
                .collect(Collectors.toList());
    }


    @Override
    public List<ScheduleEntity> getAvailableSlotsBySpecialty(String specialty) {
        if (specialty == null || specialty.isBlank()) {
            throw new IllegalArgumentException("Specialty cannot be null or empty.");
        }

        return scheduleRepository.findSchedulesBySpecialty(specialty);
    }
}
