package io.github.aidanmccammitt.PocketCasino;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

import java.util.ArrayList;
import java.util.List;

public class PlayScreen extends ScreenAdapter {
    private final CardGame game;

    // Stable world size (match desktop window 1280x720)
    private static final float WORLD_W = 1280f, WORLD_H = 720f;

    private OrthographicCamera cam;
    private FitViewport viewport;
    private BitmapFont font;

    private Deck deck;
    private final List<Card> playerHand = new ArrayList<>(5);
    private final List<Card> dealerHand = new ArrayList<>(5);
    private boolean revealDealer = false;

    // layout vars
    private float margin = 36f, cardW, cardH, offsetX;

    public PlayScreen(CardGame game) { this.game = game; }

    @Override public void show() {
        CardAssets.queueLoad(game.assets);
        game.assets.finishLoading();

        cam = new OrthographicCamera();
        viewport = new FitViewport(WORLD_W, WORLD_H, cam);

        font = new BitmapFont();
        font.getData().setScale(1.25f);

        // deal two each (inline)
        playerHand.clear(); dealerHand.clear();
        deck = new Deck();
        dealerHand.add(deck.draw());
        playerHand.add(deck.draw());
        dealerHand.add(deck.draw());
        playerHand.add(deck.draw());

        // compute layout (inline)
        Texture sample = CardAssets.back(game.assets);
        float aspect = sample.getWidth() / (float) sample.getHeight();
        float availableH = WORLD_H - margin * 3f;   // top + middle gap + bottom
        cardH = Math.min(availableH / 2f, 260f);
        cardW = cardH * aspect;
        offsetX = cardW * 0.35f;

        // input (inline re-deal + reveal)
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override public boolean keyDown(int keycode) {
                if (keycode == Input.Keys.SPACE) {
                    playerHand.clear(); dealerHand.clear();
                    deck = new Deck(); revealDealer = false;
                    dealerHand.add(deck.draw());
                    playerHand.add(deck.draw());
                    dealerHand.add(deck.draw());
                    playerHand.add(deck.draw());
                    return true;
                }
                if (keycode == Input.Keys.R) { revealDealer = !revealDealer; return true; }
                return false;
            }
            @Override public boolean touchDown(int x, int y, int p, int b) {
                playerHand.clear(); dealerHand.clear();
                deck = new Deck(); revealDealer = false;
                dealerHand.add(deck.draw());
                playerHand.add(deck.draw());
                dealerHand.add(deck.draw());
                playerHand.add(deck.draw());
                return true;
            }
        });
    }

    @Override public void render(float delta) {
        ScreenUtils.clear(0.12f, 0.12f, 0.14f, 1f);
        viewport.apply(true);
        game.batch.setProjectionMatrix(cam.combined);
        game.batch.begin();

        // Dealer label
        float dealerLabelY = WORLD_H - margin * 0.8f;
        font.draw(game.batch, "Dealer", margin, dealerLabelY);

        // Draw dealer hand centered (inline)
        float dealerHandW = cardW + Math.max(0, dealerHand.size() - 1) * offsetX;
        float dealerX = (WORLD_W - dealerHandW) / 2f;
        float dealerY = dealerLabelY - 24f - cardH;
        for (int i = 0; i < dealerHand.size(); i++) {
            Texture tex = (!revealDealer && i == 0)
                ? CardAssets.back(game.assets)
                : CardAssets.get(game.assets, dealerHand.get(i));
            game.batch.draw(tex, dealerX + i * offsetX, dealerY, cardW, cardH);
        }

        // Player label
        float playerLabelY = margin + cardH + 24f;
        font.draw(game.batch, "Player", margin, playerLabelY);

        // Draw player hand centered (inline)
        float playerHandW = cardW + Math.max(0, playerHand.size() - 1) * offsetX;
        float playerX = (WORLD_W - playerHandW) / 2f;
        float playerY = margin;
        for (int i = 0; i < playerHand.size(); i++) {
            Texture tex = CardAssets.get(game.assets, playerHand.get(i));
            game.batch.draw(tex, playerX + i * offsetX, playerY, cardW, cardH);
        }

        // Instructions (top-right)
        font.draw(game.batch, "SPACE: re-deal    R: reveal/hide dealer hole",
            WORLD_W - margin - 560f, WORLD_H - margin * 0.8f);

        game.batch.end();
    }

    @Override public void resize(int width, int height) {
        viewport.update(width, height, true);

        // recompute layout (inline)
        Texture sample = CardAssets.back(game.assets);
        float aspect = sample.getWidth() / (float) sample.getHeight();
        float availableH = WORLD_H - margin * 3f;
        cardH = Math.min(availableH / 2f, 260f);
        cardW = cardH * aspect;
        offsetX = cardW * 0.35f;
    }

    @Override public void dispose() { font.dispose(); }
}
