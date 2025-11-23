package domain;

/**
 * Interface para objetos que pueden ser destruidos
 */
public interface Destructible {
    
    /**
     * Destruye el objeto
     */
    void destruir();
    
    /**
     * Verifica si el objeto esta activo
     */
    boolean isActivo();
    
    /**
     * Reactiva el objeto
     */
    void activar();
}