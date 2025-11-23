package domain;

/**
 * Clase que representa un bloque de hielo en el juego
 * Los bloques pueden ser creados y destruidos por el helado
 */
public class BloqueHielo implements Destructible {
    
    private int x;
    private int y;
    private boolean activo;
    private boolean permanente;
    
    /**
     * Constructor para bloques normales
     */
    public BloqueHielo(int x, int y) {
        this.x = x;
        this.y = y;
        this.activo = true;
        this.permanente = false;
    }
    
    /**
     * Constructor para bloques permanentes o temporales
     */
    public BloqueHielo(int x, int y, boolean permanente) {
        this.x = x;
        this.y = y;
        this.activo = true;
        this.permanente = permanente;
    }
    
    /**
     * Destruye el bloque si no es permanente
     */
    public void destruir() {
        if (!permanente) {
            activo = false;
        }
    }
    
    /**
     * Verifica si el bloque esta activo
     */
    public boolean isActivo() {
        return activo;
    }
    
    /**
     * Reactiva el bloque
     */
    public void activar() {
        activo = true;
    }
    
    /**
     * Verifica si el bloque es permanente
     */
    public boolean isPermanente() {
        return permanente;
    }
    
    /**
     * Establece si el bloque es permanente
     */
    public void setPermanente(boolean permanente) {
        this.permanente = permanente;
    }
    
    /**
     * Obtiene la posicion X
     */
    public int getX() {
        return x;
    }
    
    /**
     * Obtiene la posicion Y
     */
    public int getY() {
        return y;
    }
    
    /**
     * Establece la posicion X
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Establece la posicion Y
     */
    public void setY(int y) {
        this.y = y;
    }
}