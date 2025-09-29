// Clase hija Mago que hereda de Personaje
public class Mago extends Personaje {
    private int mana; // Atributo específico del mago
    private int manaMaximo;
    
    // Constructor que llama al constructor de la clase padre
    public Mago(String nombre, int vida, int ataque, int defensa, int mana) {
        super(nombre, vida, ataque, defensa); // Llama al constructor de Personaje
        this.mana = mana;
        this.manaMaximo = mana;
        // Mago tiene capacidad normal de items
        this.inventario = new Inventario(5);
        inicializarItemsMago();
    }
    
    // Getter y Setter específicos para mana
    public int getMana() {
        return mana;
    }
    
    public void setMana(int mana) {
        this.mana = Math.min(mana, manaMaximo);
    }
    
    public int getManaMaximo() {
        return manaMaximo;
    }
    
    public void setManaMaximo(int manaMaximo) {
        this.manaMaximo = manaMaximo;
    }
    
    // Sobrescribe el método atacar para usar magia
    @Override
    public void atacar(Personaje enemigo) {
        if (mana >= 10) {
            int danio = this.ataque + 15; // Ataque mágico ignora defensa parcialmente
            danio = danio - (enemigo.getDefensa() / 2);
            if (danio > 0) {
                enemigo.setVida(enemigo.getVida() - danio);
                this.mana -= 10;
                System.out.println(this.nombre + " (Mago) lanza un hechizo a " + 
                                 enemigo.getNombre() + " causando " + danio + " de daño mágico");
                System.out.println("Mana restante: " + this.mana + "/" + this.manaMaximo);
            }
        } else {
            // Ataque físico normal si no tiene mana
            super.atacar(enemigo);
            System.out.println("Sin mana suficiente, ataque físico usado");
        }
    }
    
    // Método específico del mago
    public void curar() {
        if (mana >= 20) {
            this.setVida(this.getVida() + 30);
            this.mana -= 20;
            System.out.println(this.nombre + " se cura 30 puntos de vida");
            System.out.println("Mana restante: " + this.mana + "/" + this.manaMaximo);
        } else {
            System.out.println(this.nombre + " no tiene suficiente mana para curarse");
        }
    }
    
    // Items específicos del mago
    private void inicializarItemsMago() {
        inventario.agregarItem(new Pocion("Poción de Mana", "Restaura 25 MP", 3, 25) {
            @Override
            public void usar(Personaje objetivo) {
                if (consumir() && objetivo instanceof Mago) {
                    Mago mago = (Mago) objetivo;
                    int manaAnterior = mago.getMana();
                    mago.setMana(mago.getMana() + getPuntosCuracion());
                    System.out.println(objetivo.getNombre() + " usa " + getNombre() + 
                                     " y recupera " + getPuntosCuracion() + " puntos de mana");
                    System.out.println("Mana: " + manaAnterior + " → " + mago.getMana());
                }
            }
        });
        inventario.agregarItem(new Pocion("Poción Menor", "Restaura 30 HP", 2, 30));
        inventario.agregarItem(new PocionAtaque("Poción Mágica", "Aumenta ataque +8 por 4 turnos", 2, 8, 4));
    }
    
    @Override
    public void mostrarEstado() {
        super.mostrarEstado(); // Llama al método de la clase padre
        System.out.println("Mana: " + mana + "/" + manaMaximo);
    }
}