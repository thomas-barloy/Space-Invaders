package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

public class VaisseauAlien extends AbstractAnimated{

    public VaisseauAlien(SpaceInvadersGame game, double xPosition, double yPosition, Sprite sprite){
        super(game, xPosition, yPosition, sprite);
        horizontalSpeed = 75;
        verticalSpeed = 1;
    }

    @Override
    public boolean onStep(long delta) {
        // On met à jour la position de l'objet sur l'axe x.
        int limitMaxX = game.getWidth() - getWidth();
        double newX = xPosition.get() + (getHorizontalSpeed() * delta) / 1000;
        if ((newX < 0) || (newX > limitMaxX)) {
            horizontalSpeed = -horizontalSpeed;
            verticalSpeed *= 1.02;
            return false;
        }

        // On met à jour la position de l'objet sur l'axe y.
        int limitMaxY = game.getHeight() - getHeight();
        double newY = yPosition.get() + (getVerticalSpeed() * delta) / 1000;
        if ((newY < 0) || (newY > limitMaxY)) {
            game.alienReachedPlanet();
            return false;
        }

        // L'objet peut être déplacé à sa nouvelle position.
        xPosition.set(newX);
        yPosition.set(newY);
        return true;
    }

    @Override
    public void onCollisionWith(IAnimated other) {

        if (this.isCollidingWithTir(other)) {
            game.removeAnimated(this);
            game.removeAnimated(other);
            game.alienIsDead(this);
        }
        if (this.isCollidingWithVaisseau(other)) {
            game.removeAnimated(this);
            game.removeAnimated(other);
            game.playerIsDead();
        }
    }

    @Override
    public boolean isCollidingWithVaisseauAlien(IAnimated other) {

        return true;
    }

    @Override
    public boolean isCollidingWithTir(IAnimated other) {

        return false;
    }

    @Override
    public boolean isCollidingWithVaisseau(IAnimated other) {

        return true;
    }

}
