public class Registro {

    private int id;
    private String nombre;
    private String categoria;
    private int valor;

    public Registro(int id, String nombre, String categoria, int valor) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.valor = valor;
    }

    // === GETTERS ===
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public int getValor() { return valor; }

    // === SETTERS ===
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "[" + id + ", " + nombre + ", " + categoria + ", " + valor + "]";
    }
}
