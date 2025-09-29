// Clase Pocion que hereda de Item
public class Pocion extends Item {
    private int puntosCuracion;
    
    public Pocion(String nombre, String descripcion, int cantidad, int puntosCuracion) {
        super(nombre, descripcion, cantidad);
        this.puntosCuracion = puntosCuracion;
    }
    
    // Getter y setter específicos
    public int getPuntosCuracion() {
        return puntosCuracion;
    }
    
    public void setPuntosCuracion(int puntosCuracion) {
        this.puntosCuracion = puntosCuracion;
    }
    
    @Override
    public void usar(Personaje objetivo) {
        if (consumir()) {
            int vidaAnterior = objetivo.getVida();
            objetivo.setVida(objetivo.getVida() + puntosCuracion);
            System.out.println(objetivo.getNombre() + " usa " + nombre + 
                             " y recupera " + puntosCuracion + " puntos de vida");
            System.out.println("Vida: " + vidaAnterior + " → " + objetivo.getVida());
        } else {
            System.out.println("No tienes más " + nombre + " disponibles");
        }
    }
}