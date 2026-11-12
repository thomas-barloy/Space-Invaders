package fr.univartois.butinfo.qdev.spaceinvaders.model.state;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.Mur;
import fr.univartois.butinfo.qdev.spaceinvaders.view.ISpriteStore;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

/**
 * Un mur fissuré : le coup suivant le dégrade encore.
 */
public class MurFissure implements IEtatMur {

    private final ISpriteStore spriteStore;

    public MurFissure(ISpriteStore spriteStore) {
        this.spriteStore = spriteStore;
    }

    @Override
    public Sprite getSprite() {
        return spriteStore.getSprite("cracked-bricks");
    }

    @Override
    public void onHit(Mur mur) {
        mur.setEtat(new MurDelabre(spriteStore));
    }

}
