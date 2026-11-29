package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;

/**
 * Composite qui applique une variante dans la première moitié (gauche) de l'écran et une
 * autre dans la seconde moitié (droite), selon la position du centre de l'alien.
 */
public class HalfScreenCompositeMovementStrategy extends AbstractCompositeMovementStrategy {

    /**
     * Crée un nouveau composite par moitié d'écran.
     *
     * @param left La variante appliquée dans la moitié gauche de l'écran.
     * @param right La variante appliquée dans la moitié droite de l'écran.
     */
    public HalfScreenCompositeMovementStrategy(IMovementStrategy left, IMovementStrategy right) {
        super(left, right);
    }

    @Override
    protected IMovementStrategy selectStrategy(VaisseauAlien alien) {
        double center = alien.getX() + alien.getWidth() / 2.0;
        return (center < alien.getGame().getWidth() / 2.0) ? strategies.get(0) : strategies.get(1);
    }
}
