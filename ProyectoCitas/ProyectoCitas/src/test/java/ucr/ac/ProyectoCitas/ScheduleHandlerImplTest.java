package ucr.ac.ProyectoCitas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import ucr.ac.ProyectoCitas.dto.DoctorScheduleDTO;
import ucr.ac.ProyectoCitas.handlers.commands.impl.ScheduleHandlerImpl;
import ucr.ac.ProyectoCitas.jpa.entities.DoctorEntity;
import ucr.ac.ProyectoCitas.jpa.entities.ScheduleEntity;
import ucr.ac.ProyectoCitas.jpa.entities.SpecialtyEntity;
import ucr.ac.ProyectoCitas.jpa.repositories.DoctorRepository;
import ucr.ac.ProyectoCitas.jpa.repositories.ScheduleRepository;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ScheduleHandlerImplTest {

    @Mock
    private ScheduleRepository scheduleRepository;

    @Mock
    private DoctorRepository doctorRepository;

    @InjectMocks
    private ScheduleHandlerImpl scheduleHandler;

    private DoctorEntity doctor;
    private SpecialtyEntity specialty;
    private ScheduleEntity schedule;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // Crear una especialidad de prueba
        specialty = new SpecialtyEntity();
        specialty.setId(1L);
        specialty.setName("Cardiology");

        // Crear un doctor de prueba
        doctor = new DoctorEntity();
        doctor.setId(1L);
        doctor.setFullName("Dr. John Doe");
        doctor.setIdentificationNumber("12345");
        doctor.setSpecialty(specialty); // Asignar especialidad

        // Crear un horario de prueba
        schedule = new ScheduleEntity();
        schedule.setId(1L);
        schedule.setDayOfWeek("Monday");
        schedule.setStartTime(LocalTime.of(9, 0));
        schedule.setEndTime(LocalTime.of(17, 0));
        schedule.setDoctor(doctor);
    }

    @Test
    void testRegisterSchedule_Success() {
        // Configurar el comportamiento del mock
        when(doctorRepository.findByIdentificationNumber("12345")).thenReturn(Optional.of(doctor));
        when(scheduleRepository.save(schedule)).thenReturn(schedule);

        // Ejecutar el método del handler
        String result = scheduleHandler.registerSchedule("12345", schedule);

        // Verificar que el resultado es correcto
        assertEquals("Schedule registered successfully.", result);

        // Verificar interacciones con los mocks
        verify(doctorRepository, times(1)).findByIdentificationNumber("12345");
        verify(scheduleRepository, times(1)).save(schedule);
    }

    @Test
    void testRegisterSchedule_DoctorNotFound() {
        // Configurar el mock para que no encuentre el doctor
        when(doctorRepository.findByIdentificationNumber("12345")).thenReturn(Optional.empty());

        // Ejecutar el método y esperar una excepción
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            scheduleHandler.registerSchedule("12345", schedule);
        });

        // Verificar que el mensaje de error es correcto
        assertEquals("Doctor not found with identification number: 12345", exception.getMessage());

        // Verificar que no se llamó al método save del repositorio
        verify(scheduleRepository, never()).save(schedule);
    }

    @Test
    void testGetSchedulesByDoctor_Success() {
        // Configurar el mock para encontrar el doctor y los horarios
        when(doctorRepository.findByIdentificationNumber("12345")).thenReturn(Optional.of(doctor));
        when(scheduleRepository.findSchedulesByDoctorIdentification("12345")).thenReturn(List.of(schedule));

        // Ejecutar el método del handler
        List<DoctorScheduleDTO> schedules = scheduleHandler.getSchedulesByDoctor("12345");

        // Verificar que el resultado contiene la información correcta
        assertNotNull(schedules);
        assertEquals(1, schedules.size());
        assertEquals("Monday", schedules.get(0).getDayOfWeek());
        assertEquals("09:00", schedules.get(0).getStartTime());
        assertEquals("17:00", schedules.get(0).getEndTime());
        assertEquals("Dr. John Doe", schedules.get(0).getDoctorName());
        assertEquals("Cardiology", schedules.get(0).getSpecialtyName());

        // Verificar interacciones con los mocks
        verify(doctorRepository, times(1)).findByIdentificationNumber("12345");
        verify(scheduleRepository, times(1)).findSchedulesByDoctorIdentification("12345");
    }

    @Test
    void testGetSchedulesByDoctor_DoctorNotFound() {
        // Configurar el mock para que no encuentre el doctor
        when(doctorRepository.findByIdentificationNumber("12345")).thenReturn(Optional.empty());

        // Ejecutar el método y esperar una excepción
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            scheduleHandler.getSchedulesByDoctor("12345");
        });

        // Verificar que el mensaje de error es correcto
        assertEquals("Doctor not found with identification number: 12345", exception.getMessage());

        // Verificar que no se llamó al método findSchedulesByDoctorIdentification
        verify(scheduleRepository, never()).findSchedulesByDoctorIdentification("12345");
    }
}
