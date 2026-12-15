package ru.samsung.gamestudio;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;

/** Выбор погоды и лёгкие визуальные эффекты для дождя и снега. */
public class WeatherSelector {
    private final String[] names = {"Clear", "Rain", "Snow"};
    private final BitmapFont font = new BitmapFont();
    private final ShapeRenderer shapes = new ShapeRenderer();
    private int selected;
    private float elapsed;

    public WeatherSelector() {
        font.getData().setScale(3f);
        font.setColor(Color.ORANGE);
    }

    public void previous() { selected = (selected + names.length - 1) % names.length; }
    public void next() { selected = (selected + 1) % names.length; }
    public String getName() { return names[selected]; }
    public int getIndex() { return selected; }

    public void drawLabel(Batch batch, float centerX, float y) {
        String label = "Weather: " + getName();
        GlyphLayout layout = new GlyphLayout(font, label);
        font.draw(batch, label, centerX - layout.width / 2f, y);
    }

    public void drawEffects(OrthographicCamera camera, float delta) {
        elapsed += Math.min(delta, 0.05f);
        if (selected == 0) return;
        shapes.setProjectionMatrix(camera.combined);
        if (selected == 1) {
            shapes.begin(ShapeRenderer.ShapeType.Line);
            shapes.setColor(0.72f, 0.86f, 1f, 0.7f);
            for (int i = 0; i < 90; i++) {
                float x = (i * 157f + elapsed * (260f + (i % 4) * 35f)) % MyGdxGame.SCR_WIDTH;
                float y = (i * 83f - elapsed * (430f + (i % 5) * 30f)) % MyGdxGame.SCR_HEIGHT;
                if (y < 0) y += MyGdxGame.SCR_HEIGHT;
                shapes.line(x, y, x - 7, y - 18);
            }
            shapes.end();
        } else {
            shapes.begin(ShapeRenderer.ShapeType.Filled);
            shapes.setColor(1f, 1f, 1f, 0.85f);
            for (int i = 0; i < 65; i++) {
                float x = (i * 197f + (float) Math.sin(elapsed + i) * 18f) % MyGdxGame.SCR_WIDTH;
                float y = (i * 109f - elapsed * (65f + (i % 4) * 12f)) % MyGdxGame.SCR_HEIGHT;
                if (y < 0) y += MyGdxGame.SCR_HEIGHT;
                shapes.circle(x, y, 2f + (i % 3));
            }
            shapes.end();
        }
    }

    public void dispose() { font.dispose(); shapes.dispose(); }
}
