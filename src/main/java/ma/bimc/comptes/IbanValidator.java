package ma.bimc.comptes;

import java.math.BigInteger;

/** Vérifie un IBAN (format + clé de contrôle modulo 97, norme ISO 13616). */
public final class IbanValidator {

    private IbanValidator() { }

    public static boolean estValide(String iban) {
        if (iban == null) {
            return false;
        }
        String s = iban.replace(" ", "").toUpperCase();
        if (!s.matches("[A-Z]{2}[0-9]{2}[A-Z0-9]{10,30}")) {
            return false;
        }
        String reordonne = s.substring(4) + s.substring(0, 4);
        StringBuilder chiffres = new StringBuilder();
        for (char c : reordonne.toCharArray()) {
            chiffres.append(Character.isLetter(c) ? String.valueOf(c - 'A' + 10) : String.valueOf(c));
        }
        return new BigInteger(chiffres.toString()).mod(BigInteger.valueOf(97)).intValue() == 1;
    }
}
