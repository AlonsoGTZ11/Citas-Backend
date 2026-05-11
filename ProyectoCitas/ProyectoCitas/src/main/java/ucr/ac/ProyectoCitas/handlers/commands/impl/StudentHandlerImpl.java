package ucr.ac.ProyectoCitas.handlers.commands.impl;

import org.springframework.stereotype.Service;
import ucr.ac.ProyectoCitas.handlers.commands.StudentHandler;

import ucr.ac.ProyectoCitas.jpa.entities.StudentEntity;
import ucr.ac.ProyectoCitas.jpa.repositories.StudentRepository;

import java.util.regex.Pattern;

@Service
public class StudentHandlerImpl implements StudentHandler {

    private final StudentRepository studentRepository;

    public StudentHandlerImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public String registerStudent(StudentEntity student) {
        validateFields(student);
        validateUniqueCarnet(student.getStudentId(), student.getEmail());

        studentRepository.save(student);
        return "Student registered successfully.";
    }

    private void validateFields(StudentEntity student) {
        if (student.getFullName() == null || student.getFullName().isBlank()) {
            throw new IllegalArgumentException("Full name cannot be empty.");
        }
        if (student.getStudentId() == null || !Pattern.matches("^C\\d{5}$", student.getStudentId())) {
            throw new IllegalArgumentException("Student ID must follow the format (e.g., C17640).");
        }
        if (student.getEmail() == null || !Pattern.matches("^[\\w._%+-]+@ucr\\.ac\\.cr$", student.getEmail())) {
            throw new IllegalArgumentException("Email must be a valid institutional email.");
        }
        if (student.getPhoneNumber() == null || !Pattern.matches("^\\d{8}$", student.getPhoneNumber())) {
            throw new IllegalArgumentException("Phone number must have 8 digits.");
        }
    }

    private void validateUniqueCarnet(String studentId, String email) {
        if (studentRepository.existsByStudentId(studentId)) {
            throw new IllegalArgumentException("Student ID is already registered.");
        }
        if (studentRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email is already registered.");
        }
    }
}
