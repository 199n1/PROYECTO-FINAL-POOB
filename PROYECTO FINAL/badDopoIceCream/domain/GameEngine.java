package domain;

/**
 * Motor del juego que maneja toda la logica principal
 * Coordina el helado, nivel, colisiones y estados del juego
 */
public class GameEngine {
    
    private Helado helado;
    private Nivel nivel;
    private String modalidad;
    private int puntaje;
    private int frutasRecolectadas;
    private boolean nivelCompletado;
    private boolean gameOver;
    
    /**
     * Constructor del GameEngine
     */
    public GameEngine(String modalidad, String colorHelado) throws GameException {
        this.modalidad = modalidad;
        this.puntaje = 0;
        this.frutasRecolectadas = 0;
        this.nivelCompletado = false;
        this.gameOver = false;
        
        inicializarJuego(colorHelado);
    }
    
    /**
     * Inicializa el juego creando el nivel y el helado
     */
    private void inicializarJuego(String colorHelado) throws GameException {
        try {
            nivel = new Nivel(1);
            
            int xInicial = 7;
            int yInicial = 7;
            
            helado = new Helado(xInicial, yInicial, nivel.getMapa(), colorHelado);
            
        } catch (GameException e) {
            throw e;
        }
    }
    
    /**
     * Actualiza el estado del juego en cada frame
     */
    public void actualizar() {
        if (gameOver || nivelCompletado) {
            return;
        }
        
        nivel.actualizar();
        
        verificarColisiones();
        
        if (nivel.nivelCompletado()) {
            nivelCompletado = true;
        }
    }
    
    /**
     * Verifica todas las colisiones del juego
     */
    private void verificarColisiones() {
        Fruta frutaColisionada = nivel.verificarColisionFrutas(helado);
        if (frutaColisionada != null) {
            frutaColisionada.recolectar();
            puntaje += frutaColisionada.getPuntos();
            frutasRecolectadas++;
        }
        
        if (nivel.verificarColisionEnemigos(helado)) {
            helado.morir();
            gameOver = true;
        }
    }
    
    /**
     * Mueve el helado en una direccion
     */
    public void moverHelado(String direccion) {
        if (!gameOver && !nivelCompletado && helado.isVivo()) {
            helado.mover(direccion);
        }
    }
    
    /**
     * Ejecuta la accion de bloque (crear o romper)
     */
    public void accionBloque() {
        if (!gameOver && !nivelCompletado && helado.isVivo()) {
            int bloqueX = helado.getX();
            int bloqueY = helado.getY();
            String direccion = helado.getDireccionActual();
            
            if (direccion.equals("arriba")) {
                bloqueY--;
            } else if (direccion.equals("abajo")) {
                bloqueY++;
            } else if (direccion.equals("izquierda")) {
                bloqueX--;
            } else if (direccion.equals("derecha")) {
                bloqueX++;
            }
            
            if (nivel.getMapa().dentroLimites(bloqueX, bloqueY)) {
                BloqueHielo bloque = nivel.getMapa().getBloque(bloqueX, bloqueY);
                
                if (bloque != null && bloque.isActivo()) {
                    helado.romperBloques();
                } else {
                    helado.crearBloque();
                }
            }
        }
    }
    
    // Getters
    
    public Helado getHelado() {
        return helado;
    }
    
    public Nivel getNivel() {
        return nivel;
    }
    
    public int getPuntaje() {
        return puntaje;
    }
    
    public int getFrutasRecolectadas() {
        return frutasRecolectadas;
    }
    
    public boolean isNivelCompletado() {
        return nivelCompletado;
    }
    
    public boolean isGameOver() {
        return gameOver;
    }
    
    public String getModalidad() {
        return modalidad;
    }
}