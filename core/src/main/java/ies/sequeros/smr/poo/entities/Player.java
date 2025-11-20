package ies.sequeros.smr.poo.entities;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;

public class Player  extends MovableEntity{
    private int points=0;
    private int life=100;
    private boolean dead=false;
    public Player(TextureRegion texture, float x, float y, float width, float height,float speedX, float speedY) {
        super(texture, x, y, width, height, speedX, speedY);


    }
    public void setLife(int life) {
        this.life = life;
    }
    public int getLife() {
        return life;
    }

    /**
     * Un enemigo esta tocando al jugador y le produce un daño
     * @param enemy
     */
    public void enemyAttack(Enemy enemy){
        this.life-= enemy.getAttackPower();
        if(this.life<=0){
            this.dead=true;
        }
    }

    /**
     * añade velocidad o decrementa velocidad en de la dirección y la velocidad en esa dirección
     * @param direction
     */
    public void move(MOVEDIRECTION direction) {
        //this.velocity.setZero(); // reinicia velocidad cada frame
        if(MOVEDIRECTION.LEFT == direction)
        //if ((Input.Keys.LEFT) == keyCode || (Input.Keys.A) == keyCode)
            this.velocity.x = -this.speedX;
        if(MOVEDIRECTION.RIGHT == direction)
        //if (Input.Keys.RIGHT== keyCode || Input.Keys.D== keyCode)
            this.velocity.x = this.speedX;
        if(MOVEDIRECTION.UP == direction)
        //if (Input.Keys.UP== keyCode || Input.Keys.W== keyCode)
            velocity.y = this.speedY;
        if(direction==MOVEDIRECTION.DOWN)
        //if (Input.Keys.DOWN== keyCode || Input.Keys.S== keyCode)
            velocity.y = -this.speedY;
    }
    public void stop(){
        this.velocity.setZero();
    }

    /**
     * Actualiza el estado del jugador
     * @param delta tiempo transcurridos
     * @param elements paredes, casas... que no puede pasar
     * @param mapWidth ancho del mapa para no salirse
     * @param mapHeight alto del mapa para no salirse
     */
    public void update(float delta, Array<Rectangle> elements,float mapWidth, float mapHeight) {
        //handleInput();            // ← aquí "escucha" el teclado cada frame
        move(delta,elements,mapWidth,mapHeight);
    }
    public void addPoints(int points) {
        this.points += points;
    }
    public int getPoints() {
        return points;
    }


}
