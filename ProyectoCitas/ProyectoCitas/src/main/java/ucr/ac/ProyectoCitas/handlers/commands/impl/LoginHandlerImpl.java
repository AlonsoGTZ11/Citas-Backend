package ucr.ac.ProyectoCitas.handlers.commands.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ucr.ac.ProyectoCitas.handlers.commands.LoginHandler;
import ucr.ac.ProyectoCitas.jpa.repositories.DoctorRepository;
import ucr.ac.ProyectoCitas.jpa.repositories.StudentRepository;

@Component
public class LoginHandlerImpl implements LoginHandler {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Result handle(Command command) {
        // Buscar en la tabla de Doctores
        var doctor = doctorRepository.findByContactEmailAndPassword(command.email(), command.password());
        if (doctor.isPresent()) {
            var doc = doctor.get();
            return new Result.SuccessDoctor("TOKEN_AQUÍ", doc.getFullName(), doc.getContactEmail(), "doctor" );
        }

        // Buscar en la tabla de Estudiantes
        var student = studentRepository.findByEmailAndPassword(command.email(), command.password());
        if (student.isPresent()) {
            var stud = student.get();
            return new Result.SuccessStudend("TOKEN_AQUÍ", stud.getFullName(), stud.getEmail(), "student",stud.getStudentId());
        }

        // Credenciales inválidas
        return new Result.InvalidCredentials();
    }
}
