package ucr.ac.ProyectoCitas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import ucr.ac.ProyectoCitas.dto.AppointmentHistoryDTO;
import ucr.ac.ProyectoCitas.handlers.commands.impl.AppointmentHandlerImpl;
import ucr.ac.ProyectoCitas.jpa.entities.AppointmentEntity;
import ucr.ac.ProyectoCitas.jpa.entities.ConsultingRoomEntity;
import ucr.ac.ProyectoCitas.jpa.entities.DoctorEntity;
import ucr.ac.ProyectoCitas.jpa.repositories.AppointmentRepository;
import ucr.ac.ProyectoCitas.jpa.repositories.DoctorRepository;

import java.time.LocalDateTime;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AppointmentHandlerImplTest {

    @Mock
    private AppointmentRepository appointmentRepository;

    @Mock
    private DoctorRepository doctorRepository;

    @InjectMocks
    private AppointmentHandlerImpl appointmentHandler;

    private AppointmentEntity appointment;
    private DoctorEntity doctor;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // Crear un doctor de prueba
        doctor = new DoctorEntity();
        doctor.setId(1L);
        doctor.setFullName("Dr. John Doe");

        // Crear una cita de prueba
        appointment = new AppointmentEntity();
        appointment.setId(1L);
        appointment.setStudentId("C17640");
        appointment.setDoctor(doctor);
        appointment.setReason("Consulta general");
        appointment.setDateTime(LocalDateTime.now().plusDays(1)); // Fecha válida en el futuro
    }

    @Test
    void testRegisterAppointment_Success() {
        // Configurar el mock para encontrar al doctor
        when(doctorRepository.existsById(doctor.getId())).thenReturn(true);

        // Configurar el mock para verificar disponibilidad
        when(appointmentRepository.existsByDoctorIdAndDateTime(doctor.getId(), appointment.getDateTime()))
                .thenReturn(false);

        // Configurar el mock para guardar la cita
        when(appointmentRepository.save(appointment)).thenReturn(appointment);

        // Ejecutar el método
        String result = appointmentHandler.registerAppointment(appointment);

        // Verificar el resultado
        assertEquals("Appointment confirmed successfully.", result);

        // Verificar las interacciones con los mocks
        verify(doctorRepository, times(1)).existsById(doctor.getId());
        verify(appointmentRepository, times(1)).existsByDoctorIdAndDateTime(doctor.getId(), appointment.getDateTime());
        verify(appointmentRepository, times(1)).save(appointment);
    }

    @Test
    void testRegisterAppointment_DoctorNotFound() {
        // Configurar el mock para que el doctor no exista
        when(doctorRepository.existsById(doctor.getId())).thenReturn(false);

        // Ejecutar y esperar excepción
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            appointmentHandler.registerAppointment(appointment);
        });

        // Verificar el mensaje de error
        assertEquals("Selected doctor does not exist.", exception.getMessage());

        // Verificar que no se interactuó con el repositorio de citas
        verify(appointmentRepository, never()).save(any());
    }

    @Test
    void testRegisterAppointment_TimeNotAvailable() {
        // Configurar el mock para que el tiempo no esté disponible
        when(doctorRepository.existsById(doctor.getId())).thenReturn(true);
        when(appointmentRepository.existsByDoctorIdAndDateTime(doctor.getId(), appointment.getDateTime()))
                .thenReturn(true);

        // Ejecutar y esperar excepción
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            appointmentHandler.registerAppointment(appointment);
        });

        // Verificar el mensaje de error
        assertEquals("The selected time is not available for this doctor.", exception.getMessage());

        // Verificar que no se guardó la cita
        verify(appointmentRepository, never()).save(any());
    }

    @Test
    void testGetStudentAppointmentHistory_Success() {
        // Crear un consultorio de prueba
        ConsultingRoomEntity consultingRoom = new ConsultingRoomEntity();
        consultingRoom.setRoomNumber("101");
        consultingRoom.setLocation("Main Building");
        appointment.setConsultingRoom(consultingRoom);

        // Configurar el mock para devolver el historial de citas
        when(appointmentRepository.findByStudentIdOrderByDateTimeDesc("C17640"))
                .thenReturn(List.of(appointment));

        // Ejecutar el método
        List<AppointmentHistoryDTO> history = appointmentHandler.getStudentAppointmentHistory("C17640");

        // Verificar los resultados
        assertNotNull(history);
        assertEquals(1, history.size());
        assertEquals("C17640", history.get(0).getStudentId());
        assertEquals("Dr. John Doe", history.get(0).getDoctorName());
        assertEquals("Consulta general", history.get(0).getReason());
        assertEquals("('101', 'Main Building')", history.get(0).getConsultingRoom());

        // Verificar interacciones con los mocks
        verify(appointmentRepository, times(1)).findByStudentIdOrderByDateTimeDesc("C17640");
    }

    @Test
    void testGetStudentAppointmentHistory_Empty() {
        // Configurar el mock para devolver una lista vacía
        when(appointmentRepository.findByStudentIdOrderByDateTimeDesc("C17640")).thenReturn(List.of());

        // Ejecutar el método
        List<AppointmentHistoryDTO> history = appointmentHandler.getStudentAppointmentHistory("C17640");

        // Verificar los resultados
        assertNotNull(history);
        assertTrue(history.isEmpty());

        // Verificar interacciones con los mocks
        verify(appointmentRepository, times(1)).findByStudentIdOrderByDateTimeDesc("C17640");
    }
}
