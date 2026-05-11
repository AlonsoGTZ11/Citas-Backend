package ucr.ac.ProyectoCitas.handlers.commands;

import ucr.ac.ProyectoCitas.jpa.entities.StudentEntity;

public interface StudentHandler {
    String registerStudent(StudentEntity student);
}
