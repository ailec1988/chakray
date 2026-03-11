package com.example.demo.utilities;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class util {

    private static final String SECRET_KEY = "12345678901234567890123456789012"; // 32 chars = AES256

    //metodo para criptografar contrasena
    public static String encrypt(String strToEncrypt) {
        try {
            SecretKeySpec secretKey = new SecretKeySpec(
                    SECRET_KEY.getBytes(),
                    "AES"
            );
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            return Base64.getEncoder()
                    .encodeToString(cipher.doFinal(strToEncrypt.getBytes()));
        } catch (Exception e) {
            throw new RuntimeException("Error encrypting password");
        }
    }

    ///metodo para descriptografar contrasenas
    public static String decrypt(String strToDecrypt) {
        try {
            SecretKeySpec secretKey = new SecretKeySpec(
                    SECRET_KEY.getBytes(),
                    "AES"
            );
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            return new String(
                    cipher.doFinal(Base64.getDecoder().decode(strToDecrypt))
            );
        } catch (Exception e) {
            throw new RuntimeException("Error decrypting password");
        }
    }
}
