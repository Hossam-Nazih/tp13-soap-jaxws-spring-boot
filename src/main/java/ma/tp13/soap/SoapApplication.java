package ma.tp13.soap;

import ma.tp13.soap.entities.Compte;
import ma.tp13.soap.entities.TypeCompte;
import ma.tp13.soap.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class SoapApplication {
    public static void main(String[] args) {
        SpringApplication.run(SoapApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepository repo) {
        return args -> {
            repo.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.COURANT));
            repo.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE));
            repo.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.COURANT));
        };
    }
}
