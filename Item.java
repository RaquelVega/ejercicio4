// Clase base abstracta para todos los items
public abstract class Item {
    protected String nombre;
    protected String descripcion;
    protected int cantidad;
    
    public Item(String nombre, String descripcion, int cantidad) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
    }
    
    // Getters y setters
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public int getCantidad() {
        return cantidad;
    }
    
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    
    // Método abstracto que deben implementar las clases hijas
    public abstract void usar(Personaje objetivo);
    
    // Método para consumir el item
    public boolean consumir() {
        if (cantidad > 0) {
            cantidad--;
            return true;
        }
        return false;
    }
    
    @Override
    public String toString() {
        return nombre + " (" + cantidad + ") - " + descripcion;
    }
}