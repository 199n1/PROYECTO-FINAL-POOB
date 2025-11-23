package domain;

/**
 * Clase que representa uvas en el juego
 * Las uvas son frutas estaticas que no se mueven
 */
public class Uvas extends Fruta {
    
    /**
     * Constructor de Uvas
     */
    public Uvas(int x, int y) {
        super(x, y, 100);
    }
    
    /**
     * Obtiene el tipo de fruta
     */
    public String getTipo() {
        return "Uvas";
    }
    
    /**
     * Actualiza el comportamiento de las uvas
     * Las uvas no se mueven, por lo que este metodo no hace nada
     */
    public void actualizar() {
        // Las uvas son estaticas, no requieren actualizacion
    }
}