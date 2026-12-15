package ru.samsung.gamestudio;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;

public class TextButton {
    private final BitmapFont font = new BitmapFont();
    private final String text;
    private final Texture texture = new Texture("button_bg.png");
    private final int x, y, width, height;

    public TextButton(int x, int y, String text) {
        this(x, y, textureWidth(), textureHeight(), text);
    }

    public TextButton(int x, int y, int width, int height, String text) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.text = text;
        font.getData().setScale(2.2f);
        font.setColor(Color.ORANGE);
    }

    private static int textureWidth() { return 458; }
    private static int textureHeight() { return 149; }

    public boolean isHit(int touchX, int touchY) {
        return touchX >= x && touchX <= x + width
                && touchY >= y && touchY <= y + height;
    }

    public void draw(Batch batch) {
        batch.draw(texture, x, y, width, height);
        GlyphLayout layout = new GlyphLayout(font, text);
        font.draw(batch, text, x + (width - layout.width) / 2f,
                y + (height + layout.height) / 2f);
    }

    public void dispose() { texture.dispose(); font.dispose(); }
}
