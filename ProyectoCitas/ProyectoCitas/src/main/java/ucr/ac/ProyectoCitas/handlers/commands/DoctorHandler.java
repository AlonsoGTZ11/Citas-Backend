package ucr.ac.ProyectoCitas.handlers.commands;

import ucr.ac.ProyectoCitas.jpa.entities.DoctorEntity;

public interface DoctorHandler {
    String registerDoctor(DoctorEntity doctor);
}
