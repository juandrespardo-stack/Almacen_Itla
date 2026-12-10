package almacen.modelo;

/**
 * Clase base de todo lo que se guarda en la base de datos.
 *
 * [PILAR POO: ABSTRACCIÓN]
 * Define lo común (un id y una descripción) sin poder instanciarse.
 */
public abstract class Entidad {

    // [PILAR POO: ENCAPSULAMIENTO] atributo privado con getter y setter.
    private int id;

    protected Entidad(int id) {
        this.id = id;
    }

    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

    /** true si todavía no se ha guardado en la base de datos. */
    public boolean esNueva() { return id == 0; }

    /** [PILAR POO: POLIMORFISMO] cada subclase se describe a su manera. */
    public abstract String getDescripcion();
}
