package ies.sequeros.smr.poo.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.math.Vector2;

public class HeadUpDisplay {

    private int score;
    private Texture pixel;
    private int life = 100;
    private BitmapFont font;
    private Vector2 position;
    private BlickMessage  blickMessage;
    public HeadUpDisplay(String fontPath) {
        score = 0;
        this.blickMessage= new BlickMessage(1,"",new Vector2(75,150));
        this.loadFont(fontPath);
        Pixmap map = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        map.setColor(Color.WHITE);
        map.fill();
        pixel = new Texture(map);
        map.dispose();
     }
    private void loadFont(String fontPath){
        FreeTypeFontGenerator generator =
            new FreeTypeFontGenerator(Gdx.files.internal(fontPath));//"fonts/myfont.ttf"));

        FreeTypeFontGenerator.FreeTypeFontParameter parameter =
            new FreeTypeFontGenerator.FreeTypeFontParameter();

        parameter.size = 6;         // tamaño en píxeles
        parameter.color = Color.WHITE;
        parameter.borderWidth = 2;   // opcional
        parameter.borderColor = Color.BLACK;
        parameter.shadowOffsetX = 2; // opcional
        parameter.shadowOffsetY = 2;

        this.font = generator.generateFont(parameter); // crea la font
        parameter =
            new FreeTypeFontGenerator.FreeTypeFontParameter();

        parameter.size = 14;         // tamaño en píxeles
        parameter.color = Color.RED;
        parameter.borderWidth = 2;   // opcional
        parameter.borderColor = Color.BLACK;
        parameter.shadowOffsetX = 2; // opcional
        parameter.shadowOffsetY = 2;
        this.blickMessage.setFont( generator.generateFont(parameter));
        generator.dispose();
    }
    private void drawLifeBar(final SpriteBatch batch, float x, float y, float width, float height) {
        // Tamaño de cada “bloque”
        int blockSize = 4;

        // Fondo
        batch.setColor(Color.BLACK);
        batch.draw(pixel, x - 2, y - 2, width + 4, height + 4);

        int blocks = (int)(width / blockSize);

        for (int i = 0; i < blocks; i++) {

            float t = (float) i / (float) blocks;
            Color col = new Color(Color.RED).lerp(Color.GREEN, t);

            // Bloques activos según la vida
            float filledBlocks = (life * blocks)/100;
            if (i > filledBlocks) break; // cortar la barra

            batch.setColor(col);
            batch.draw(pixel, x + i * blockSize, y, blockSize, height);
        }

        batch.setColor(Color.WHITE);
    }
    public void setPosition(final Vector2 position) {
        this.position = position;
    }
    public void setScore(final int score) {
        this.score = score;
    }
    public void addScore(final int points) {
        score += points;
    }

    public void render(float delta,SpriteBatch batch) {
        this.font.draw(batch, "Score: " + score, this.position.x,this.position.y); // posición X/Y en píxeles
        this.drawLifeBar(batch, this.position.x+80, this.position.y-200 , 50, 5);
        this.blickMessage.update(delta);
        this.blickMessage.render(delta,batch);
    }
    public void showMessage(String message){
        this.blickMessage.setMessage(message);

        this.blickMessage.enable();
    }
    public void hideMessage(){
        this.blickMessage.disable();
    }
    public void changeColorMessage(final Color c){
        this.blickMessage.changeColor(c);
    }
    public void changePositionMessage(final Vector2 position){
        this.blickMessage.setPosition(position);
    }

    public void setLife(final int life){
        this.life=life;
    }
    public void dispose() {
        this.font.dispose();
        this.pixel.dispose();
    }
}
