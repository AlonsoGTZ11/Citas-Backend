package ucr.ac.ProyectoCitas;

import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import ucr.ac.ProyectoCitas.handlers.commands.impl.DoctorHandlerImpl;
import ucr.ac.ProyectoCitas.jpa.entities.DoctorEntity;
import ucr.ac.ProyectoCitas.jpa.repositories.DoctorRepository;

import static org.junit.jupiter.api.Assertions.*;

class DoctorHandlerImplTest {

    @Mock
    private DoctorRepository doctorRepository;

    @InjectMocks
    private DoctorHandlerImpl doctorHandler;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void registerDoctor_HappyPath() {
        // Arrange
        DoctorEntity doctor = new DoctorEntity();
        doctor.setFullName("Dr. John Doe");
        doctor.setIdentificationNumber("12345");
        doctor.setCollegiateNumber("C-001");
        doctor.setContactEmail("john.doe@example.com");
        doctor.setContactPhone("12345678");

        when(doctorRepository.existsByCollegiateNumber(doctor.getCollegiateNumber())).thenReturn(false);

        // Act
        String result = doctorHandler.registerDoctor(doctor);

        // Assert
        assertEquals("Doctor registered successfully.", result);
        verify(doctorRepository).save(doctor); // Verifica que se llamó al método save
    }
}
