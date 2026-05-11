package ucr.ac.ProyectoCitas.handlers.commands.impl;

import org.springframework.stereotype.Service;
import ucr.ac.ProyectoCitas.handlers.commands.DoctorHandler;
import ucr.ac.ProyectoCitas.jpa.entities.DoctorEntity;
import ucr.ac.ProyectoCitas.jpa.repositories.DoctorRepository;

import java.util.regex.Pattern;

@Service
public class DoctorHandlerImpl implements DoctorHandler {

    private final DoctorRepository doctorRepository;

    public DoctorHandlerImpl(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @Override
    public String registerDoctor(DoctorEntity doctor) {
        validateFields(doctor);
        validateUniqueCollegiateNumber(doctor.getCollegiateNumber());
        doctorRepository.save(doctor);
        return "Doctor registered successfully.";
    }

    private void validateFields(DoctorEntity doctor) {
        if (doctor.getFullName() == null || doctor.getFullName().isBlank()) {
            throw new IllegalArgumentException("Full name cannot be empty.");
        }
        if (doctor.getIdentificationNumber() == null || doctor.getIdentificationNumber().isBlank()) {
            throw new IllegalArgumentException("Identification number cannot be empty.");
        }
        if (doctor.getCollegiateNumber() == null || doctor.getCollegiateNumber().isBlank()) {
            throw new IllegalArgumentException("Collegiate number cannot be empty.");
        }

        if (doctor.getContactEmail() == null || !Pattern.matches("^[\\w._%+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$", doctor.getContactEmail())) {
            throw new IllegalArgumentException("Invalid email format.");
        }
        if (doctor.getContactPhone() == null || !Pattern.matches("^\\d{8}$", doctor.getContactPhone())) {
            throw new IllegalArgumentException("Phone number must have 8 digits.");
        }
    }

    private void validateUniqueCollegiateNumber(String collegiateNumber) {
        if (doctorRepository.existsByCollegiateNumber(collegiateNumber)) {
            throw new IllegalArgumentException("Collegiate number is already registered.");
        }
    }
}
