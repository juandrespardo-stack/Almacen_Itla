package almacen.modelo;

/** [PILAR POO: HERENCIA] Producto hereda el id de Entidad. */
public class Producto extends Entidad {

    // [PILAR POO: ENCAPSULAMIENTO]
    private final String nombre;
    private final String marca;
    private final String categoria;
    private final int precio;
    private final int stock;

    public Producto(int id, String nombre, String marca, String categoria, int precio, int stock) {
        super(id);
        this.nombre = nombre;
        this.marca = marca;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
    }

    public String getNombre() { return nombre; }
    public String getMarca() { return marca; }
    public String getCategoria() { return categoria; }
    public int getPrecio() { return precio; }
    public int getStock() { return stock; }

    @Override // [PILAR POO: POLIMORFISMO]
    public String getDescripcion() {
        return "el producto " + nombre;
    }
}
