package fr.univartois.butinfo.qdev.spaceinvaders.model.decorator;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.scene.image.Image;

/**
 * La classe {@link AbstractAnimatedDecorator} est la classe de base de tous les
 * décorateurs d'objets animés.
 * Par défaut, toutes les opérations sont déléguées à l'objet décoré.
 */
public abstract class AbstractAnimatedDecorator implements IAnimated {

    /**
     * L'objet animé décoré.
     */
    protected final IAnimated decorated;

    /**
     * Crée une nouvelle instance de AbstractAnimatedDecorator.
     *
     * @param decorated L'objet animé à décorer.
     */
    protected AbstractAnimatedDecorator(IAnimated decorated) {
        this.decorated = decorated;
    }

    @Override
    public int getWidth() {
        return decorated.getWidth();
    }

    @Override
    public int getHeight() {
        return decorated.getHeight();
    }

    @Override
    public void setX(double xPosition) {
        decorated.setX(xPosition);
    }

    @Override
    public int getX() {
        return decorated.getX();
    }

    @Override
    public DoubleProperty xProperty() {
        return decorated.xProperty();
    }

    @Override
    public void setY(double yPosition) {
        decorated.setY(yPosition);
    }

    @Override
    public int getY() {
        return decorated.getY();
    }

    @Override
    public DoubleProperty yProperty() {
        return decorated.yProperty();
    }

    @Override
    public void setRotate(double rotate) {
        decorated.setRotate(rotate);
    }

    @Override
    public double getRotate() {
        return decorated.getRotate();
    }

    @Override
    public DoubleProperty rotateProperty() {
        return decorated.rotateProperty();
    }

    @Override
    public void setHorizontalSpeed(double speed) {
        decorated.setHorizontalSpeed(speed);
    }

    @Override
    public double getHorizontalSpeed() {
        return decorated.getHorizontalSpeed();
    }

    @Override
    public void setVerticalSpeed(double speed) {
        decorated.setVerticalSpeed(speed);
    }

    @Override
    public double getVerticalSpeed() {
        return decorated.getVerticalSpeed();
    }

    @Override
    public void setSprite(Sprite sprite) {
        decorated.setSprite(sprite);
    }

    @Override
    public Sprite getSprite() {
        return decorated.getSprite();
    }

    @Override
    public ObjectProperty<Sprite> spriteProperty() {
        return decorated.spriteProperty();
    }

    @Override
    public ObjectProperty<Image> imageProperty() {
        return decorated.imageProperty();
    }

    @Override
    public void setDestroyed(boolean destroyed) {
        decorated.setDestroyed(destroyed);
    }

    @Override
    public boolean isDestroyed() {
        return decorated.isDestroyed();
    }

    @Override
    public BooleanProperty destroyedProperty() {
        return decorated.destroyedProperty();
    }

    @Override
    public void onCreation() {
        decorated.onCreation();
    }

    @Override
    public void onSpawn() {
        decorated.onSpawn();
    }

    @Override
    public boolean onStep(long timeDelta) {
        return decorated.onStep(timeDelta);
    }

    @Override
    public boolean isCollidingWith(IAnimated other) {
        return decorated.isCollidingWith(other);
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        decorated.onCollisionWith(other);
    }

    @Override
    public boolean isAlien() {
        return decorated.isAlien();
    }

    @Override
    public boolean isTir() {
        return decorated.isTir();
    }

    @Override
    public boolean isVaisseau() {
        return decorated.isVaisseau();
    }

    @Override
    public boolean isMur() {
        return decorated.isMur();
    }

    @Override
    public boolean isVulnerable() {
        return decorated.isVulnerable();
    }

    @Override
    public void onHit() {
        decorated.onHit();
    }

    @Override
    public void onDespawn() {
        decorated.onDespawn();
    }

    @Override
    public void onDestruction() {
        decorated.onDestruction();
    }

    /**
     * Retourne toujours l'objet « de base », en traversant toutes les couches
     * de décorateurs
     */
    @Override
    public IAnimated self() {
        return decorated.self();
    }

    @Override
    public int hashCode() {
        return self().hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof IAnimated other) && (other.self() == self());
    }

}
