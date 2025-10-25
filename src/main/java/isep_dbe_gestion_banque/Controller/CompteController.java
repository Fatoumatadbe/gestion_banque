package isep_dbe_gestion_banque.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CompteController {
    @RequestMapping("/compte")
    public String getClients() {
        return "Liste des clients";
    }

    @GetMapping("/compte/solde")
    public String getSolde() {
        return "Solde du compte";
    }
}
