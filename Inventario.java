import java.util.ArrayList;
import java.util.List;

// Clase para manejar el inventario de items
public class Inventario {
    private List<Item> items;
    private int capacidadMaxima;
    
    public Inventario(int capacidadMaxima) {
        this.items = new ArrayList<>();
        this.capacidadMaxima = capacidadMaxima;
    }
    
    // Getters y setters
    public List<Item> getItems() {
        return items;
    }
    
    public void setItems(List<Item> items) {
        this.items = items;
    }
    
    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }
    
    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }
    
    // Agregar item al inventario
    public boolean agregarItem(Item item) {
        if (items.size() < capacidadMaxima) {
            items.add(item);
            return true;
        } else {
            System.out.println("Inventario lleno. No se puede agregar " + item.getNombre());
            return false;
        }
    }
    
    // Usar item por índice
    public void usarItem(int indice, Personaje objetivo) {
        if (indice >= 0 && indice < items.size()) {
            Item item = items.get(indice);
            item.usar(objetivo);
            
            // Remover item si se agotó
            if (item.getCantidad() <= 0) {
                items.remove(indice);
            }
        } else {
            System.out.println("Índice de item inválido");
        }
    }
    
    // Mostrar inventario
    public void mostrarInventario() {
        if (items.isEmpty()) {
            System.out.println("Inventario vacío");
            return;
        }
        
        System.out.println("=== INVENTARIO ===");
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i));
        }
        System.out.println("Capacidad: " + items.size() + "/" + capacidadMaxima);
    }
    
    // Verificar si tiene items
    public boolean tieneItems() {
        return !items.isEmpty();
    }
    
    // Obtener cantidad total de items
    public int getCantidadTotal() {
        return items.stream().mapToInt(Item::getCantidad).sum();
    }
}