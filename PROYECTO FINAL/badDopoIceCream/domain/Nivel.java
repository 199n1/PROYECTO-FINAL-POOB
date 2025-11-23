package domain;

import java.util.ArrayList;

/**
 * Clase que representa un nivel del juego
 * Contiene el mapa, frutas, enemigos y objetivos
 */
public class Nivel {
    
    private Mapa mapa;
    private ArrayList<Fruta> frutas;
    private ArrayList<Enemigo> enemigos;
    private int objetivoFrutas;
    private int tiempoLimite;
    private int numeroNivel;
    
    /**
     * Constructor de Nivel
     */
    public Nivel(int numeroNivel) throws GameException {
        this.numeroNivel = numeroNivel;
        this.frutas = new ArrayList<Fruta>();
        this.enemigos = new ArrayList<Enemigo>();
        
        if (numeroNivel == 1) {
            inicializarNivel1();
        } else {
            throw GameException.errorInicializacion("Nivel " + numeroNivel + " no implementado");
        }
    }
    
    /**
     * Inicializa el nivel 1
     */
    private void inicializarNivel1() throws GameException {
        mapa = new Mapa(15, 15);
        objetivoFrutas = 16;
        tiempoLimite = 180;
        
        colocarFrutasNivel1();
        colocarEnemigosNivel1();
    }
    
    /**
     * Coloca las frutas del nivel 1 (8 uvas y 8 bananos)
     */
    private void colocarFrutasNivel1() {
        // Colocar 8 uvas en posiciones estrategicas
        frutas.add(new Uvas(1, 1));
        frutas.add(new Uvas(13, 1));
        frutas.add(new Uvas(1, 13));
        frutas.add(new Uvas(13, 13));
        frutas.add(new Uvas(4, 4));
        frutas.add(new Uvas(10, 4));
        frutas.add(new Uvas(4, 10));
        frutas.add(new Uvas(10, 10));
        
        // Colocar 8 bananos en posiciones estrategicas
        frutas.add(new Banano(7, 2));
        frutas.add(new Banano(2, 7));
        frutas.add(new Banano(12, 7));
        frutas.add(new Banano(7, 12));
        frutas.add(new Banano(6, 4));
        frutas.add(new Banano(8, 4));
        frutas.add(new Banano(6, 10));
        frutas.add(new Banano(8, 10));
    }
    
    /**
     * Coloca los enemigos del nivel 1 (2 trolls)
     */
    private void colocarEnemigosNivel1() {
        enemigos.add(new Troll(2, 2, mapa));
        enemigos.add(new Troll(12, 12, mapa));
    }
    
    /**
     * Actualiza el nivel (actualiza enemigos y frutas)
     */
    public void actualizar() {
        for (Enemigo enemigo : enemigos) {
            if (enemigo.isActivo()) {
                enemigo.actualizar();
            }
        }
        
        for (Fruta fruta : frutas) {
            if (fruta.isActiva()) {
                fruta.actualizar();
            }
        }
    }
    
    /**
     * Verifica colision entre helado y frutas
     */
    public Fruta verificarColisionFrutas(Helado helado) {
        for (Fruta fruta : frutas) {
            if (fruta.isActiva() && 
                fruta.getX() == helado.getX() && 
                fruta.getY() == helado.getY()) {
                return fruta;
            }
        }
        return null;
    }
    
    /**
     * Verifica colision entre helado y enemigos
     */
    public boolean verificarColisionEnemigos(Helado helado) {
        for (Enemigo enemigo : enemigos) {
            if (enemigo.isActivo() && enemigo.colisionaConHelado(helado)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Cuenta las frutas activas restantes
     */
    public int contarFrutasActivas() {
        int contador = 0;
        for (Fruta fruta : frutas) {
            if (fruta.isActiva()) {
                contador++;
            }
        }
        return contador;
    }
    
    /**
     * Verifica si el nivel esta completado
     */
    public boolean nivelCompletado() {
        return contarFrutasActivas() == 0;
    }
    
    // Getters
    
    public Mapa getMapa() {
        return mapa;
    }
    
    public ArrayList<Fruta> getFrutas() {
        return frutas;
    }
    
    public ArrayList<Enemigo> getEnemigos() {
        return enemigos;
    }
    
    public int getObjetivoFrutas() {
        return objetivoFrutas;
    }
    
    public int getTiempoLimite() {
        return tiempoLimite;
    }
    
    public int getNumeroNivel() {
        return numeroNivel;
    }
}