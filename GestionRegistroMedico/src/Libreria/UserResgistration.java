package Libreria;

public class UserResgistration {
    
    private final ICifraContrasena cifrador;
    private final IValidaEmail validador;
    private final IGeneraLog logger;
    
    public UserResgistration(ICifraContrasena cifrador, IValidaEmail validador, IGeneraLog logger) {
        this.cifrador = cifrador;
        this.validador = validador;
        this.logger = logger;
    }
    
    public void registrar(IFormulario form) {
        
        if (form.getname().trim().isEmpty() || 
            form.getEmail().trim().isEmpty() || 
            form.getpassword().trim().isEmpty()) {
        
            logger.registrarError("Intento de registro fallido: Se enviaron campos vacios.");
            
            System.out.println("Error: Todos los campos son obligatorios. No se puede dejar nada en blanco.");
            return;
        }

        String emailLimpio = form.getEmail().trim().toLowerCase();
        String passwordPura = form.getpassword();

        if (validador.existe(emailLimpio)) {
            logger.registrarError("Error en registro: El email " + emailLimpio + " ya esta en uso.");
            System.out.println("No se pudo completar el registro.");
            return; 
        }

        String passwordProtegida = cifrador.cifrar(passwordPura);

        System.out.println("\n--- REGISTRO EXITOSO ---");
        System.out.println("Medico: " + form.getname());
        System.out.println("Email: " + emailLimpio);
        System.out.println("Password guardada como: " + passwordProtegida);
        
        ValidaEmail.guardarEmail(emailLimpio);
    }
}