package ma.bimc.comptes;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class IbanValidatorTest {

    @Test
    void ibanValide() {
        assertTrue(IbanValidator.estValide("FR76 3000 6000 0112 3456 7890 189"));
    }

    @Test
    void cleDeControleFausse() {
        assertFalse(IbanValidator.estValide("FR76 3000 6000 0112 3456 7890 188"));
    }

    @Test
    void formatInvalide() {
        assertFalse(IbanValidator.estValide("12345"));
    }

    @Test
    void ibanNul() {
        assertFalse(IbanValidator.estValide(null));
    }
}
