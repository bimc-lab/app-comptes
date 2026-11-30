package ma.bimc.comptes;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Map;
import org.junit.jupiter.api.Test;

class CompteControllerTest {

    @Test
    void repondValidePourUnIbanCorrect() {
        Map<String, Object> reponse = new CompteController().verifierIban("FR7630006000011234567890189");
        assertEquals(true, reponse.get("valide"));
    }
}
