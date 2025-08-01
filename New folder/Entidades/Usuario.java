package Entidades;

public class Usuario {
    protected String nombre;
    protected String apellidos;
    protected String identificador;
    protected String contacto;

    public Usuario(String nombre, String apellidos, String identificador, String contacto) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.identificador = identificador;
        this.contacto = contacto;
    }

    // Getters and setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    
    public String getIdentificador() { return identificador; }
    public void setIdentificador(String identificador) { this.identificador = identificador; }
    
    public String getContacto() { return contacto; }
    public void setContacto(String contacto) { this.contacto = contacto; }
}
