
package Libreria;

public class Formulario implements IFormulario {
    private String name;
    private String email;
    private String password;

    public Formulario(){
        name="";
        email="";
        password="";
    }
    
    public Formulario(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    @Override
    public String getname(){
        return name;
    }
    
    @Override
    public String getEmail(){
        return email;
    }
    
    @Override
    public String getpassword(){
        return password;
    }
    
    
}
