package presentation;

import domain.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

/**
 * Canvas donde se dibuja y actualiza el juego
 */
public class CanvasJuego extends JPanel implements KeyListener {
    
    private GameEngine gameEngine;
    private HUD hud;
    private Timer timer;
    private Timer timerTiempo;
    private String modalidad;
    private String colorHelado;
    private int tiempoSegundos;
    
    private static final int TILE_SIZE = 40;
    
    // HashMap para almacenar las imagenes cargadas
    private HashMap<String, Image> sprites;
    
    /**
     * Constructor del canvas
     */
    public CanvasJuego(String modalidad, String colorHelado, HUD hud) {
        System.out.println("=== CREANDO CANVAS JUEGO ===");
        System.out.println("Modalidad: " + modalidad);
        System.out.println("Color: " + colorHelado);
        
        this.modalidad = modalidad;
        this.colorHelado = colorHelado;
        this.hud = hud;
        this.tiempoSegundos = 180;
        this.sprites = new HashMap<String, Image>();
        
        cargarSprites();
        configurarPanel();
        inicializarJuego();
        iniciarTimers();
        
        System.out.println("=== CANVAS CREADO ===");
    }
    
    /**
     * Carga todas las imagenes del juego
     */
    private void cargarSprites() {
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        
        // Intentar cargar cada sprite
        sprites.put("helado_vainilla", toolkit.getImage("resources/sprites/helado_vainilla.png"));
        sprites.put("helado_chocolate", toolkit.getImage("resources/sprites/helado_chocolate.png"));
        sprites.put("troll", toolkit.getImage("resources/sprites/troll.png"));
        sprites.put("uvas", toolkit.getImage("resources/sprites/uvas.png"));
        sprites.put("banano", toolkit.getImage("resources/sprites/banano.png"));
        sprites.put("bloque_hielo", toolkit.getImage("resources/sprites/bloque_hielo.png"));
        sprites.put("iglu", toolkit.getImage("resources/sprites/iglu.png"));
    }
    
    /**
     * Configura las propiedades del panel
     */
    private void configurarPanel() {
        setBackground(new Color(230, 240, 255));
        setPreferredSize(new Dimension(600, 600));
        setMinimumSize(new Dimension(600, 600));
        setFocusable(true);
        addKeyListener(this);
    }
    
