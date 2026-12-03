package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

/**
 * Un bonus : un objet qui descend en ligne droite et s'applique au joueur
 * lorsqu'il touche son vaisseau.
 */
public abstract class AbstractBonus extends AbstractAnimated {

    /**
     * La vitesse de chute (en pixels par seconde).
     */
    private static final double VITESSE_CHUTE = 80;

    protected AbstractBonus(SpaceInvadersGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
        this.verticalSpeed = VITESSE_CHUTE;
    }

    /**
     * Applique l'effet du bonus.
     *
     * @param vaisseau Le vaisseau du joueur qui a attrapé le bonus.
     */
    protected abstract void apply(IAnimated vaisseau);

    @Override
    public boolean onStep(long delta) {
        if (!super.onStep(delta)) {
            // Le bonus a atteint le bas de l'écran sans être attrapé.
            game.removeAnimated(this);
            return false;
        }
        return true;
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        if (isDestroyed() || other.isDestroyed() || !other.isVaisseau()) {
            return;
        }
        apply(other);
        game.removeAnimated(this);
    }

    @Override
    public boolean isAlien() {
        return false;
    }

    @Override
    public boolean isTir() {
        return false;
    }

    @Override
    public boolean isVaisseau() {
        return false;
    }

}
