package ucr.ac.ProyectoCitas.jpa.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "Specialty") // Asegura que Hibernate mapea a la tabla `Specialty`

public class SpecialtyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "consultation_duration") // Mapea al nombre correcto en la base de datos
    private Integer consultationDuration;

    public SpecialtyEntity() {
    }

    public SpecialtyEntity(Long id, String name, Integer consultationDuration) {
        this.id = id;
        this.name = name;
        this.consultationDuration = consultationDuration;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getConsultationDuration() {
        return consultationDuration;
    }

    public void setConsultationDuration(Integer consultationDuration) {
        this.consultationDuration = consultationDuration;
    }
}
