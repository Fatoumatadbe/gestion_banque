package isep_dbe_gestion_banque.Controller;

import isep_dbe_gestion_banque.Entite.Compte;
import isep_dbe_gestion_banque.Entite.Transfert;
import org.springframework.web.bind.annotation.*;

@RestController
public class ClientController {

    @GetMapping("/clients")
    public String getClients() {
        return "Liste des clients";
    }

    @GetMapping("/client/solde")
    public String getSolde() {
        return "Solde du compte";
    }
}
