package ies.sequeros.smr.poo.entities;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class Reward extends AEntity {
    private final int points;
    public Reward(TextureRegion texture, float x, float y, float width, float height, int points) {
        super(texture, x, y, width, height);
        this.points = points;
    }
    public int getPoints() {
        return points;
    }
}
