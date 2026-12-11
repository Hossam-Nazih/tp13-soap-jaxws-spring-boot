package ma.tp13.soap.ws;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import ma.tp13.soap.entities.Compte;
import ma.tp13.soap.entities.TypeCompte;
import ma.tp13.soap.repositories.CompteRepository;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
@WebService(serviceName = "BanqueWS")
public class CompteSoapService {
    private final CompteRepository compteRepository;

    public CompteSoapService(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    @WebMethod
    public List<Compte> getComptes() {
        return compteRepository.findAll();
    }

    @WebMethod
    public Compte getCompteById(@WebParam(name = "id") Long id) {
        return compteRepository.findById(id).orElse(null);
    }

    @WebMethod
    public Compte createCompte(@WebParam(name = "solde") double solde, @WebParam(name = "type") TypeCompte type) {
        return compteRepository.save(new Compte(null, solde, new Date(), type));
    }

    @WebMethod
    public boolean deleteCompte(@WebParam(name = "id") Long id) {
        if (compteRepository.existsById(id)) {
            compteRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
