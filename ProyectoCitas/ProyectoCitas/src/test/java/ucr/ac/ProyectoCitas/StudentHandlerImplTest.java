package ucr.ac.ProyectoCitas.handlers.commands.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ucr.ac.ProyectoCitas.jpa.entities.StudentEntity;
import ucr.ac.ProyectoCitas.jpa.repositories.StudentRepository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StudentHandlerImplTest {

    @Mock
    private StudentRepository studentRepository; // Simulamos el repositorio de estudiantes

    @InjectMocks
    private StudentHandlerImpl studentHandler; // La clase que estamos probando

    private StudentEntity validStudent;

    @BeforeEach
    public void setUp() {
        validStudent = new StudentEntity();
        validStudent.setFullName("John Doe");
        validStudent.setStudentId("C17640");
        validStudent.setEmail("john.doe@ucr.ac.cr");
        validStudent.setPhoneNumber("12345678");
        validStudent.setPassword("password123");
    }

    @Test
    public void testRegisterStudent_Success() {
        // Simulamos que el estudiante no está registrado
        when(studentRepository.existsByStudentId(validStudent.getStudentId())).thenReturn(false);
        when(studentRepository.existsByEmail(validStudent.getEmail())).thenReturn(false);

        // Llamamos al método
        String result = studentHandler.registerStudent(validStudent);

        // Verificamos que el resultado es el esperado
        assertEquals("Student registered successfully.", result);

        // Verificamos que el repositorio fue llamado para guardar el estudiante
        verify(studentRepository, times(1)).save(validStudent);
    }

    @Test
    public void testRegisterStudent_StudentIdAlreadyExists() {
        // Simulamos que el ID del estudiante ya está registrado
        when(studentRepository.existsByStudentId(validStudent.getStudentId())).thenReturn(true);

        // Intentamos registrar al estudiante y verificamos que se lance la excepción
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            studentHandler.registerStudent(validStudent);
        });

        assertEquals("Student ID is already registered.", exception.getMessage());

        // Verificamos que no se llame al método save
        verify(studentRepository, never()).save(validStudent);
    }

    @Test
    public void testRegisterStudent_EmailAlreadyExists() {
        // Simulamos que el email ya está registrado
        when(studentRepository.existsByStudentId(validStudent.getStudentId())).thenReturn(false);
        when(studentRepository.existsByEmail(validStudent.getEmail())).thenReturn(true);

        // Intentamos registrar al estudiante y verificamos que se lance la excepción
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            studentHandler.registerStudent(validStudent);
        });

        assertEquals("Email is already registered.", exception.getMessage());

        // Verificamos que no se llame al método save
        verify(studentRepository, never()).save(validStudent);
    }

    @Test
    public void testRegisterStudent_InvalidStudentId() {
        validStudent.setStudentId("12345"); // Un ID inválido

        // Llamamos al método y verificamos que se lance la excepción
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            studentHandler.registerStudent(validStudent);
        });

        assertEquals("Student ID must follow the format (e.g., C17640).", exception.getMessage());

        // Verificamos que no se llame al método save
        verify(studentRepository, never()).save(validStudent);
    }

    @Test
    public void testRegisterStudent_InvalidEmail() {
        validStudent.setEmail("invalid.email"); // Un email inválido

        // Llamamos al método y verificamos que se lance la excepción
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            studentHandler.registerStudent(validStudent);
        });

        assertEquals("Email must be a valid institutional email.", exception.getMessage());

        // Verificamos que no se llame al método save
        verify(studentRepository, never()).save(validStudent);
    }

    @Test
    public void testRegisterStudent_InvalidPhoneNumber() {
        validStudent.setPhoneNumber("12345"); // Un número de teléfono inválido

        // Llamamos al método y verificamos que se lance la excepción
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            studentHandler.registerStudent(validStudent);
        });

        assertEquals("Phone number must have 8 digits.", exception.getMessage());

        // Verificamos que no se llame al método save
        verify(studentRepository, never()).save(validStudent);
    }
}
