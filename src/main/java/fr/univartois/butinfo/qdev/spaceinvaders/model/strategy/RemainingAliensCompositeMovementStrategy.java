package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;

/**
 * Composite qui change de variante lorsque le nombre d'aliens restants passe en dessous
 * d'un seuil : les aliens deviennent par exemple plus malins quand ils sont peu nombreux.
 */
public class RemainingAliensCompositeMovementStrategy extends AbstractCompositeMovementStrategy {

    private final int threshold;

    /**
     * Crée un nouveau composite basé sur le nombre d'aliens restants.
     *
     * @param threshold Le seuil : en dessous (strictement), la variante {@code few} est utilisée.
     * @param many La variante utilisée tant qu'il reste au moins {@code threshold} aliens.
     * @param few La variante utilisée quand il reste moins de {@code threshold} aliens.
     */
    public RemainingAliensCompositeMovementStrategy(int threshold, IMovementStrategy many,
            IMovementStrategy few) {
        super(many, few);
        this.threshold = threshold;
    }

    @Override
    protected IMovementStrategy selectStrategy(VaisseauAlien alien) {
        boolean few = alien.getGame().getNbRemainingAliens() < threshold;
        return strategies.get(few ? 1 : 0);
    }
}
