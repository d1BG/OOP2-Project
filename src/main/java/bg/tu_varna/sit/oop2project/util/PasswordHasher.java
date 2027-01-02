package bg.tu_varna.sit.oop2project.util;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class PasswordHasher {
    private static final int COST = 12; // ~2^12 rounds

    public String hash(String rawPassword) {
        // toCharArray because the function only accepts char[]
        return BCrypt.withDefaults().hashToString(COST, rawPassword.toCharArray());
    }

    public boolean verify(String rawPassword, String passwordHash) {
        if (passwordHash == null || passwordHash.isBlank()) {
            return false;
        }
        // toCharArray - see comment above
        BCrypt.Result result = BCrypt.verifyer().verify(rawPassword.toCharArray(), passwordHash);
        return result.verified;
    }
}
