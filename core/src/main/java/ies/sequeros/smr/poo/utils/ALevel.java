package ies.sequeros.smr.poo.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.viewport.FitViewport;
import ies.sequeros.smr.poo.entities.*;
import ies.sequeros.smr.poo.utils.HeadUpDisplay;
import ies.sequeros.smr.poo.utils.MapEntity;


/**
 * First screen of the application. Displayed after the application is created.
 */
public abstract class ALevel implements Screen, InputProcessor {
    protected final int size = 240;
    protected final int cellSize = 16;
    private Music backgroundMusic;
    protected Sound collisionSound;
    protected Sound hitSound;
    protected TiledMap map;
    protected OrthogonalTiledMapRenderer mapRenderer;
    protected Array<Rectangle> collisionRects = new Array<Rectangle>();
    protected MapEntity me;
    protected FitViewport viewport;
    protected OrthographicCamera camera;

    public ALevel() {
        super();


    }



    protected void configBackgroundSound(String path) {
        backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal(path));
        backgroundMusic.setLooping(true);    // que se repita
        backgroundMusic.setVolume(0.15f);     // volumen 0.0–1.0
        backgroundMusic.play();
         }
    public void playBackgroundMusic() {
        if(this.backgroundMusic != null)
            backgroundMusic.play();
    }
    public void stopBackgroundMusic() {
        if(this.backgroundMusic != null)
            backgroundMusic.stop();
    }
    public void configSimpleSounds(){
        collisionSound = Gdx.audio.newSound(Gdx.files.internal("sounds/collision.mp3"));
        hitSound = Gdx.audio.newSound(Gdx.files.internal("sounds/premio.mp3"));

    }
    protected void loadCollisionRectsFromMap() {
        MapLayer layer = map.getLayers().get("collisions");
        if (layer == null) {
            Gdx.app.log("TMX", "No existe la capa de colisiones llamada 'collisions'");
            return;
        }

        // Necesitamos calcular la altura del mapa en píxeles para transformar coordenadas
        int mapTilesHigh = map.getProperties().get("height", Integer.class);
        int tilePixelHeight = map.getProperties().get("tileheight", Integer.class);
        float mapHeightPixels = mapTilesHigh * tilePixelHeight;

        for (MapObject object : layer.getObjects()) {
            if (object instanceof RectangleMapObject) {
                RectangleMapObject rectObj = (RectangleMapObject) object;
                Rectangle r = rectObj.getRectangle();

                float x = r.x;
                float y = r.y;
                Rectangle worldRect = new Rectangle(x, y, r.width, r.height);
                collisionRects.add(worldRect);
            }
        }
    }



    @Override
    public void show() {
        // Prepare your screen here.
    }

    @Override
    public void render(float delta) {

        // Limpiar pantalla
        Gdx.gl.glClearColor(0f, 0f, 0f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        mapRenderer.setView(camera);
        mapRenderer.render();

    }



    @Override
    public void resize(int width, int height) {
        //camera.setToOrtho(false, width, height);
        // If the window is minimized on a desktop (LWJGL3) platform, width and height are 0, which causes problems.
        // In that case, we don't resize anything, and wait for the window to be a normal size before updating.

        if (width <= 0 || height <= 0) return;
        viewport.update(width, height);
        // Resize your screen here. The parameters represent the new window size.
    }

    @Override
    public void pause() {
        // Invoked when your application is paused.
    }

    @Override
    public void resume() {
        // Invoked when your application is resumed after pause.
    }

    @Override
    public void hide() {
        // This method is called when another screen replaces this one.
    }

    @Override
    public void dispose() {

        this.map.dispose();
        this.mapRenderer.dispose();
        this.backgroundMusic.stop();
        this.backgroundMusic.dispose();
        this.collisionSound.stop();
        this.collisionSound.dispose();
        this.hitSound.stop();
        this.hitSound.dispose();
    }







    @Override
    public boolean keyTyped(char character) {
        return false;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchUp(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchCancelled(int i, int i1, int i2, int i3) {
        return false;
    }

    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer) {
        return false;
    }

    @Override
    public boolean mouseMoved(int screenX, int screenY) {
        return false;
    }

    @Override
    public boolean scrolled(float amountX, float amountY) {
        return false;
    }
}
