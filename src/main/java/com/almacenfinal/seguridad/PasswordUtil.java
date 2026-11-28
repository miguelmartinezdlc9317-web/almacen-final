
package com.almacenfinal.seguridad;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.security.GeneralSecurityException;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordUtil {

    private static final int ITERACIONES = 120000;
    private static final int LONGITUD = 256;
    private static final SecureRandom RANDOM = new SecureRandom();

    public static String hash(String password)
            throws GeneralSecurityException {

        byte[] salt = new byte[16];
        RANDOM.nextBytes(salt);

        byte[] resultado = derivar(
            password.toCharArray(), salt, ITERACIONES, LONGITUD
        );

        return "pbkdf2$" + ITERACIONES + "$"
                + Base64.getEncoder().encodeToString(salt) + "$"
                + Base64.getEncoder().encodeToString(resultado);
    }

    public static boolean verificar(String password, String hash)
            throws GeneralSecurityException {

        if (hash == null) return false;

        String[] partes = hash.split("\\$");

        if (partes.length != 4 || !partes[0].equals("pbkdf2")) {
            return false;
        }

        int iteraciones = Integer.parseInt(partes[1]);
        byte[] salt = Base64.getDecoder().decode(partes[2]);
        byte[] esperado = Base64.getDecoder().decode(partes[3]);

        byte[] resultado = derivar(
            password.toCharArray(),
            salt,
            iteraciones,
            esperado.length * 8
        );

        return MessageDigest.isEqual(esperado, resultado);
    }

    private static byte[] derivar(
            char[] password, byte[] salt,
            int iteraciones, int longitud)
            throws GeneralSecurityException {

        PBEKeySpec spec = new PBEKeySpec(
            password, salt, iteraciones, longitud
        );

        try {
            return SecretKeyFactory
                .getInstance("PBKDF2WithHmacSHA256")
                .generateSecret(spec)
                .getEncoded();
        } finally {
            spec.clearPassword();
        }
    }
}
