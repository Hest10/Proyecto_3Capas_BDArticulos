
package entidad;

public class Articulo {
    private int idArticulo, idCategoria, estado;
    private String nombre;
    private double precio;

    public Articulo() {}

    public Articulo(int idArticulo, String nombre, double precio, int idCategoria, int estado) {
        this.idArticulo = idArticulo;
        this.nombre = nombre;
        this.precio = precio;
        this.idCategoria = idCategoria;
        this.estado = estado;
    }

    public int getIdArticulo() { return idArticulo; }
    public void setIdArticulo(int v) { idArticulo = v; }
    public String getNombre() { return nombre; }
    public void setNombre(String v) { nombre = v; }
    public double getPrecio() { return precio; }
    public void setPrecio(double v) { precio = v; }
    public int getIdCategoria() { return idCategoria; }
    public void setIdCategoria(int v) { idCategoria = v; }
    public int getEstado() { return estado; }
    public void setEstado(int v) { estado = v; }
}
