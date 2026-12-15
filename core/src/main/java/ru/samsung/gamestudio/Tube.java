package ru.samsung.gamestudio;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import java.util.Random;

public class Tube {

    private Texture textureUpperTube;
    private Texture textureDownTube;

    private Random random;

    private int x;
    private int gapY;
    private int distanceBetweenTubes;
    private boolean pointReceived;

    private int speed = 10;
    private int width = 200;
    private int height = 700;
    private int gapHeight = 400;
    private int padding = 100;

    public Tube(int tubeCount, int tubeIdx) {
        random = new Random();

        gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        distanceBetweenTubes = (SCR_WIDTH + width) / (tubeCount - 1);
        x = distanceBetweenTubes * tubeIdx + SCR_WIDTH;

        textureUpperTube = new Texture("tubes/tube_flipped.png");
        textureDownTube = new Texture("tubes/tube.png");
        pointReceived = false;
    }

    public void draw(Batch batch) {
        batch.draw(textureUpperTube, x, gapY + gapHeight / 2, width, height);
        batch.draw(textureDownTube, x, gapY - gapHeight / 2 - height, width, height);
    }

    public void move() {
        x -= speed;

        if (x < -width) {
            pointReceived = false;
            x = SCR_WIDTH + distanceBetweenTubes;
            gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        }
    }

    public boolean isHit(Bird bird) {
        // Уменьшенный хитбокс: учитываем центральную часть птицы, а не края спрайта.
        int insetX = bird.getWidth() / 5;
        int insetY = bird.getHeight() / 5;
        int hitboxLeft = bird.getX() + insetX;
        int hitboxRight = bird.getX() + bird.getWidth() - insetX;
        int hitboxBottom = bird.getY() + insetY;
        int hitboxTop = bird.getY() + bird.getHeight() - insetY;

        boolean horizontalOverlap = hitboxRight >= x && hitboxLeft <= x + width;
        boolean outsideGap = hitboxBottom <= gapY - gapHeight / 2
                || hitboxTop >= gapY + gapHeight / 2;
        return horizontalOverlap && outsideGap;
    }

    public boolean needAddPoint(Bird bird) {
        return !pointReceived && x + width < bird.getX();
    }

    public void setPointReceived() { pointReceived = true; }

    public void dispose() {
        textureUpperTube.dispose();
        textureDownTube.dispose();
    }
}
