package ru.samsung.gamestudio;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

/** Две соседние копии изображения создают бесконечно движущийся фон. */
public class MovingBackground {
    private final Texture[] textures;
    private int weather;
    private int firstX = 0;
    private int secondX = MyGdxGame.SCR_WIDTH;
    private final int speed;

    public MovingBackground(String clearPath, String rainPath, String snowPath, int speed) {
        textures = new Texture[]{
                new Texture(clearPath),
                new Texture(rainPath),
                new Texture(snowPath)
        };
        this.speed = speed;
    }

    public void setWeather(int weather) {
        this.weather = Math.max(0, Math.min(weather, textures.length - 1));
    }

    public void move() {
        firstX -= speed;
        secondX -= speed;
        if (firstX <= -MyGdxGame.SCR_WIDTH) firstX = MyGdxGame.SCR_WIDTH;
        if (secondX <= -MyGdxGame.SCR_WIDTH) secondX = MyGdxGame.SCR_WIDTH;
    }

    public void draw(Batch batch) {
        batch.draw(textures[weather], firstX, 0, MyGdxGame.SCR_WIDTH + 2, MyGdxGame.SCR_HEIGHT);
        batch.draw(textures[weather], secondX, 0, MyGdxGame.SCR_WIDTH + 2, MyGdxGame.SCR_HEIGHT);
    }

    public void dispose() { for (Texture texture : textures) texture.dispose(); }
}
