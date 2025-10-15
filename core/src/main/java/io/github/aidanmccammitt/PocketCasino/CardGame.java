package io.github.aidanmccammitt.PocketCasino;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class CardGame extends Game {
    public SpriteBatch batch;
    public AssetManager assets;

    @Override public void create() {
        batch = new SpriteBatch();
        assets = new AssetManager();
        setScreen(new PlayScreen(this));
    }

    @Override public void dispose() {
        super.dispose();
        assets.dispose();
        batch.dispose();
    }
}
