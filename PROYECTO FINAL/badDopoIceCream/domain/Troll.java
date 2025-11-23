package domain;

/**
 * Clase que representa un Troll
 * El Troll se mueve en patron fijo y no rompe bloques
 */
public class Troll extends Enemigo {
    
    private String[] patronMovimiento;
    private int indicePatron;
    
    /**
     * Constructor de Troll
     */
    public Troll(int x, int y, Mapa mapa) {
        super(x, y, mapa);
        patronMovimiento = new String[8];
        patronMovimiento[0] = "derecha";
        patronMovimiento[1] = "derecha";
        patronMovimiento[2] = "abajo";
        patronMovimiento[3] = "abajo";
        patronMovimiento[4] = "izquierda";
        patronMovimiento[5] = "izquierda";
        patronMovimiento[6] = "arriba";
        patronMovimiento[7] = "arriba";
        indicePatron = 0;
    }
    
    /**
     * Obtiene el tipo de enemigo
     */
    public String getTipo() {
        return "Troll";
    }
    
    /**
     * Actualiza el comportamiento del Troll
     * Se mueve siguiendo un patron fijo
     */
    public void actualizar() {
        contadorMovimiento++;
        
        if (contadorMovimiento >= 30) {
            contadorMovimiento = 0;
            
            String direccion = patronMovimiento[indicePatron];
            mover(direccion);
            
            indicePatron++;
            if (indicePatron >= patronMovimiento.length) {
                indicePatron = 0;
            }
        }
    }
}