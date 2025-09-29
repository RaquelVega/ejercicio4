// Clase PocionAtaque que hereda de Item
public class PocionAtaque extends Item {
    private int aumentoAtaque;
    private int turnosEfecto;
    
    public PocionAtaque(String nombre, String descripcion, int cantidad, 
                       int aumentoAtaque, int turnosEfecto) {
        super(nombre, descripcion, cantidad);
        this.aumentoAtaque = aumentoAtaque;
        this.turnosEfecto = turnosEfecto;
    }
    
    // Getters y setters específicos
    public int getAumentoAtaque() {
        return aumentoAtaque;
    }
    
    public void setAumentoAtaque(int aumentoAtaque) {
        this.aumentoAtaque = aumentoAtaque;
    }
    
    public int getTurnosEfecto() {
        return turnosEfecto;
    }
    
    public void setTurnosEfecto(int turnosEfecto) {
        this.turnosEfecto = turnosEfecto;
    }
    
    @Override
    public void usar(Personaje objetivo) {
        if (consumir()) {
            int ataqueAnterior = objetivo.getAtaque();
            objetivo.setAtaque(objetivo.getAtaque() + aumentoAtaque);
            objetivo.setTurnosBuffAtaque(turnosEfecto); // Necesitamos agregar este atributo
            System.out.println(objetivo.getNombre() + " usa " + nombre + 
                             " y aumenta su ataque en " + aumentoAtaque + 
                             " por " + turnosEfecto + " turnos");
            System.out.println("Ataque: " + ataqueAnterior + " → " + objetivo.getAtaque());
        } else {
            System.out.println("No tienes más " + nombre + " disponibles");
        }
    }
}