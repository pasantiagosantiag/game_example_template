package ies.sequeros.smr.poo.entities;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

public class EnemyWithRadar extends Enemy{
    private  float runSpeed;
    private Vector2 originalSpeed;
    private float distanceWithEntity;
    private DIRECTION attackDirection,radarType;

    /**
     *
     * @param texture
     * @param x
     * @param y
     * @param width
     * @param height
     * @param speedX
     * @param speedY
     * @param direction dirección de la patrulla
     * @param runSpeed velocidad cuando detectan al jugador
     */
    public EnemyWithRadar(TextureRegion texture, float x, float y, float width, float height, float speedX, float speedY, DIRECTION direction, float runSpeed) {
        super(texture, x, y, width, height, speedX, speedY, direction);
        this.originalSpeed = new Vector2(speedX,speedY);
        this.runSpeed = runSpeed;
    }

    @Override
    public void update(float delta, AEntity e, Array<Rectangle> elements, float mapWidth, float mapHeight) {
        if(this.radar(e)) {
            this.attack(e);
        }else
            this.patrol();
        move(delta,elements,mapWidth,mapHeight);

    }
    private void patrol(){
        this.velocity.x = this.originalSpeed.x * (this.velocity.x > 0 ? 1 : (this.velocity.x < 0) ? -1 : 0);
        this.velocity.y = this.originalSpeed.y* (this.velocity.y > 0 ? 1 : (this.velocity.y < 0) ? -1 : 0);
    }
    /**
     * cambia la dirección y las velocidades hacia el objetivo
     * @param entity
     */
    private void attack(AEntity entity) {

        if (this.attackDirection == DIRECTION.HORIZONTAL) {

            if (this.position.x < entity.position.x) {
                this.velocity.x = this.runSpeed;
            } else {
                this.velocity.x = -this.runSpeed;
            }
        }
        else if (this.attackDirection == DIRECTION.VERTICAL ) {

            if(this.position.y<entity.position.y){
                this.velocity.y=this.runSpeed;
            }else {
                this.velocity.y = -this.runSpeed;
            }
        }else if(this.attackDirection ==DIRECTION.CIRCLE){
            final Vector2 direccion = new Vector2(entity.position).sub(this.position);
            final float anguloRad = (float) Math.atan2(direccion.y, direccion.x);
            this.velocity.x = (float) Math.cos((double) anguloRad) * this.runSpeed;
            this.velocity.y = (float) Math.sin((double) anguloRad) * this.runSpeed;

        }

    }
    @Override
    public void render(Batch batch) {

        if (!this.visible || this.texture == null) return;
        batch.draw(texture, position.x, position.y, size.x, size.y);
    }

    /**
     * Dibuja el elemento y el alcance del radar
     * @param shapeRenderer
     * @param color
     */
    @Override
    public void debug(ShapeRenderer shapeRenderer, Color color) {
        super.debug(shapeRenderer, color);
        Color c=Color.ORANGE;
        c.a=0.5f;
        shapeRenderer.setColor(c);
        if(this.radarType == DIRECTION.HORIZONTAL) {
            shapeRenderer.rect(this.position.x-this.distanceWithEntity/2,this.position.y,(this.size.x+this.distanceWithEntity),this.size.y);
        }
        if(this.radarType == DIRECTION.VERTICAL) {
            shapeRenderer.rect(this.position.x,this.position.y-this.distanceWithEntity/2,(this.size.x),this.size.y+this.distanceWithEntity);
        }
        if(this.radarType == DIRECTION.CIRCLE) {
            shapeRenderer.circle(this.position.x,this.position.y,this.distanceWithEntity);
        }
    }
    public boolean radar(AEntity entity){

        if(this.radarType == DIRECTION.HORIZONTAL){
            if(this.position.y + this.size.y > entity.position.y &&
                this.position.y < entity.position.y + entity.size.y
                &&
                (Math.abs(this.position.x-entity.position.x)<this.distanceWithEntity)// || this.distanceWithEntity<=0)
            ) {
                return true;
            }
        }
        else if(this.radarType == DIRECTION.VERTICAL) {
            if (this.position.x + this.size.x > entity.position.x &&
                this.position.x < entity.position.x + entity.size.x &&
                (Math.abs(this.position.y - entity.position.y) < this.distanceWithEntity
                    || this.distanceWithEntity <= 0)
            ) {
                return true;
            }
        }else if(this.radarType == DIRECTION.CIRCLE) {
            float dst=this.position.dst(entity.position.x,entity.position.y);
            if(dst<this.distanceWithEntity){
                return true;
            }
        }
        return false;
        }

    public DIRECTION getRadarType() {
        return radarType;
    }

    public void setRadarType(DIRECTION radarType) {
        this.radarType = radarType;
    }

    public float getRunSpeed() {
        return runSpeed;
    }

    public void setRunSpeed(float runSpeed) {
        this.runSpeed = runSpeed;
    }

    public Vector2 getOriginalSpeed() {
        return originalSpeed;
    }

    public void setOriginalSpeed(Vector2 originalSpeed) {
        this.originalSpeed = originalSpeed;
    }



    public float getDistanceWithEntity() {
        return distanceWithEntity;
    }

    public void setDistanceWithEntity(float distanceWithEntity) {
        this.distanceWithEntity = distanceWithEntity;
    }

    public DIRECTION getAttackDirection() {
        return attackDirection;
    }

    public void setAttackDirection(DIRECTION attackDirection) {

        this.attackDirection = attackDirection;
    }
}
