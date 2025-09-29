// Clase base Personaje actualizada con soporte para items
public class Personaje {
    // Atributos protegidos para que las clases hijas puedan acceder
    protected String nombre;
    protected int vida;
    protected int vidaMaxima;
    protected int ataque;
    protected int ataqueBase;
    protected int defensa;
    protected Inventario inventario;
    
    // Atributos para efectos temporales
    protected int turnosBuffAtaque;
    protected int turnosBuffDefensa;
    
    // Constructor
    public Personaje(String nombre, int vida, int ataque, int defensa) {
        this.nombre = nombre;
        this.vida = vida;
        this.vidaMaxima = vida;
        this.ataque = ataque;
        this.ataqueBase = ataque;
        this.defensa = defensa;
        this.inventario = new Inventario(5); // Capacidad base de 5 items
        this.turnosBuffAtaque = 0;
        this.turnosBuffDefensa = 0;
    }
    
    // Getters (se heredan automáticamente)
    public String getNombre() {
        return nombre;
    }
    
    public int getVida() {
        return vida;
    }
    
    public int getVidaMaxima() {
        return vidaMaxima;
    }
    
    public int getAtaque() {
        return ataque;
    }
    
    public int getAtaqueBase() {
        return ataqueBase;
    }
    
    public int getDefensa() {
        return defensa;
    }
    
    public Inventario getInventario() {
        return inventario;
    }
    
    public int getTurnosBuffAtaque() {
        return turnosBuffAtaque;
    }
    
    public int getTurnosBuffDefensa() {
        return turnosBuffDefensa;
    }
    
    // Setters (se heredan automáticamente)
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public void setVida(int vida) {
        this.vida = Math.min(vida, vidaMaxima); // No exceder vida máxima
    }
    
    public void setVidaMaxima(int vidaMaxima) {
        this.vidaMaxima = vidaMaxima;
    }
    
    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }
    
    public void setAtaqueBase(int ataqueBase) {
        this.ataqueBase = ataqueBase;
    }
    
    public void setDefensa(int defensa) {
        this.defensa = defensa;
    }
    
    public void setInventario(Inventario inventario) {
        this.inventario = inventario;
    }
    
    public void setTurnosBuffAtaque(int turnos) {
        this.turnosBuffAtaque = turnos;
    }
    
    public void setTurnosBuffDefensa(int turnos) {
        this.turnosBuffDefensa = turnos;
    }
    
    // Método que puede ser sobrescrito
    public void atacar(Personaje enemigo) {
        int danio = this.ataque - enemigo.getDefensa();
        if (danio > 0) {
            enemigo.setVida(enemigo.getVida() - danio);
            System.out.println(this.nombre + " ataca a " + enemigo.getNombre() + 
                             " causando " + danio + " de daño");
        } else {
            System.out.println(this.nombre + " ataca a " + enemigo.getNombre() + 
                             " pero no causa daño");
        }
    }
    
    // Usar item del inventario
    public void usarItem(int indice) {
        inventario.usarItem(indice - 1, this); // -1 porque el menú muestra desde 1
    }
    
    // Actualizar efectos temporales al final del turno
    public void actualizarEfectos() {
        if (turnosBuffAtaque > 0) {
            turnosBuffAtaque--;
            if (turnosBuffAtaque == 0) {
                this.ataque = this.ataqueBase;
                System.out.println("El efecto de ataque de " + nombre + " ha terminado");
            }
        }
        
        if (turnosBuffDefensa > 0) {
            turnosBuffDefensa--;
            if (turnosBuffDefensa == 0) {
                System.out.println("El efecto de defensa de " + nombre + " ha terminado");
            }
        }
    }
    
    public boolean estaVivo() {
        return vida > 0;
    }
    
    public void mostrarEstado() {
        System.out.println(nombre + " - Vida: " + vida + "/" + vidaMaxima + 
                          ", Ataque: " + ataque + ", Defensa: " + defensa);
        if (turnosBuffAtaque > 0) {
            System.out.println("  ⚔️ Buff de ataque por " + turnosBuffAtaque + " turnos");
        }
        if (turnosBuffDefensa > 0) {
            System.out.println("  🛡️ Buff de defensa por " + turnosBuffDefensa + " turnos");
        }
    }
    
    // Inicializar items básicos
    public void inicializarItems() {
        inventario.agregarItem(new Pocion("Poción Menor", "Restaura 30 HP", 3, 30));
        inventario.agregarItem(new PocionAtaque("Poción de Fuerza", "Aumenta ataque +10 por 3 turnos", 2, 10, 3));
    }
}