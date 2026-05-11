package ucr.ac.ProyectoCitas.jpa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ucr.ac.ProyectoCitas.jpa.entities.DoctorEntity;

import java.util.Optional;

public interface DoctorRepository extends JpaRepository<DoctorEntity, Long> {

    boolean existsByCollegiateNumber(String collegiateNumber);
    Optional<DoctorEntity> findByIdentificationNumber(String identificationNumber);
    Optional<DoctorEntity> findByContactEmailAndPassword(String email, String password);
}
