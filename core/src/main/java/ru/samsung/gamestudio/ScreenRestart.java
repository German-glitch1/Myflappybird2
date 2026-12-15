package ru.samsung.gamestudio;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

public class ScreenRestart implements Screen {
    private final MyGdxGame game;
    private final MovingBackground background;
    private final TextButton restartButton;
    private final PointCounter pointCounter;
    private final TextButton menuButton;
    private final BitmapFont authorFont = new BitmapFont();
    public int gamePoints;

    public ScreenRestart(MyGdxGame game) {
        this.game = game;
        background = new MovingBackground("backgrounds/game_bg.png", "backgrounds/rain_bg.png", "backgrounds/snow_bg.png", 0);
        restartButton = new TextButton(100, 400, "Restart");
        menuButton = new TextButton(100, 280, 300, 100, "Menu");
        pointCounter = new PointCounter(750, 530);
        authorFont.getData().setScale(1.6f);
        authorFont.setColor(Color.ORANGE);
    }

    @Override public void show() { }

    @Override public void render(float delta) {
        if (Gdx.input.justTouched()) {
            Vector3 touch = game.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));
            if (restartButton.isHit((int) touch.x, (int) touch.y)) {
                game.setScreen(game.screenGame);
            } else if (menuButton.isHit((int) touch.x, (int) touch.y)) {
                game.setScreen(game.screenMenu);
            }
        }

        ScreenUtils.clear(0, 0, 0, 1);
        background.setWeather(game.weatherSelector.getIndex());
        game.camera.update();
        game.batch.setProjectionMatrix(game.camera.combined);
        game.batch.begin();
        background.draw(game.batch);
        restartButton.draw(game.batch);
        menuButton.draw(game.batch);
        pointCounter.draw(game.batch, gamePoints);
        game.weatherSelector.drawLabel(game.batch, MyGdxGame.SCR_WIDTH - 250, MyGdxGame.SCR_HEIGHT - 40);
        authorFont.draw(game.batch, "made by Conya08umy", 18, 28);
        game.batch.end();
        game.weatherSelector.drawEffects(game.camera, delta);
    }

    @Override public void resize(int width, int height) { }
    @Override public void pause() { }
    @Override public void resume() { }
    @Override public void hide() { }
    @Override public void dispose() {
        background.dispose();
        restartButton.dispose();
        menuButton.dispose();
        pointCounter.dispose();
        authorFont.dispose();
    }
}
