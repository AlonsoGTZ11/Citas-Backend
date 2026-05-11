package ucr.ac.ProyectoCitas.handlers.commands;

public interface LoginHandler {

    record Command(String email, String password) {}

    sealed interface Result {
        record SuccessStudend(String token, String name, String email, String userType,String studentId) implements Result {
        }
        record SuccessDoctor(String token, String name, String email, String userType) implements Result {
        }

        record InvalidCredentials() implements Result {
        }
    }

    Result handle(Command command);
}
