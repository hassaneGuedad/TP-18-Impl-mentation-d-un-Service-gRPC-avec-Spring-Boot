package ma.projet.grpc;

import ma.projet.grpc.entities.Compte;
import ma.projet.grpc.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GrpcServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(GrpcServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepository compteRepository) {
        return args -> {
            compteRepository.save(new Compte(null, 9800, "2023-01-01", "COURANT"));
            compteRepository.save(new Compte(null, 12000, "2023-02-15", "EPARGNE"));
            compteRepository.save(new Compte(null, 3500, "2023-03-10", "COURANT"));
            System.out.println("Données de test initialisées !");
        };
    }

}
