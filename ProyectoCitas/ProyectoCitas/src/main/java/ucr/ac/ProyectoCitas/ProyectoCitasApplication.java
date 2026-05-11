package ucr.ac.ProyectoCitas;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProyectoCitasApplication {

	public static void main(String[] args) {
		// Cargar variables desde el archivo .env
		Dotenv dotenv = Dotenv.load();

		// Setear las propiedades del sistema con las variables del .env
		System.setProperty("DATABASE_URL", dotenv.get("DATABASE_URL"));
		System.setProperty("DATABASE_USERNAME", dotenv.get("DATABASE_USERNAME"));
		System.setProperty("DATABASE_PASSWORD", dotenv.get("DATABASE_PASSWORD"));

		SpringApplication.run(ProyectoCitasApplication.class, args);
	}
}
