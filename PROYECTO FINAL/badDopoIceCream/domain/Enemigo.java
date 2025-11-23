package domain;

/**
 * Clase abstracta que representa un enemigo en el juego
 * Los enemigos se mueven y pueden eliminar al helado por contacto
 */
public abstract class Enemigo implements Movible {
    
    protected int x;
    protected int y;
    protected Mapa mapa;
    protected boolean activo;
    protected String direccionActual;
    protected int contadorMovimiento;
    
    /**
     * Constructor de Enemigo
     */
    public Enemigo(int x, int y, Mapa mapa) {
        this.x = x;
        this.y = y;
        this.mapa = mapa;
        this.activo = true;
        this.direccionActual = "derecha";
        this.contadorMovimiento = 0;
    }
    
    /**
     * Metodo abstracto para actualizar el comportamiento del enemigo
     */
    public abstract void actualizar();
    
    /**
     * Metodo abstracto para obtener el tipo de enemigo
     */
    public abstract String getTipo();
    
    /**
     * Verifica si el enemigo puede moverse a una posicion
     */
    public boolean puedeMoverse(int nuevoX, int nuevoY) {
        if (!mapa.dentroLimites(nuevoX, nuevoY)) {
            return false;
        }
        
        BloqueHielo bloque = mapa.getBloque(nuevoX, nuevoY);
        if (bloque != null && bloque.isActivo()) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Mueve el enemigo en una direccion
     */
    public void mover(String direccion) {
        int nuevoX = x;
        int nuevoY = y;
        
        if (direccion.equals("arriba")) {
            nuevoY--;
        } else if (direccion.equals("abajo")) {
            nuevoY++;
        } else if (direccion.equals("izquierda")) {
            nuevoX--;
        } else if (direccion.equals("derecha")) {
            nuevoX++;
        }
        
        if (puedeMoverse(nuevoX, nuevoY)) {
            x = nuevoX;
            y = nuevoY;
            direccionActual = direccion;
        }
    }
    
    /**
     * Verifica colision con el helado
     */
    public boolean colisionaConHelado(Helado helado) {
        return this.x == helado.getX() && this.y == helado.getY();
    }
    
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
    
    public boolean isActivo() {
        return activo;
    }
    
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
    public String getDireccionActual() {
        return direccionActual;
    }
}