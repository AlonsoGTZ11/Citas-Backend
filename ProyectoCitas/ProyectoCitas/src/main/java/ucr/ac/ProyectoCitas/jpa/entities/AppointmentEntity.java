package ucr.ac.ProyectoCitas.jpa.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "appointment")
public class AppointmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String studentId;  // Relación con Student mediante el ID del estudiante

    @ManyToOne
    @JoinColumn(name = "doctor_id", referencedColumnName = "id", nullable = false)
    private DoctorEntity doctor; // Relación con la entidad Doctor

    private String reason;     // Razón de la cita
    private LocalDateTime dateTime; // Fecha y hora de la cita
//    @Enumerated(EnumType.STRING)  // Indicamos que el tipo es un Enum y que se guardará como String
//    private AppointmentStatus status = AppointmentStatus.PENDING;  // Inicialmente el estado es PENDING
    @ManyToOne
    @JoinColumn(name = "consulting_room_id", referencedColumnName = "id", nullable = true)
    private ConsultingRoomEntity consultingRoom;


    // Getters y setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public DoctorEntity getDoctor() {
        return doctor;
    }

    public void setDoctor(DoctorEntity doctor) {
        this.doctor = doctor;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    // Getter para la relación
    public ConsultingRoomEntity getConsultingRoom() {
        return consultingRoom;
    }

    // Setter para la relación
    public void setConsultingRoom(ConsultingRoomEntity consultingRoom) {
        this.consultingRoom = consultingRoom;
    }
//    public AppointmentStatus getStatus() {
//        return status;
//    }
//
//    public void setStatus(AppointmentStatus status) {
//        this.status = status;
//    }
}
