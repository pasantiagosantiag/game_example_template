package ies.sequeros.smr.poo.entities;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public abstract class AEntity {
    protected  Vector2 position;
    protected  Vector2 size;
    protected  TextureRegion texture;
    protected  Rectangle bounds;
    protected  boolean visible=true;
    public AEntity(TextureRegion texture, float x, float y, float width, float height) {
        this.texture = texture;
        this.position = new Vector2(x, y);
        this.size = new Vector2(width, height);
        this.bounds = new Rectangle(x, y, width, height);
    }



    /** Dibuja la entidad */
    public void render(Batch batch) {
        if (!visible || texture == null) return;
        batch.draw(texture, position.x, position.y, size.x, size.y);
    }


    // --- Getters / Setters útiles ---
    public Rectangle getBounds() { return bounds; }
    public Vector2 getPosition() { return position; }
    public Vector2 getSize() { return size; }

    public void setPosition(float x, float y) {
        position.set(x, y);
        bounds.setPosition(x, y);
    }

    public void setSize(float width, float height) {
        size.set(width, height);
        bounds.setSize(width, height);
    }

    /**
     * Permite pintar el objeto, se le pasa el color
     * @param shapeRenderer
     * @param color
     */
    public void debug(ShapeRenderer shapeRenderer,Color color) {
        color.a=0.5f;
        shapeRenderer.setColor(color);

       // shapeRenderer.setColor(0, 0, 1f, 0.5f);
        shapeRenderer.rect(this.position.x, this.position.y,this.size.x,this.size.y);//position.x, this.position.y, this.size.x, this.position.y);
    }
    public boolean isVisible() { return visible; }
    public void setVisible(boolean visible) { this.visible = visible; }
}
