import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE BATALLA CON HERENCIA E ITEMS ===\n");
        
        // Crear personajes usando las clases hijas
        Guerrero guerrero = new Guerrero("Arthas", 120, 25, 15, 20);
        Mago mago = new Mago("Gandalf", 80, 20, 10, 60);
        
        System.out.println("Estado inicial:");
        guerrero.mostrarEstado();
        mago.mostrarEstado();
        
        System.out.println("\n=== DEMOSTRACIÓN DE HERENCIA E ITEMS ===");
        
        // Mostrar inventarios iniciales
        System.out.println("\n1. Inventario del Guerrero:");
        guerrero.getInventario().mostrarInventario();
        
        System.out.println("\n2. Inventario del Mago:");
        mago.getInventario().mostrarInventario();
        
        // Demostrar uso de items
        System.out.println("\n=== PRUEBA DE ITEMS ===");
        
        // Reducir vida para probar pociones
        guerrero.setVida(50);
        mago.setVida(40);
        
        System.out.println("\nDespués de recibir daño:");
        guerrero.mostrarEstado();
        mago.mostrarEstado();
        
        // Guerrero usa poción
        System.out.println("\n--- Guerrero usa Poción Grande ---");
        guerrero.usarItem(1); // Usar primer item
        guerrero.mostrarEstado();
        
        // Mago usa poción de mana
        System.out.println("\n--- Mago usa Poción de Mana ---");
        mago.setMana(20); // Reducir mana primero
        mago.mostrarEstado();
        mago.usarItem(1); // Usar primer item
        mago.mostrarEstado();
        
        System.out.println("\n=== BATALLA INTERACTIVA ===");
        
        // Batalla interactiva simple
        int turno = 1;
        while (guerrero.estaVivo() && mago.estaVivo() && turno <= 8) {
            System.out.println("\n--- Turno " + turno + " ---");
            
            if (turno % 2 == 1) {
                // Turno del guerrero
                System.out.println("\nTurno de " + guerrero.getNombre());
                mostrarMenuAcciones();
                int accion = obtenerOpcion(1, 4);
                
                ejecutarAccion(guerrero, mago, accion);
            } else {
                // Turno del mago
                System.out.println("\nTurno de " + mago.getNombre());
                mostrarMenuAcciones();
                int accion = obtenerOpcion(1, 4);
                
                ejecutarAccion(mago, guerrero, accion);
            }
            
            // Actualizar efectos temporales
            guerrero.actualizarEfectos();
            mago.actualizarEfectos();
            
            System.out.println("\nEstado después del turno:");
            guerrero.mostrarEstado();
            mago.mostrarEstado();
            
            turno++;
        }
        
        System.out.println("\n=== RESULTADO ===");
        if (guerrero.estaVivo() && !mago.estaVivo()) {
            System.out.println("¡" + guerrero.getNombre() + " gana la batalla!");
        } else if (!guerrero.estaVivo() && mago.estaVivo()) {
            System.out.println("¡" + mago.getNombre() + " gana la batalla!");
        } else if (!guerrero.estaVivo() && !mago.estaVivo()) {
            System.out.println("¡Empate! Ambos han caído.");
        } else {
            System.out.println("La batalla continúa...");
        }
        
        System.out.println("\n=== CONCEPTOS DEMOSTRADOS ===");
        System.out.println("✓ Herencia: Getters y setters heredados automáticamente");
        System.out.println("✓ Polimorfismo: Sobrescritura de métodos (@Override)");
        System.out.println("✓ Encapsulación: Atributos protected y private");
        System.out.println("✓ Sistema de Items: Clases Item con herencia");
        System.out.println("✓ Inventario: Gestión de items por personaje");
        System.out.println("✓ Efectos temporales: Buffs que duran varios turnos");
        
        scanner.close();
    }
    
    private static void mostrarMenuAcciones() {
        System.out.println("\n¿Qué acción deseas realizar?");
        System.out.println("1. Atacar");
        System.out.println("2. Usar item");
        System.out.println("3. Habilidad especial");
        System.out.println("4. Pasar turno");
        System.out.print("Selecciona una opción (1-4): ");
    }
    
    private static int obtenerOpcion(int min, int max) {
        int opcion;
        do {
            try {
                opcion = Integer.parseInt(scanner.nextLine());
                if (opcion < min || opcion > max) {
                    System.out.print("Opción inválida. Selecciona entre " + min + " y " + max + ": ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Por favor ingresa un número válido: ");
                opcion = -1;
            }
        } while (opcion < min || opcion > max);
        
        return opcion;
    }
    
    private static void ejecutarAccion(Personaje atacante, Personaje defensor, int accion) {
        switch (accion) {
            case 1: // Atacar
                atacante.atacar(defensor);
                break;
                
            case 2: // Usar item
                if (atacante.getInventario().tieneItems()) {
                    System.out.println("\nInventario de " + atacante.getNombre() + ":");
                    atacante.getInventario().mostrarInventario();
                    System.out.print("Selecciona el item a usar (número): ");
                    int itemIndex = obtenerOpcion(1, atacante.getInventario().getItems().size());
                    atacante.usarItem(itemIndex);
                } else {
                    System.out.println(atacante.getNombre() + " no tiene items disponibles");
                }
                break;
                
            case 3: // Habilidad especial
                if (atacante instanceof Guerrero) {
                    ((Guerrero) atacante).ataqueEspecial(defensor);
                } else if (atacante instanceof Mago) {
                    ((Mago) atacante).curar();
                }
                break;
                
            case 4: // Pasar turno
                System.out.println(atacante.getNombre() + " pasa su turno");
                break;
        }
    }
}