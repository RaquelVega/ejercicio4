// Clase hija Guerrero que hereda de Personaje
public class Guerrero extends Personaje {
    private int fuerza; // Atributo específico del guerrero
    
    // Constructor que llama al constructor de la clase padre
    public Guerrero(String nombre, int vida, int ataque, int defensa, int fuerza) {
        super(nombre, vida, ataque, defensa); // Llama al constructor de Personaje
        this.fuerza = fuerza;
        // Guerrero tiene menos capacidad de items pero más poderosos
        this.inventario = new Inventario(3); // Solo 3 slots de items
        inicializarItemsGuerrero();
    }
    
    // Getter y Setter específicos para fuerza
    public int getFuerza() {
        return fuerza;
    }
    
    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }
    
    // Sobrescribe el método atacar para incluir la fuerza
    @Override
    public void atacar(Personaje enemigo) {
        int danio = (this.ataque + this.fuerza) - enemigo.getDefensa();
        if (danio > 0) {
            enemigo.setVida(enemigo.getVida() - danio);
            System.out.println(this.nombre + " (Guerrero) ataca con fuerza a " + 
                             enemigo.getNombre() + " causando " + danio + " de daño");
        } else {
            System.out.println(this.nombre + " (Guerrero) ataca a " + 
                             enemigo.getNombre() + " pero no causa daño");
        }
    }
    
    // Método específico del guerrero
    public void ataqueEspecial(Personaje enemigo) {
        int danio = (this.ataque + this.fuerza * 2) - enemigo.getDefensa();
        if (danio > 0) {
            enemigo.setVida(enemigo.getVida() - danio);
            System.out.println(this.nombre + " usa ATAQUE ESPECIAL contra " + 
                             enemigo.getNombre() + " causando " + danio + " de daño!");
        }
    }
    
    // Items específicos del guerrero (pocos pero potentes)
    private void inicializarItemsGuerrero() {
        inventario.agregarItem(new Pocion("Poción Grande", "Restaura 50 HP", 2, 50));
        inventario.agregarItem(new PocionAtaque("Elixir de Berserker", "Aumenta ataque +15 por 2 turnos", 1, 15, 2));
    }
    
    @Override
    public void mostrarEstado() {
        super.mostrarEstado(); // Llama al método de la clase padre
        System.out.println("Fuerza: " + fuerza);
    }
}
