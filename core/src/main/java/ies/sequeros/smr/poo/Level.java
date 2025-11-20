package ies.sequeros.smr.poo;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.FitViewport;
import ies.sequeros.smr.poo.entities.*;
import ies.sequeros.smr.poo.utils.ALevel;
import ies.sequeros.smr.poo.utils.GameState;
import ies.sequeros.smr.poo.utils.HeadUpDisplay;
import ies.sequeros.smr.poo.utils.MapEntity;


public class Level extends ALevel implements Screen, InputProcessor {

    private GameState gameState;
    private SpriteBatch batch;
    private boolean debug = false;
    private boolean gameOver = false;
    Vector2 gameDimension = new Vector2(this.size, this.size);
    private ShapeRenderer shapeRenderer;
    private HeadUpDisplay hud;
    private Player player;
    private Reward r1, r2, r3;
    private EnemyWithRadar e1, e2;

    public Level(String path) {
        this.gameState = GameState.NO_INIT;
        this.configScreen(path);

        this.changeState(GameState.NO_INIT);

    }
    public void createElements(){
        //CREAR UN CLASE ESTÁTICA QUE DEVUELVA LA REGIÓN CON LOS DIFERENTES ENEMIGOS
        player = new Player(this.me.getRegion("p1"), 0, this.size - this.cellSize, cellSize, cellSize, 150, 150);
        r1 = new Reward(this.me.getRegion("o1"), 12 * cellSize, 10 * cellSize, cellSize, cellSize, 150);
        r2 = new Reward(this.me.getRegion("o2"), 10 * cellSize, 5 * cellSize, cellSize, cellSize, 100);
        r3 = new Reward(this.me.getRegion("o2"), cellSize, cellSize, cellSize, cellSize, 100);
        e1 = new EnemyWithRadar(this.me.getRegion("e1"), 120, 120, cellSize, cellSize, 10f, 0f, DIRECTION.HORIZONTAL, 200f);

        this.e1.setDistanceWithEntity(50.0f);
        this.e1.setAttackDirection(DIRECTION.HORIZONTAL);
        this.e1.setRadarType(DIRECTION.HORIZONTAL);
        this.e2 = new EnemyWithRadar(me.getRegion("e2"), 5 * cellSize, 160, cellSize, cellSize, 0f, 50f, DIRECTION.VERTICAL, 75f);
        this.e2.setDistanceWithEntity(50f);
        this.e2.setAttackDirection(DIRECTION.CIRCLE);
        this.e2.setRadarType(DIRECTION.CIRCLE);
    }
    public void reset(){
        this.player.setLife(100);
        this.player.setPosition(0, this.size - this.cellSize);
        r1 = new Reward(this.me.getRegion("o1"), 12 * cellSize, 10 * cellSize, cellSize, cellSize, 150);
        r2 = new Reward(this.me.getRegion("o2"), 10 * cellSize, 5 * cellSize, cellSize, cellSize, 100);
        r3 = new Reward(this.me.getRegion("o2"), cellSize, cellSize, cellSize, cellSize, 100);
        this.stopBackgroundMusic();

    }
    private void changeState(GameState gameState) {
        this.gameState = gameState;
        switch (this.gameState) {
            case NO_INIT:
                this.hud.changePositionMessage(new Vector2(5.0F, 150.0F));
                this.hud.showMessage("PRESS S TO START GAME");
                break;
            case PLAYING:
                this.hud.hideMessage();
                this.configBackgroundSound("./sounds/fondo.mp3");
                this.configSimpleSounds();
                break;
            case LOSE:

                //TODO COLOCAR EL CÓDIGO QUE SE EJECUTA AL PERDER
                //MOSTRAR EL MENSAJE, CAMBIANDO LA POSICIÓN DEL TEXTO
                //PARAR LA MÚSICA
                //INICIAR LA NUEVA CANCIÓN.
                break;
            case WIN:
                //TODO COLOCAR EL CÓDIGO QUE SE EJECUTA AL GANAR
                //MOSTRAR EL MENSAJE, CAMBIANDO LA POSICIÓN DEL TEXTO
                //PARAR LA MÚSICA
                //INICIAR LA NUEVA CANCIÓN.
                break;
        }
    }

    public final void paintEntities() {
        // TODO AÑADIR AQUÍ EL CÓDIGO PARA PINTAR LOS DIFERENTES ELEMENTOS
    }

    @Override
    public void render(final float delta) {
        //pinta el mapa
        super.render(delta);
        this.batch.setProjectionMatrix(this.camera.combined);
        this.batch.begin();
        switch (this.gameState) {
            case NO_INIT:
                break;
            case PLAYING:
                //actualizar el juego
                this.update(delta);
                //dibujar todos los elementos del juego que no forman parte del mapa:jugador, enemigos y premios
                this.paintEntities();
                //modo depuracion
                if (this.debug) {
                    this.debug();
                }
                break;
            case WIN:
                break;
            case LOSE:
                break;
        }
        //dibujar el head-up display (puntuaciones, vida...), mensajes
        this.hud.render(delta, this.batch);
        this.batch.end();
    }

