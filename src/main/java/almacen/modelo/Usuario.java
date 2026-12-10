package almacen.modelo;

/** [PILAR POO: HERENCIA] Usuario hereda el id de Entidad. */
public class Usuario extends Entidad {

    // [PILAR POO: ENCAPSULAMIENTO]
    private final String userName;
    private final String nombre;
    private final String apellido;
    private final String telefono;
    private final String email;
    private String password; // siempre cifrada (hash)

    public Usuario(int id, String userName, String nombre, String apellido,
                   String telefono, String email, String password) {
        super(id);
        this.userName = userName;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.email = email;
        this.password = password;
    }

    public String getUserName() { return userName; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    @Override // [PILAR POO: POLIMORFISMO]
    public String getDescripcion() {
        return "el usuario " + userName;
    }
}
