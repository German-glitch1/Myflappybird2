package ru.samsung.gamestudio;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

public class ScreenMenu implements Screen {
    private final MyGdxGame game;
    private final MovingBackground background;
    private final TextButton playButton;
    private final TextButton previousWeatherButton;
    private final TextButton nextWeatherButton;
    private final BitmapFont titleFont = new BitmapFont();
    private final BitmapFont authorFont = new BitmapFont();

    public ScreenMenu(MyGdxGame game) {
        this.game = game;
        background = new MovingBackground("backgrounds/game_bg.png", "backgrounds/rain_bg.png", "backgrounds/snow_bg.png", 0);
        playButton = new TextButton(440, 260, 400, 125, "Play");
        previousWeatherButton = new TextButton(400, 430, 100, 80, "<");
        nextWeatherButton = new TextButton(780, 430, 100, 80, ">");
        titleFont.getData().setScale(6f);
        titleFont.setColor(Color.ORANGE);
        authorFont.getData().setScale(1.6f);
        authorFont.setColor(Color.ORANGE);
    }

    @Override public void show() { }

    @Override
    public void render(float delta) {
        if (Gdx.input.justTouched()) {
            Vector3 touch = game.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));
            int x = (int) touch.x, y = (int) touch.y;
            if (playButton.isHit(x, y)) game.setScreen(game.screenGame);
            else if (previousWeatherButton.isHit(x, y)) game.weatherSelector.previous();
            else if (nextWeatherButton.isHit(x, y)) game.weatherSelector.next();
        }

        ScreenUtils.clear(0, 0, 0, 1);
        background.setWeather(game.weatherSelector.getIndex());
        game.camera.update();
        game.batch.setProjectionMatrix(game.camera.combined);
        game.batch.begin();
        background.draw(game.batch);
        titleFont.draw(game.batch, "Flappy Bird", 350, 610);
        previousWeatherButton.draw(game.batch);
        nextWeatherButton.draw(game.batch);
        game.weatherSelector.drawLabel(game.batch, MyGdxGame.SCR_WIDTH / 2f, 485);
        playButton.draw(game.batch);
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
        playButton.dispose();
        previousWeatherButton.dispose();
        nextWeatherButton.dispose();
        titleFont.dispose();
        authorFont.dispose();
    }
}
