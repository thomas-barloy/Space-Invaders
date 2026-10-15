package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.scene.image.Image;




public class Tir extends AbstractAnimated {
    private static final int VITESSE_VERTICAL_TIR = -300;

    private SpaceInvadersGame game;
    public Tir (
            SpaceInvadersGame game,
            double xPosition, double yPosition, Sprite sprite) {

        super(game, xPosition, yPosition, sprite);
    }





    @Override
    public void setRotate(double rotate) {
        this.rotateProperty().set(rotate);
    }




    @Override
    public double getVerticalSpeed() {

        return -300;
    }



    @Override
    public ObjectProperty<Image> imageProperty() {

        return null;
    }

    @Override
    public void setDestroyed(boolean destroyed) {

    }

    @Override
    public boolean isDestroyed() {

        return false;
    }

    @Override
    public BooleanProperty destroyedProperty() {

        return null;
    }

    @Override
    public void onCreation() {

    }

    @Override
    public void onSpawn() {

    }

    @Override
    public boolean onStep(long delta) {
        if( !super.onStep(delta) ) {
            game.removeAnimated(this);
            return false;
        }
        return true;
    }

    @Override
    public boolean isCollidingWith(IAnimated other) {

        return false;
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        if (this.isCollidingWithVaisseauAlien(other)) {
            game.removeAnimated(this);
            game.removeAnimated(other);
        }
        if (this.isCollidingWithTir(other)) {
            game.removeAnimated(this);
            game.removeAnimated(other);
        }
        if (this.isCollidingWithVaisseau(other)) {
            game.removeAnimated(this);
            game.removeAnimated(other);
        }
    }

    @Override
    public boolean isCollidingWithVaisseauAlien(IAnimated other) {

        return false;
    }

    @Override
    public boolean isCollidingWithTir(IAnimated other) {

        return true;
    }

    @Override
    public boolean isCollidingWithVaisseau(IAnimated other) {

        return false;
    }

    @Override
    public void onDespawn() {

    }

    @Override
    public void onDestruction() {

    }

    @Override
    public IAnimated self() {

        return null;
    }

}