    /**
     * Inicializa el motor del juego
     */
    private void inicializarJuego() {
        try {
            System.out.println("Inicializando GameEngine...");
            System.out.println("Modalidad: " + modalidad);
            System.out.println("Color Helado: " + colorHelado);
            
            gameEngine = new GameEngine(modalidad, colorHelado);
            
            System.out.println("GameEngine creado exitosamente");
            System.out.println("Helado en posicion: " + gameEngine.getHelado().getX() + ", " + gameEngine.getHelado().getY());
            System.out.println("Frutas en nivel: " + gameEngine.getNivel().getFrutas().size());
            System.out.println("Enemigos en nivel: " + gameEngine.getNivel().getEnemigos().size());
            
        } catch (GameException e) {
            System.out.println("ERROR DE GAMEEXCEPTION: " + e.getMessage());
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Error al inicializar el juego: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            System.out.println("ERROR GENERAL: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Inicia los timers del juego
     */
    private void iniciarTimers() {
        // Timer para actualizar y redibujar el juego (60 FPS)
        timer = new Timer(16, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (gameEngine != null) {
                    gameEngine.actualizar();
                    actualizarHUD();
                    repaint();
                    verificarEstadoJuego();
                }
            }
        });
        timer.start();
        
        // Timer para el tiempo del nivel (cada segundo)
        timerTiempo = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                tiempoSegundos--;
                hud.actualizarTiempo(tiempoSegundos);
                
                if (tiempoSegundos <= 0) {
                    timerTiempo.stop();
                    timer.stop();
                    mostrarGameOver("Se acabo el tiempo!");
                }
            }
        });
        timerTiempo.start();
    }
    
    /**
     * Actualiza la informacion del HUD
     */
    private void actualizarHUD() {
        hud.actualizarFrutas(gameEngine.getFrutasRecolectadas());
        hud.actualizarPuntaje(gameEngine.getPuntaje());
    }
    
    /**
     * Verifica el estado del juego
     */
    private void verificarEstadoJuego() {
        if (gameEngine.isNivelCompletado()) {
            timer.stop();
            timerTiempo.stop();
            mostrarVictoria();
        } else if (gameEngine.isGameOver()) {
            timer.stop();
            timerTiempo.stop();
            mostrarGameOver("El enemigo te atrapo!");
        }
    }
    
    /**
     * Muestra mensaje de victoria
     */
    private void mostrarVictoria() {
        int opcion = JOptionPane.showConfirmDialog(this,
            "Nivel completado!\nPuntaje: " + gameEngine.getPuntaje() + 
            "\nDeseas volver al menu?",
            "Victoria", JOptionPane.YES_NO_OPTION);
        
        if (opcion == JOptionPane.YES_OPTION) {
            volverAlMenu();
        }
    }
    
    /**
     * Muestra mensaje de game over
     */
    private void mostrarGameOver(String mensaje) {
        int opcion = JOptionPane.showConfirmDialog(this,
            mensaje + "\nDeseas reintentar?",
            "Game Over", JOptionPane.YES_NO_OPTION);
        
        if (opcion == JOptionPane.YES_OPTION) {
            reiniciarNivel();
        } else {
            volverAlMenu();
        }
    }
    
    /**
     * Reinicia el nivel actual
     */
    private void reiniciarNivel() {
        tiempoSegundos = 180;
        inicializarJuego();
        hud.actualizarFrutas(0);
        hud.actualizarPuntaje(0);
        hud.actualizarTiempo(tiempoSegundos);
        timer.start();
        timerTiempo.start();
    }
    
    /**
     * Vuelve al menu principal
     */
    private void volverAlMenu() {
        timer.stop();
        timerTiempo.stop();
        Window ventana = SwingUtilities.getWindowAncestor(this);
        ventana.dispose();
        
        MenuPrincipal menu = new MenuPrincipal();
        menu.setVisible(true);
    }
    
    /**
     * Dibuja todos los elementos del juego
     */
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        System.out.println("paintComponent llamado");
        
        if (gameEngine == null) {
            g.setColor(Color.RED);
            g.drawString("GameEngine es NULL", 250, 300);
            System.out.println("ERROR: GameEngine es null");
            return;
        }
        
        if (gameEngine.getNivel() == null) {
            g.setColor(Color.RED);
            g.drawString("Nivel es NULL", 250, 300);
            System.out.println("ERROR: Nivel es null");
            return;
        }
        
        Nivel nivel = gameEngine.getNivel();
        Mapa mapa = nivel.getMapa();
        
        if (mapa == null) {
            g.setColor(Color.RED);
            g.drawString("Mapa es NULL", 250, 300);
            System.out.println("ERROR: Mapa es null");
            return;
        }
        
        System.out.println("Dibujando elementos del juego...");
        
        dibujarBloques(g, mapa);
        dibujarIglu(g);
        dibujarFrutas(g, nivel);
        dibujarEnemigos(g, nivel);
        dibujarHelado(g, gameEngine.getHelado());
        
        System.out.println("Dibujado completado");
    }
    
    /**
     * Dibuja los bloques de hielo
     */
    private void dibujarBloques(Graphics g, Mapa mapa) {
        BloqueHielo[][] bloques = mapa.getBloques();
        Image imgBloque = sprites.get("bloque_hielo");
        
        for (int i = 0; i < bloques.length; i++) {
            for (int j = 0; j < bloques[i].length; j++) {
                if (bloques[i][j] != null && bloques[i][j].isActivo()) {
                    int x = j * TILE_SIZE;
                    int y = i * TILE_SIZE;
                    
                    if (imgBloque != null) {
                        g.drawImage(imgBloque, x, y, TILE_SIZE, TILE_SIZE, this);
                    } else {
                        // Dibujo simple si no hay imagen
                        g.setColor(new Color(150, 220, 255));
                        g.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                        g.setColor(new Color(100, 180, 230));
                        g.drawRect(x, y, TILE_SIZE, TILE_SIZE);
                        g.drawLine(x + 5, y + 5, x + TILE_SIZE - 5, y + TILE_SIZE - 5);
                        g.drawLine(x + TILE_SIZE - 5, y + 5, x + 5, y + TILE_SIZE - 5);
                    }
                }
            }
        }
    }
    
    /**
     * Dibuja el iglu en el centro
     */
    private void dibujarIglu(Graphics g) {
        int centroX = 7 * TILE_SIZE;
        int centroY = 7 * TILE_SIZE;
        int tamanio = TILE_SIZE * 2;
        
        Image imgIglu = sprites.get("iglu");
        
        if (imgIglu != null) {
            g.drawImage(imgIglu, centroX - TILE_SIZE / 2, centroY - TILE_SIZE / 2, 
                       tamanio, tamanio, this);
        } else {
            // Dibujo simple si no hay imagen
            int radio = TILE_SIZE * 2;
            centroX = centroX + TILE_SIZE / 2;
            centroY = centroY + TILE_SIZE / 2;
            
            g.setColor(new Color(180, 220, 240));
            g.fillOval(centroX - radio, centroY - radio, radio * 2, radio * 2);
            g.setColor(new Color(100, 150, 200));
            g.drawOval(centroX - radio, centroY - radio, radio * 2, radio * 2);
            g.setColor(new Color(80, 120, 160));
            g.fillArc(centroX - 20, centroY + 20, 40, 40, 0, 180);
        }
    }
    
    /**
     * Dibuja las frutas
     */
    private void dibujarFrutas(Graphics g, Nivel nivel) {
        for (int i = 0; i < nivel.getFrutas().size(); i++) {
            Fruta fruta = nivel.getFrutas().get(i);
            
            if (fruta.isActiva()) {
                int x = fruta.getX() * TILE_SIZE;
                int y = fruta.getY() * TILE_SIZE;
                
                Image imgFruta = null;
                if (fruta instanceof Uvas) {
                    imgFruta = sprites.get("uvas");
                } else if (fruta instanceof Banano) {
                    imgFruta = sprites.get("banano");
                }
                
                if (imgFruta != null) {
                    g.drawImage(imgFruta, x, y, TILE_SIZE, TILE_SIZE, this);
                } else {
                    // Dibujo simple si no hay imagen
                    dibujarFrutaSimple(g, fruta, x, y);
                }
            }
        }
    }
    
    /**
     * Dibuja una fruta de forma simple sin imagen
     */
    private void dibujarFrutaSimple(Graphics g, Fruta fruta, int x, int y) {
        int tam = TILE_SIZE / 2;
        int offsetX = TILE_SIZE / 4;
        int offsetY = TILE_SIZE / 4;
        
        if (fruta instanceof Uvas) {
            g.setColor(new Color(128, 0, 128));
            g.fillOval(x + offsetX, y + offsetY, tam, tam);
            g.fillOval(x + offsetX + 5, y + offsetY - 5, tam - 10, tam - 10);
            g.fillOval(x + offsetX + 10, y + offsetY + 5, tam - 10, tam - 10);
        } else if (fruta instanceof Banano) {
            g.setColor(Color.YELLOW);
            int[] xPoints = new int[4];
            int[] yPoints = new int[4];
            xPoints[0] = x + offsetX;
            xPoints[1] = x + offsetX + tam;
            xPoints[2] = x + offsetX + tam - 5;
            xPoints[3] = x + offsetX + 5;
            yPoints[0] = y + offsetY + tam / 2;
            yPoints[1] = y + offsetY + tam / 2;
            yPoints[2] = y + offsetY + 5;
            yPoints[3] = y + offsetY;
            g.fillPolygon(xPoints, yPoints, 4);
        }
    }
    
    /**
     * Dibuja los enemigos
     */
    private void dibujarEnemigos(Graphics g, Nivel nivel) {
        for (int i = 0; i < nivel.getEnemigos().size(); i++) {
            Enemigo enemigo = nivel.getEnemigos().get(i);
            
            if (enemigo.isActivo()) {
                int x = enemigo.getX() * TILE_SIZE;
                int y = enemigo.getY() * TILE_SIZE;
                
                Image imgEnemigo = null;
                if (enemigo instanceof Troll) {
                    imgEnemigo = sprites.get("troll");
                }
                
                if (imgEnemigo != null) {
                    g.drawImage(imgEnemigo, x, y, TILE_SIZE, TILE_SIZE, this);
                } else {
                    // Dibujo simple si no hay imagen
                    dibujarEnemigoSimple(g, enemigo, x, y);
                }
            }
        }
    }
    
    /**
     * Dibuja un enemigo de forma simple sin imagen
     */
    private void dibujarEnemigoSimple(Graphics g, Enemigo enemigo, int x, int y) {
        if (enemigo instanceof Troll) {
            g.setColor(new Color(100, 150, 50));
            g.fillRect(x + 5, y + 10, TILE_SIZE - 10, TILE_SIZE - 10);
            
            g.setColor(new Color(200, 100, 100));
            g.fillOval(x + 10, y + 5, TILE_SIZE - 20, TILE_SIZE - 25);
            
            g.setColor(Color.WHITE);
            g.fillOval(x + 12, y + 8, 6, 6);
            g.fillOval(x + TILE_SIZE - 18, y + 8, 6, 6);
            g.setColor(Color.BLACK);
            g.fillOval(x + 14, y + 10, 3, 3);
            g.fillOval(x + TILE_SIZE - 16, y + 10, 3, 3);
        }
    }
    
    /**
     * Dibuja el helado
     */
    private void dibujarHelado(Graphics g, Helado helado) {
        if (helado == null) {
            System.out.println("ERROR: Helado es null");
            return;
        }
        
        int x = helado.getX() * TILE_SIZE;
        int y = helado.getY() * TILE_SIZE;
        
        System.out.println("Dibujando helado en pixel: " + x + ", " + y);
        
        Image imgHelado = null;
        String sabor = helado.getSabor();
        
        if (sabor.equals("Vainilla")) {
            imgHelado = sprites.get("helado_vainilla");
        } else if (sabor.equals("Chocolate")) {
            imgHelado = sprites.get("helado_chocolate");
        }
        
        if (imgHelado != null) {
            g.drawImage(imgHelado, x, y, TILE_SIZE, TILE_SIZE, this);
            System.out.println("Dibujando con imagen");
        } else {
            System.out.println("Dibujando con forma simple");
            dibujarHeladoSimple(g, helado, x, y);
        }
    }
    
    /**
     * Dibuja el helado de forma simple sin imagen
     */
    private void dibujarHeladoSimple(Graphics g, Helado helado, int x, int y) {
        Color colorBola = obtenerColorHelado(helado);
        
        // Cono
        int[] xPoints = new int[3];
        int[] yPoints = new int[3];
        xPoints[0] = x + TILE_SIZE / 2;
        xPoints[1] = x + 10;
        xPoints[2] = x + TILE_SIZE - 10;
        yPoints[0] = y + TILE_SIZE - 5;
        yPoints[1] = y + TILE_SIZE / 2;
        yPoints[2] = y + TILE_SIZE / 2;
        
        g.setColor(new Color(210, 180, 140));
        g.fillPolygon(xPoints, yPoints, 3);
        g.setColor(new Color(160, 130, 90));
        g.drawPolygon(xPoints, yPoints, 3);
        
        // Bola de helado
        int radioBola = TILE_SIZE / 3;
        g.setColor(colorBola);
        g.fillOval(x + TILE_SIZE / 2 - radioBola, y + 5, radioBola * 2, radioBola * 2);
        g.setColor(colorBola.darker());
        g.drawOval(x + TILE_SIZE / 2 - radioBola, y + 5, radioBola * 2, radioBola * 2);
        
        // Ojos
        g.setColor(Color.BLACK);
        g.fillOval(x + TILE_SIZE / 2 - 6, y + 12, 4, 4);
        g.fillOval(x + TILE_SIZE / 2 + 2, y + 12, 4, 4);
        
        // Boca
        g.drawArc(x + TILE_SIZE / 2 - 5, y + 15, 10, 6, 0, -180);
    }
    
    /**
     * Obtiene el color del helado segun su sabor
     */
    private Color obtenerColorHelado(Helado helado) {
        String sabor = helado.getSabor();
        
        if (sabor.equals("Vainilla")) {
            return new Color(255, 250, 240);
        } else if (sabor.equals("Chocolate")) {
            return new Color(139, 69, 19);
        } else if (sabor.equals("Fresa")) {
            return new Color(255, 182, 193);
        }
        return Color.WHITE;
    }
    
    // Implementacion de KeyListener
    
    public void keyPressed(KeyEvent e) {
        if (gameEngine != null && !gameEngine.isNivelCompletado() && !gameEngine.isGameOver()) {
            int codigo = e.getKeyCode();
            
            if (codigo == KeyEvent.VK_UP || codigo == KeyEvent.VK_W) {
                gameEngine.moverHelado("arriba");
            } else if (codigo == KeyEvent.VK_DOWN || codigo == KeyEvent.VK_S) {
                gameEngine.moverHelado("abajo");
            } else if (codigo == KeyEvent.VK_LEFT || codigo == KeyEvent.VK_A) {
                gameEngine.moverHelado("izquierda");
            } else if (codigo == KeyEvent.VK_RIGHT || codigo == KeyEvent.VK_D) {
                gameEngine.moverHelado("derecha");
            } else if (codigo == KeyEvent.VK_SPACE) {
                gameEngine.accionBloque();
            } else if (codigo == KeyEvent.VK_P || codigo == KeyEvent.VK_ESCAPE) {
                pausarJuego();
            }
        }
    }
    
    public void keyReleased(KeyEvent e) {
    }
    
    public void keyTyped(KeyEvent e) {
    }
    
    /**
     * Pausa o reanuda el juego
     */
    private void pausarJuego() {
        if (timer.isRunning()) {
            timer.stop();
            timerTiempo.stop();
            JOptionPane.showMessageDialog(this, "Juego pausado\nPresiona OK para continuar");
            timer.start();
            timerTiempo.start();
        }
    }
}