
package Libreria;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class CifraContrasena implements ICifraContrasena{
    @Override
    public String cifrar(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            
            byte[] hashBytes = digest.digest(password.getBytes(StandardCharsets.UTF_8));
            
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            
            System.out.println("LOG: Contrasena cifrada con SHA-256 (Nivel militar).");
            return hexString.toString();
            
        } catch (NoSuchAlgorithmException e) {
            System.err.println("Error crítico: No se encontro el algoritmo de cifrado.");
            return null;
        }
    }
}
