package ucr.ac.ProyectoCitas.jpa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ucr.ac.ProyectoCitas.jpa.entities.StudentEntity;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
    boolean existsByStudentId(String studentId);
    boolean existsByEmail(String email);
    Optional<StudentEntity> findByEmailAndPassword(String email, String password);
}
