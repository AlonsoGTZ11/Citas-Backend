package ucr.ac.ProyectoCitas.dto;

public class ScheduleDTO {

    private String dayOfWeek;
    private String startTime;
    private String endTime;
    private String doctorName;        // Opcional: Usado cuando se desea incluir datos del doctor.
    private String specialtyName;     // Opcional: Usado cuando se desea incluir la especialidad.
    private Long doctorId;            // Opcional: Para agrupar por doctor si es necesario.
    private String identificationNumber; // Opcional: Identificador único del doctor.

    // Constructor para casos con detalles del doctor
    public ScheduleDTO(String dayOfWeek, String startTime, String endTime, String doctorName, String specialtyName) {
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
        this.doctorName = doctorName;
        this.specialtyName = specialtyName;
    }

    // Constructor para casos agrupados por doctor (sin datos detallados)
    public ScheduleDTO(String dayOfWeek, String startTime, String endTime, Long doctorId, String identificationNumber) {
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
        this.doctorId = doctorId;
        this.identificationNumber = identificationNumber;
    }

    // Constructor sin argumentos para permitir flexibilidad en la creación del objeto
    public ScheduleDTO() {}

    // Getters y Setters
    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getSpecialtyName() {
        return specialtyName;
    }

    public void setSpecialtyName(String specialtyName) {
        this.specialtyName = specialtyName;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public String getIdentificationNumber() {
        return identificationNumber;
    }

    public void setIdentificationNumber(String identificationNumber) {
        this.identificationNumber = identificationNumber;
    }
}
