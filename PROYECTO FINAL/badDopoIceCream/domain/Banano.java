package domain;

/**
 * Clase que representa un banano en el juego
 * Los bananos son frutas estaticas que no se mueven
 */
public class Banano extends Fruta {
    
    /**
     * Constructor de Banano
     */
    public Banano(int x, int y) {
        super(x, y, 150);
    }
    
    /**
     * Obtiene el tipo de fruta
     */
    public String getTipo() {
        return "Banano";
    }
    
    /**
     * Actualiza el comportamiento del banano
     * Los bananos son estaticos, por lo que este metodo no hace nada
     */
    public void actualizar() {
        // Los bananos son estaticos, no requieren actualizacion
    }
}