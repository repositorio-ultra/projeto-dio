package projetodio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ProjectoDioApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjectoDioApplication.class, args);
	}

}
