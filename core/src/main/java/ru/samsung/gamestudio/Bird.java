package ru.samsung.gamestudio;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class Bird {

    private int x, y;
    private int width, height;

    private int speed;
    private int jumpHeight;
    private final int maxHeightOfJump = 200;
    private boolean jump;

    private int frameCounter;
    private Texture[] framesArray;
    private final Texture[] weatherSkins;
    private int weather;

    public Bird(int x, int y, int speed, int width, int height) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.width = width;
        this.height = height;
        frameCounter = 0;

        framesArray = new Texture[]{
                new Texture("birdTiles/bird0.png"),
                new Texture("birdTiles/bird1.png"),
                new Texture("birdTiles/bird2.png"),
                new Texture("birdTiles/bird1.png"),
        };
        weatherSkins = new Texture[]{
                new Texture("birdTiles/skin_clear_cap.png"),
                new Texture("birdTiles/skin_rain_umbrella.png"),
                new Texture("birdTiles/skin_snow_hat.png")
        };
    }

    public void onClick() {
        jump = true;
        jumpHeight = maxHeightOfJump + y;
    }

    public void fly() {
        if (y >= jumpHeight) {
            jump = false;
        }

        if (jump) {
            y += speed;
        } else {
            y -= speed;
        }
    }

    public void draw(Batch batch) {
        int frameMultiplier = 10;

        batch.draw(framesArray[frameCounter / frameMultiplier], x, y, width, height);
        batch.draw(weatherSkins[weather], x, y, width, height);

        frameCounter++;
        if (frameCounter == framesArray.length * frameMultiplier) {
            frameCounter = 0;
        }
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public void setWeather(int weather) {
        this.weather = Math.max(0, Math.min(weather, weatherSkins.length - 1));
    }
    public void setY(int y) {
        this.y = y;
        jump = false;
        jumpHeight = y;
    }

    public boolean isInField() {
        return !(y + height < 0 || y > MyGdxGame.SCR_HEIGHT);
    }

    public void dispose() {
        for (Texture texture : framesArray) {
            texture.dispose();
        }
        for (Texture skin : weatherSkins) {
            skin.dispose();
        }
    }
}
