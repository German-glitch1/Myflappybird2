package ru.samsung.gamestudio;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

public class PointCounter {
    private final int x, y;
    private final BitmapFont font = new BitmapFont();

    public PointCounter(int x, int y) {
        this.x = x;
        this.y = y;
        font.getData().setScale(5f);
        font.setColor(Color.ORANGE);
    }

    public void draw(Batch batch, int score) { font.draw(batch, "Score: " + score, x, y); }
    public void dispose() { font.dispose(); }
}
