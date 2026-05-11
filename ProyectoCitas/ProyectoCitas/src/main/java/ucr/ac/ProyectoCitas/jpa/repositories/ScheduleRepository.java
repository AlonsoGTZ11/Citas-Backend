package ucr.ac.ProyectoCitas.jpa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ucr.ac.ProyectoCitas.jpa.entities.ScheduleEntity;

import java.time.LocalTime;
import java.util.List;

public interface ScheduleRepository extends JpaRepository<ScheduleEntity, Long> {

    /**
     * Verifica si existe un conflicto de horario para un doctor en un día específico y un rango de tiempo.
     */
    @Query("""
        SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END
        FROM ScheduleEntity s
        WHERE s.doctor.id = :doctorId
        AND s.dayOfWeek = :dayOfWeek
        AND (s.startTime < :endTime AND s.endTime > :startTime)
    """)
    boolean existsConflictingSchedule(@Param("doctorId") Long doctorId,
                                      @Param("dayOfWeek") String dayOfWeek,
                                      @Param("startTime") LocalTime startTime,
                                      @Param("endTime") LocalTime endTime);

    /**
     * Elimina todos los horarios de un doctor por su ID.
     */
    void deleteByDoctorId(Long doctorId);

    /**
     * Busca horarios disponibles según la especialidad.
     */
    @Query("""
        SELECT s
        FROM ScheduleEntity s
        JOIN s.doctor d
        JOIN d.specialty sp
        WHERE sp.name = :specialty
    """)
    List<ScheduleEntity> findSchedulesBySpecialty(@Param("specialty") String specialty);

    /**
     * Busca horarios por el ID del doctor.
     */
    @Query("""
        SELECT s
        FROM ScheduleEntity s
        JOIN s.doctor d
        WHERE d.identificationNumber = :identificationNumber
    """)
    List<ScheduleEntity> findSchedulesByDoctorIdentification(@Param("identificationNumber") String identificationNumber);
}
