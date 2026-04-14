
package app;

import Libreria.*;
import java.util.Scanner;

public class AppMedicGestion {
    static Scanner sc = new Scanner(System.in);
    
    public static String input(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine();
    }

    public static void main(String[] args) {
        ICifraContrasena cifrador = new CifraContrasena();
        IValidaEmail validador = new ValidaEmail();
        IGeneraLog logger = new GeneraLog();
        UserResgistration sistema = new UserResgistration(cifrador, validador, logger);

        boolean continuar = true;

        System.out.println("=== BIENVENIDO AL SISTEMA MEDICO ===");

        while (continuar) {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1. Registrar nuevo medico");
            System.out.println("2. Salir del sistema");
            String opcion = input("Seleccione una opcion: ");

            switch (opcion) {
                case "1":
                    System.out.println("\n[Iniciando Registro]");
                    String nombre = input("Ingrese nombre: ");
                    String email = input("Ingrese email: ");
                    String password = input("Ingrese password: ");

                    IFormulario miForm = new Formulario(nombre, email, password);
                    sistema.registrar(miForm);
                    break;

                case "2":
                    System.out.println("\nCerrando el sistema. Hasta luego!");
                    continuar = false; 
                    break;

                default:
                    System.out.println("\nOpcion no válida. Intente de nuevo.");
                    break;
            }
        }
    }
}
