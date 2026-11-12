package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

/**
 * Un bonus qui donne un point de vie supplémentaire au joueur.
 */
public class BonusVie extends AbstractBonus {

    public BonusVie(SpaceInvadersGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    @Override
    protected void apply(IAnimated vaisseau) {
        game.addPlayerLife();
    }

}
