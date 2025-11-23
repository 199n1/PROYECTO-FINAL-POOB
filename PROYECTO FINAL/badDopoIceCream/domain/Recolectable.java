package domain;

/**
 * Interface para objetos que pueden ser recolectados
 */
public interface Recolectable {
    
    /**
     * Recolecta el objeto
     */
    void recolectar();
    
    /**
     * Verifica si el objeto esta activo (puede ser recolectado)
     */
    boolean isActiva();
    
    /**
     * Obtiene los puntos que otorga al ser recolectado
     */
    int getPuntos();
}