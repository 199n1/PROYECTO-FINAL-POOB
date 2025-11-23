package domain;

/**
 * Interface para entidades que pueden moverse en el juego
 */
public interface Movible {
    
    /**
     * Mueve la entidad en una direccion especifica
     * @param direccion la direccion del movimiento (arriba, abajo, izquierda, derecha)
     */
    void mover(String direccion);
    
    /**
     * Verifica si la entidad puede moverse a una posicion
     * @param x coordenada x destino
     * @param y coordenada y destino
     * @return true si puede moverse, false en caso contrario
     */
    boolean puedeMoverse(int x, int y);
    
    /**
     * Obtiene la posicion X actual
     */
    int getX();
    
    /**
     * Obtiene la posicion Y actual
     */
    int getY();
}