    private void debug() {
        Gdx.gl.glEnable(GL20.GL_BLEND);
        Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
        int y = 0, x = 0;
        int rows = this.size / this.cellSize;
        int columns = this.size / this.cellSize;
        this.shapeRenderer.setProjectionMatrix(this.camera.combined);
        this.shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        this.shapeRenderer.setColor(Color.WHITE);
        //pinta en modo depuración las casas y resto de elementos
        //contra los que se puede colisionar
        for (final Rectangle r : this.collisionRects) {
            this.shapeRenderer.rect(r.x, r.y, r.width, r.height);
        }


        this.shapeRenderer.setColor(0.0f, 1.0f, 0.0f, 1.0f);
        // Dibujar líneas horizontales
        for (int i = 0; i < this.size / this.cellSize; i++) {
            y = i * this.cellSize;
            this.shapeRenderer.line(0.0f, (float) y, (float) (columns * this.cellSize), y);
        }
        // TODO AÑADIR AQUÍ EL CÓDIGO NECESARIO PARA DEPURAR LOS DIFERENTES
        //OBJETOS
        // Dibujar líneas verticales
        for (int i = 0; i < this.size / this.cellSize; i++) {
            x = i * this.cellSize;
            this.shapeRenderer.line(x, 0f, (float) x, (float) (rows * cellSize));
        }

        this.shapeRenderer.end();
        Gdx.gl.glDisable(GL20.GL_BLEND);
    }


    private void update(float delta) {
        //ACTUALIZAR EL JUGADOR
        //TODO ACTUALIZAR LOS ENEMIGOS

        this.evalCollisionWintRewards();
        this.evalCollsionsWithEnemiges();
        this.evalGame();


    }

    public void evalCollisionWintRewards() {
        //TODO evaluar la colisión con los premios
        //actualizar la vida y el HUD
    }

    /**
     * mira si existe colision entre el jugador y los enemigos y descuenta la vida
     */
    private void evalCollsionsWithEnemiges() {
       //TODO evaluar la colisión con los enemigos
        //actualizar la vida y el HUD
    }

    /**
     * evalua las condiciones del juego
     * si se ha quedado sin vida pasa al estado de lose
     * si se han obtenido todos los premios pasa al estado de ganar
     */
    private void evalGame() {
       //TODO evaluar si se ha ganado, o si se ha perdido
    }

    /**
     * analiza las pulsaciones al pulsar una tecla
     * recibe un entero que se puede comparar con Input.Keys....
     *
     * @param keycode
     * @return
     */
    @Override
    public final boolean keyDown(int keycode) {

        if (Input.Keys.I == keycode) {
            this.debug = !this.debug;

            return true;
        }
        if (Input.Keys.S == keycode && this.gameState == GameState.NO_INIT) {
            this.changeState(GameState.PLAYING);
        }
        //si ha termindo el juego y se pulsa alguna tecla vuelve al inicio
        if(this.gameState == GameState.LOSE || this.gameState==GameState.WIN){
            this.changeState(GameState.NO_INIT);
            this.reset();
        }
        //INSERTAR EL CÓDIGO NECESARIO PARA MOVER AL JUGADOR


        return false;
    }

    /**
     * Se ejecuta cuando se suelta una tecla
     *
     * @param keycode
     * @return
     */
    @Override
    public boolean keyUp(int keycode) {
        //TODO AÑADIR CÓDIGO PARA PARAR AL JUGADOR
        return false;
    }

    @Override
    public void dispose() {
        super.dispose();
        this.batch.dispose();

        this.shapeRenderer.dispose();

    }

    private void configScreen(String path) {
        this.batch = new SpriteBatch();
        this.hud = new HeadUpDisplay("fonts/Minecraft.ttf");
        this.hud.setPosition(new Vector2(this.gameDimension.x / 2 - 20, this.gameDimension.y - 20));
        // Cámara
        this.camera = new OrthographicCamera();
        this.viewport = new FitViewport(this.gameDimension.x, this.gameDimension.y);
        this.viewport.apply();
        this.camera.setToOrtho(false, this.gameDimension.x, this.gameDimension.y); // ancho/alto del mundo visible
        // Mapa
        this.map = new TmxMapLoader().load(path);
        this.mapRenderer = new OrthogonalTiledMapRenderer(this.map);
        this.me = MapEntity.getInstance();
        this.me.load(map, "entities");
        this.loadCollisionRectsFromMap();
        Gdx.input.setInputProcessor(this);
        this.shapeRenderer = new ShapeRenderer();

    }


}
