package ucr.ac.ProyectoCitas.api.rest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ucr.ac.ProyectoCitas.api.types.LoginRequest;
import ucr.ac.ProyectoCitas.api.types.LoginResponse;

import ucr.ac.ProyectoCitas.handlers.commands.LoginHandler;
import ucr.ac.ProyectoCitas.models.BaseException;

@RestController
@RequestMapping("/api/public")
@CrossOrigin(origins = "*")
public class LoginController {

    @Autowired
    private LoginHandler handler;

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        var result = handler.handle(new LoginHandler.Command(
                request.username(),
                request.password()
        ));
        return switch (result) {
            case LoginHandler.Result.SuccessStudend success ->
                    new LoginResponse( success.name(), success.email(), success.userType(),success.studentId());
            case LoginHandler.Result.SuccessDoctor success ->
                    new LoginResponse( success.name(), success.email(), success.userType(),null);
            case LoginHandler.Result.InvalidCredentials invalidCredentials ->
                    throw BaseException.exceptionBuilder().message("Invalid credentials").build();
        };
    }
}