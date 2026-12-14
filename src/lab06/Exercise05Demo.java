package lab06;

interface Authentication {
    boolean login(String credential);
}

class PasswordAuthentication implements Authentication {
    private final String expectedPassword;

    public PasswordAuthentication(String expectedPassword) {
        this.expectedPassword = expectedPassword;
    }

    @Override
    public boolean login(String credential) {
        return expectedPassword.equals(credential);
    }
}

class PinAuthentication implements Authentication {
    private final String expectedPin;

    public PinAuthentication(String expectedPin) {
        this.expectedPin = expectedPin;
    }

    @Override
    public boolean login(String credential) {
        return expectedPin.equals(credential);
    }
}

class BiometricAuthentication implements Authentication {
    // Biometric authentication succeeds when the scanned token matches "fingerprint-ok".
    private static final String VALID_BIOMETRIC_TOKEN = "fingerprint-ok";

    @Override
    public boolean login(String credential) {
        return VALID_BIOMETRIC_TOKEN.equals(credential);
    }
}

public class Exercise05Demo {
    private static void printResult(String label, boolean ok) {
        System.out.println(label + ": " + (ok ? "login ok" : "login failed"));
    }

    public static void main(String[] args) {
        Authentication passwordAuth = new PasswordAuthentication("secret123");
        Authentication pinAuth = new PinAuthentication("1234");
        Authentication biometricAuth = new BiometricAuthentication();

        printResult("password", passwordAuth.login("secret123"));
        printResult("password", passwordAuth.login("wrong"));
        printResult("pin", pinAuth.login("1234"));
        printResult("biometric", biometricAuth.login("fingerprint-ok"));
    }
}