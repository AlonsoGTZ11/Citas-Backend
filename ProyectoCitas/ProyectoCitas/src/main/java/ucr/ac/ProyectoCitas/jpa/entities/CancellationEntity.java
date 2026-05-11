// TODO esta clase es solamente un placeholder para que el proyecto compile, es un borrador puede cambiar

package ucr.ac.ProyectoCitas.jpa.entities;



import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class CancellationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate cancellationDate;  // Fecha de la cancelación

    private String cancellationReason;  // Motivo de la cancelación


    // Getters y Setters
    public Long getId() {
        return id;
    }

    public LocalDate getCancellationDate() {
        return cancellationDate;
    }

    public void setCancellationDate(LocalDate cancellationDate) {
        this.cancellationDate = cancellationDate;
    }

    public String getCancellationReason() {
        return cancellationReason;
    }

    public void setCancellationReason(String cancellationReason) {
        this.cancellationReason = cancellationReason;
    }


}
