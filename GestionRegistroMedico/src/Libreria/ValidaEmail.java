
package Libreria;
import java.util.ArrayList;
import java.util.List;

public class ValidaEmail implements IValidaEmail {
    private static List<String> BDsim = new ArrayList<>();

    public static void guardarEmail(String email) {
        BDsim.add(email.toLowerCase());
    }

    @Override
    public boolean existe(String email) {
        System.out.println("LOG: Buscando '" + email + "' en la lista de registrados...");
        
        if (BDsim.contains(email.toLowerCase())) {
            return true; 
        }
        
        return false; 
    }
}