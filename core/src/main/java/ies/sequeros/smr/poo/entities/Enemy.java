package ies.sequeros.smr.poo.entities;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

public class Enemy extends MovableEntity{
    protected  DIRECTION direction;
    private int attackPower=1;

    public Enemy(TextureRegion texture, float x, float y, float width, float height, float speedX, float speedY, DIRECTION direction) {
        super(texture, x, y, width, height, speedX, speedY);
        this.direction = direction;

        this.velocity= new Vector2(speedX,speedY);
    }

    public void update(float delta, AEntity e, Array<Rectangle> elements, float mapWidth, float mapHeight) {
        move(delta,elements,mapWidth,mapHeight);
    }

    protected void move(float delta, Array<Rectangle> elements, float mapWidth, float mapHeight) {
        float oldX = this.position.x;
        this.position.x += velocity.x * delta;
        this.updatePosition();
        Rectangle collision=this.getFirstCollisionWithRectagles(elements);
        if (collision!=null || this.position.x < 0 || this.position.x + this.size.x > mapWidth) { //if (collides(collisionLayer) || x < 0 || x + width > mapWidth) {
            this.position.x = oldX;
            velocity.x =  -velocity.x;
            this.updatePosition();//bounds.setPosition(x, y);
        }

        float oldY = this.position.y;
        this.position.y += this.velocity.y * delta;
        this.updatePosition();

        collision=this.getFirstCollisionWithRectagles(elements);
        if ( collision!=null || this.position.y < 0 || this.position.y + this.size.y > mapHeight) {
            this.position.y = oldY;
            this.velocity.y =-this.velocity.y;
            this.updatePosition();

        }



    }
    public void setAttackPower(final int power){
        this.attackPower=power;
    }
    public int getAttackPower(){
        return this.attackPower;
    }


}
