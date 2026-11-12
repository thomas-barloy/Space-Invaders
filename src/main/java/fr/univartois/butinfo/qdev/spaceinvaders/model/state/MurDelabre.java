package fr.univartois.butinfo.qdev.spaceinvaders.model.state;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.Mur;
import fr.univartois.butinfo.qdev.spaceinvaders.view.ISpriteStore;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

/**
 * Un mur presque détruit : le coup suivant le fait disparaître.
 */
public class MurDelabre implements IEtatMur {

    private final ISpriteStore spriteStore;

    public MurDelabre(ISpriteStore spriteStore) {
        this.spriteStore = spriteStore;
    }

    @Override
    public Sprite getSprite() {
        return spriteStore.getSprite("empty-bricks");
    }

    @Override
    public void onHit(Mur mur) {
        mur.detruire();
    }

}
