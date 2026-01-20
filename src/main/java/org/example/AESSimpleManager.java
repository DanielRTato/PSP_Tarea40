package org.example;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.security.Key;
import java.util.Base64;

public class AESSimpleManager {

    public static Key obtenerClave(String password) throws Exception {
        if (password.length() != 16) {
            throw new Exception("La contraseña debe tener 16 caracteres exactamente.");
        }
        return new SecretKeySpec(password.getBytes(), "AES");
    }

    public static String cifrar(String texto, Key key) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, key);

        byte[] textoBytes = texto.getBytes();
        byte[] cipherBytes = cipher.doFinal(textoBytes);

        return Base64.getEncoder().encodeToString(cipherBytes);
    }

    public static String descifrar(String textoCifrado, Key key) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.DECRYPT_MODE, key);

        byte[] cipherBytes = Base64.getDecoder().decode(textoCifrado);
        byte[] plainBytes = cipher.doFinal(cipherBytes);

        return new String(plainBytes);
    }
}
