package fr.univartois.butinfo.qdev.spaceinvaders.model.state;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.Mur;
import fr.univartois.butinfo.qdev.spaceinvaders.view.ISpriteStore;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

/**
 * Un mur intact : le premier coup le fissure.
 */
public class MurIntact implements IEtatMur {

    private final ISpriteStore spriteStore;

    public MurIntact(ISpriteStore spriteStore) {
        this.spriteStore = spriteStore;
    }

    @Override
    public Sprite getSprite() {
        return spriteStore.getSprite("bricks");
    }

    @Override
    public void onHit(Mur mur) {
        mur.setEtat(new MurFissure(spriteStore));
    }

}
