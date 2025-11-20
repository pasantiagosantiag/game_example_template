package ies.sequeros.smr.poo.entities;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import java.util.List;

public class MovableEntity extends AEntity {

    protected Vector2 velocity = new Vector2();
    protected float speedX, speedY;
    public MovableEntity(TextureRegion texture, float x, float y, float width, float height,float speedX, float speedY) {
        super(texture, x, y, width, height);
        this.velocity.set(0,0);
        this.speedX = speedX;
        this.speedY = speedY;

    }

    public void setVelocity(float vx, float vy) {
        this.velocity.set(vx, vy);

    }

    protected void move(float delta, Array<Rectangle> elements, float mapWidth, float mapHeight) {
        float oldX = this.position.x;
        this.position.x += velocity.x * delta;
        this.updatePosition();

        Rectangle collision=this.getFirstCollisionWithRectagles(elements);
       if (collision!=null || this.position.x < 0 || this.position.x + this.size.x > mapWidth) { //if (collides(collisionLayer) || x < 0 || x + width > mapWidth) {
            this.position.x = oldX;
            velocity.x = 0;
            this.updatePosition();//bounds.setPosition(x, y);
        }

        float oldY = this.position.y;
        this.position.y += velocity.y * delta;
        this.updatePosition();

       collision=this.getFirstCollisionWithRectagles(elements);
        if ( collision!=null || this.position.y < 0 || this.position.y + this.size.y > mapHeight) {
            this.position.y = oldY;
            velocity.y = 0;
            this.updatePosition();

        }



    }

    protected void updatePosition() {
        this.bounds.setPosition(this.position);

    }



    public void stop() {
        this.velocity.setZero();

    }


    /**
     * Detecta si esta entidad colisiona con otra entidad
     * sin modificar posiciones.
     */
    public boolean collidesWith(AEntity other) {
        return bounds.overlaps(other.getBounds());
    }

    public AEntity getFirstCollisionWithEntities(List<? extends AEntity> others) {
        for (AEntity e : others) {
            if (e == this || !e.visible) continue;
            if (collidesWith(e)) {
                return e;
            }
        }
        return null;
    }
    /**
     * Detecta si esta entidad colisiona con un rectángulo (por ejemplo, un muro o trigger del mapa).
     */
    public boolean collidesWith(Rectangle rect) {
        return bounds.overlaps(rect);
    }
    public Rectangle getFirstCollisionWithRectagles(Array<Rectangle> others) {
        for (Rectangle e : others) {
            if (e == this.bounds ) continue;
            if (collidesWith(e)) {
                return e;
            }
        }
        return null;
    }
}
