package ma.tp13.soap.repositories;

import ma.tp13.soap.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, Long> { }
