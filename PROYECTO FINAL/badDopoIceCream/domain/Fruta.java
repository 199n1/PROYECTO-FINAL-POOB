package domain;

/**
 * Clase abstracta que representa una fruta en el juego
 * Las frutas pueden ser recolectadas por el helado
 */
public abstract class Fruta implements Recolectable {
    
    protected int x;
    protected int y;
    protected boolean activa;
    protected int puntos;
    
    /**
     * Constructor de Fruta
     */
    public Fruta(int x, int y, int puntos) {
        this.x = x;
        this.y = y;
        this.activa = true;
        this.puntos = puntos;
    }
    
    /**
     * Recolecta la fruta
     */
    public void recolectar() {
        activa = false;
    }
    
    /**
     * Verifica si la fruta esta activa
     */
    public boolean isActiva() {
        return activa;
    }
    
    /**
     * Obtiene los puntos que otorga la fruta
     */
    public int getPuntos() {
        return puntos;
    }
    
    /**
     * Metodo abstracto para obtener el tipo de fruta
     */
    public abstract String getTipo();
    
    /**
     * Metodo abstracto para actualizar el comportamiento de la fruta
     */
    public abstract void actualizar();
    
    // Getters y Setters
    
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
    
    public void setX(int x) {
        this.x = x;
    }
    
    public void setY(int y) {
        this.y = y;
    }
    
    public void setActiva(boolean activa) {
        this.activa = activa;
    }
}