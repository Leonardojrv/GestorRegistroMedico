
package Libreria;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GeneraLog implements IGeneraLog{
    @Override
    public void registrarError(String error) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String timestamp = now.format(formatter);

        System.err.println("\n[LOG DE ERROR] [" + timestamp + "]");
        System.err.println("Detalle: " + error);
        System.err.println("----------------------------------------");
    }
}
