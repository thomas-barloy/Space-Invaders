package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

public class Tir extends AbstractAnimated {

    private static final int VITESSE_VERTICAL_TIR = -300;

    /**
     * Indique si ce tir a été lancé par un alien (sinon, il vient du joueur).
     */
    private final boolean fromAlien;

    public Tir(SpaceInvadersGame game, double xPosition, double yPosition, Sprite sprite, boolean fromAlien) {
        super(game, xPosition, yPosition, sprite);
        this.fromAlien = fromAlien;
        this.verticalSpeed = VITESSE_VERTICAL_TIR;
    }

    /**
     * Indique si ce tir a été lancé par un alien.
     *
     * @return {@code true} si le tir vient d'un alien, {@code false} s'il vient du joueur.
     */
    public boolean isFromAlien() {
        return fromAlien;
    }

    @Override
    public boolean onStep(long delta) {
        if (!super.onStep(delta)) {
            game.removeAnimated(this);
            return false;
        }
        return true;
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        if (isDestroyed() || other.isDestroyed()) {
            return;
        }
        if (!fromAlien && other.isAlien()) {
            // Un tir du joueur détruit les aliens.
            game.alienIsDead(other);
            game.removeAnimated(this);
        } else if (fromAlien && other.isVaisseau()) {
            // Un tir d'alien blesse le joueur, et disparaît.
            game.reducePlayerLife();
            game.removeAnimated(this);
        } else if (other instanceof Tir tir && tir.fromAlien != fromAlien) {
            // Un tir du joueur et un tir d'alien s'annulent.
            game.removeAnimated(other);
            game.removeAnimated(this);
        }
    }

    @Override
    public boolean isAlien() {
        return false;
    }

    @Override
    public boolean isTir() {
        return true;
    }

    @Override
    public boolean isVaisseau() {
        return false;
    }

}
