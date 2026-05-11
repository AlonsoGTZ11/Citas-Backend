package ucr.ac.ProyectoCitas.jpa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ucr.ac.ProyectoCitas.jpa.entities.ConsultingRoomEntity;

@Repository
public interface ConsultingRoomRepository extends JpaRepository<ConsultingRoomEntity, Long> {
}
