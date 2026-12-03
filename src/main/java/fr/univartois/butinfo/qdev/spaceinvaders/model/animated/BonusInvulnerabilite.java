package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

/**
 * Un bonus qui rend le vaisseau du joueur invulnérable pendant quelques secondes.
 */
public class BonusInvulnerabilite extends AbstractBonus {

    /**
     * La durée (en ms) de l'invulnérabilité offerte par le bonus.
     */
    private static final long DUREE = 5000;

    public BonusInvulnerabilite(SpaceInvadersGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    @Override
    protected void apply(IAnimated vaisseau) {
        if (vaisseau.self() instanceof VaisseauJoueur joueur) {
            joueur.devenirInvulnerable(DUREE);
        }
    }

}
