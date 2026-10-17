package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

public class Tir extends AbstractAnimated {

    private static final int VITESSE_VERTICAL_TIR = -300;

    public Tir(SpaceInvadersGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
        this.verticalSpeed = VITESSE_VERTICAL_TIR;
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
        if (other.isAlien()) {
            game.alienIsDead(other);
            game.removeAnimated(this);
        }
        if (other.isTir()) {
            game.removeAnimated(other);
            game.removeAnimated(this);
        }
        if (other.isVaisseau()) {
            game.reducePlayerLife();
        }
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