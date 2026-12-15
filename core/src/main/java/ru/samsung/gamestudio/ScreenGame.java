package ru.samsung.gamestudio;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.utils.ScreenUtils;

public class ScreenGame implements Screen {

    MyGdxGame myGdxGame;
    Bird bird;

    private int tubeCount = 3;
    private Tube[] tubes;
    private boolean isGameOver;
    private boolean hasStarted;
    private MovingBackground background;
    private PointCounter pointCounter;
    private int gamePoints;
    private final BitmapFont authorFont = new BitmapFont();
    private final BitmapFont yearFont = new BitmapFont();

    ScreenGame(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;
        authorFont.getData().setScale(1.6f);
        authorFont.setColor(Color.ORANGE);
        yearFont.getData().setScale(2f);
        yearFont.setColor(Color.ORANGE);
        bird = new Bird(20, MyGdxGame.SCR_HEIGHT / 2, 10, 250, 200);
        background = new MovingBackground("backgrounds/game_bg.png", "backgrounds/rain_bg.png", "backgrounds/snow_bg.png", 3);
        pointCounter = new PointCounter(MyGdxGame.SCR_WIDTH - 400, MyGdxGame.SCR_HEIGHT - 60);
        initTubes();
    }

    @Override
    public void show() {
        isGameOver = false;
        hasStarted = false;
        gamePoints = 0;
        bird.setY(MyGdxGame.SCR_HEIGHT / 2);
        initTubes();
    }

    @Override
    public void render(float delta) {
        if (isGameOver) {
            myGdxGame.screenRestart.gamePoints = gamePoints;
            myGdxGame.setScreen(myGdxGame.screenRestart);
            return;
        }

        boolean tapped = Gdx.input.justTouched();
        if (!hasStarted && tapped) {
            hasStarted = true;
            bird.onClick();
        } else if (hasStarted && !isGameOver && tapped) {
            bird.onClick();
        }

        if (!isGameOver) {
            if (hasStarted) {
                background.move();
                bird.fly();
                if (!bird.isInField()) {
                    isGameOver = true;
                }

                for (Tube tube : tubes) {
                    tube.move();
                    if (tube.isHit(bird)) {
                        isGameOver = true;
                    } else if (tube.needAddPoint(bird)) {
                        gamePoints++;
                        tube.setPointReceived();
                    }
                }
            }
        }

        ScreenUtils.clear(0, 0, 0, 1f);
        background.setWeather(myGdxGame.weatherSelector.getIndex());

        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);

        myGdxGame.batch.begin();
        background.draw(myGdxGame.batch);
        bird.setWeather(myGdxGame.weatherSelector.getIndex());
        bird.draw(myGdxGame.batch);

        for (Tube tube : tubes) {
            tube.draw(myGdxGame.batch);
        }
        pointCounter.draw(myGdxGame.batch, gamePoints);
        yearFont.draw(myGdxGame.batch, "Weather: " + myGdxGame.weatherSelector.getName(), 20, MyGdxGame.SCR_HEIGHT - 25);
        authorFont.draw(myGdxGame.batch, "made by Conya08umy", 18, 28);

        myGdxGame.batch.end();
        myGdxGame.weatherSelector.drawEffects(myGdxGame.camera, delta);
    }

    @Override
    public void resize(int width, int height) {
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
    }

    @Override
    public void dispose() {
        bird.dispose();
        background.dispose();
        pointCounter.dispose();
        authorFont.dispose();
        yearFont.dispose();

        for (Tube tube : tubes) {
            tube.dispose();
        }
    }

    private void initTubes() {
        if (tubes != null) {
            for (Tube tube : tubes) tube.dispose();
        }
        tubes = new Tube[tubeCount];

        for (int i = 0; i < tubeCount; i++) {
            tubes[i] = new Tube(tubeCount, i);
        }
    }
}
