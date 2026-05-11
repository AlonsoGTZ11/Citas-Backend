package ucr.ac.ProyectoCitas.dto;

import java.time.LocalDateTime;

public class AppointmentHistoryDTO {

    private Long id;
    private String studentId;
    private String doctorName;
    private String reason;
    private LocalDateTime dateTime;
    private String consultingRoom; // Consultorio en formato: ('101', 'Edificio A, Piso 1')

    public AppointmentHistoryDTO(Long id, String studentId, String doctorName, String reason, LocalDateTime dateTime, String consultingRoom) {
        this.id = id;
        this.studentId = studentId;
        this.doctorName = doctorName;
        this.reason = reason;
        this.dateTime = dateTime;
        this.consultingRoom = consultingRoom;
    }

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

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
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

    public String getConsultingRoom() {
        return consultingRoom;
    }

    public void setConsultingRoom(String consultingRoom) {
        this.consultingRoom = consultingRoom;
    }
}
