package domain;

/**
 * Clase que representa un helado en el juego
 * Los helados pueden moverse y crear/destruir bloques de hielo
 */
public class Helado implements Movible {
    
    private int x;
    private int y;
    private String direccionActual;
    private Mapa mapa;
    private boolean vivo;
    private String sabor;
    private String color;
    
    /**
     * Constructor de Helado
     */
    public Helado(int x, int y, Mapa mapa, String sabor) {
        this.x = x;
        this.y = y;
        this.mapa = mapa;
        this.sabor = sabor;
        this.direccionActual = "arriba";
        this.vivo = true;
        
        // Asignar color segun sabor
        if (sabor.equals("Vainilla")) {
            this.color = "Blanco";
        } else if (sabor.equals("Chocolate")) {
            this.color = "Cafe";
        } else if (sabor.equals("Fresa")) {
            this.color = "Rosa";
        } else {
            this.color = "Blanco";
        }
    }
    
    /**
     * Mueve el helado en una direccion
     */
    public void mover(String direccion) {
        this.direccionActual = direccion;
        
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
        }
    }
    
    /**
     * Verifica si el helado puede moverse a una posicion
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
     * Crea un bloque de hielo en la direccion actual
     */
    public void crearBloque() {
        int bloqueX = x;
        int bloqueY = y;
        
        if (direccionActual.equals("arriba")) {
            bloqueY--;
        } else if (direccionActual.equals("abajo")) {
            bloqueY++;
        } else if (direccionActual.equals("izquierda")) {
            bloqueX--;
        } else if (direccionActual.equals("derecha")) {
            bloqueX++;
        }
        
        if (mapa.dentroLimites(bloqueX, bloqueY)) {
            BloqueHielo bloqueExistente = mapa.getBloque(bloqueX, bloqueY);
            if (bloqueExistente == null || !bloqueExistente.isActivo()) {
                mapa.setBloque(bloqueX, bloqueY, new BloqueHielo(bloqueX, bloqueY));
            }
        }
    }
    
    /**
     * Rompe bloques en efecto domino en la direccion actual
     */
    public void romperBloques() {
        int bloqueX = x;
        int bloqueY = y;
        
        int deltaX = 0;
        int deltaY = 0;
        
        if (direccionActual.equals("arriba")) {
            deltaY = -1;
        } else if (direccionActual.equals("abajo")) {
            deltaY = 1;
        } else if (direccionActual.equals("izquierda")) {
            deltaX = -1;
        } else if (direccionActual.equals("derecha")) {
            deltaX = 1;
        }
        
        bloqueX += deltaX;
        bloqueY += deltaY;
        
        while (mapa.dentroLimites(bloqueX, bloqueY)) {
            BloqueHielo bloque = mapa.getBloque(bloqueX, bloqueY);
            if (bloque != null && bloque.isActivo() && !bloque.isPermanente()) {
                bloque.destruir();
                bloqueX += deltaX;
                bloqueY += deltaY;
            } else {
                break;
            }
        }
    }
    
    /**
     * Obtiene el color del helado
     */
    public String getColor() {
        return color;
    }
    
    /**
     * Obtiene el sabor del helado
     */
    public String getSabor() {
        return sabor;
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
    
    public String getDireccionActual() {
        return direccionActual;
    }
    
    public boolean isVivo() {
        return vivo;
    }
    
    public void morir() {
        this.vivo = false;
    }
}