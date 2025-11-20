package ies.sequeros.smr.poo.utils;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public class BlickMessage {
    private float time;
    private float counter;
    private boolean active=false;
    private boolean blink=true;
    private String message;
    private Vector2 position;
    private Color color;
    private BitmapFont font;
    public BlickMessage(float time, String message, Vector2 position){
        this.time=time;
        this.message=message;
        this.position=position;
        this.color=Color.WHITE;
    }
    public void update(float delta){
        if(this.active){
        this.counter+=delta;
        if(this.counter>=this.time){
            this.blink=!this.blink;
            this.counter=0;
            }
        }
    }
    public void render(float delta, SpriteBatch batch){
        if(this.active && this.blink){
            this.font.draw(batch, this.message, this.position.x,this.position.y); // posición X/Y en píxeles

        }
    }
    public void setFont(BitmapFont font){
        this.font=font;
        this.font.setColor(this.color);

    }
    public void setMessage(String message){
        this.message=message;
    }
    public void switchActive(){
        this.active=!this.active;
    }
    public void enable(){
        this.active=true;
        this.blink=true;
    }
    public void disable(){
        this.active=false;
        this.blink=false;
        this.counter=0.0f;
    }
    public void setPosition(Vector2 position){
        this.position=position;
    }
    public void changeColor(Color color){
        this.color=color;
        if(this.font != null){
            this.font.setColor(this.color);
        }
    }

}
