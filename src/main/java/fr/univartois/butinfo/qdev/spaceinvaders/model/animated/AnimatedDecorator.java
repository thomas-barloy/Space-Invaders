package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

public abstract class AnimatedDecorator implements IAnimated {

    protected IAnimated decoratedAnimated;

    protected AnimatedDecorator(IAnimated decoratedAnimated) {
        this.decoratedAnimated = decoratedAnimated;
    }

    @Override
    public int getX() {
        return decoratedAnimated.getX();
    }

    @Override
    public void setX(double x) {
        decoratedAnimated.setX(x);
    }

    @Override
    public int getY() {
        return decoratedAnimated.getY();
    }

    @Override
    public void setY(double y) {
        decoratedAnimated.setY(y);
    }

    @Override
    public int getWidth() {
        return decoratedAnimated.getWidth();
    }

    @Override
    public int getHeight() {
        return decoratedAnimated.getHeight();
    }

    @Override
    public Sprite getSprite() {
        return decoratedAnimated.getSprite();
    }

    @Override
    public void setSprite(Sprite sprite) {
        decoratedAnimated.setSprite(sprite);
    }

    @Override
    public boolean onStep(long timestamp) {
        return decoratedAnimated.onStep(timestamp);
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        decoratedAnimated.onCollisionWith(other);
    }

    @Override
    public void collideWithAlien(VaisseauAlien alien) {
        decoratedAnimated.collideWithAlien(alien);
    }

    @Override
    public void collideWithShot(Tir shot) {
        decoratedAnimated.collideWithShot(shot);
    }

    @Override
    public IAnimated self() {
        return decoratedAnimated.self();
    }
}
