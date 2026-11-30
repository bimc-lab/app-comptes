package ma.bimc.comptes;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/comptes")
public class CompteController {

    @GetMapping("/iban/{iban}")
    public Map<String, Object> verifierIban(@PathVariable String iban) {
        return Map.of("iban", iban, "valide", IbanValidator.estValide(iban));
    }
}
