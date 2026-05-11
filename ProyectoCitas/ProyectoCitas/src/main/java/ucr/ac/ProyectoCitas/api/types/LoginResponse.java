package ucr.ac.ProyectoCitas.api.types;

public record LoginResponse (
        String name,
        String email,
        String userType,
        String studentId
){

}
