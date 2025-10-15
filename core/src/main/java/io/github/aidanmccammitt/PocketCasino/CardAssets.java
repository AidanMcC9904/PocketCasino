package io.github.aidanmccammitt.PocketCasino;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.Texture;

public final class CardAssets {
    private CardAssets() {}
    public static final String DIR  = "cards/";
    public static final String BACK = DIR + "blue2.png";

    public static void queueLoad(AssetManager m) {
        for (Suit s : Suit.values())
            for (Rank r : Rank.values())
                m.load(pathFor(s, r), Texture.class);
        m.load(BACK, Texture.class);
    }

    public static String pathFor(Suit s, Rank r) {
        return DIR + s.name().toLowerCase() + "_" + r.filePart() + ".png";
    }

    public static Texture get(AssetManager m, Card c) {
        return m.get(pathFor(c.getSuit(), c.getRank()), Texture.class);
    }

    public static Texture back(AssetManager m) { return m.get(BACK, Texture.class); }
}
