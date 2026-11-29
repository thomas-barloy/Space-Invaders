package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import java.util.Random;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;

/**
 * Composite qui choisit aléatoirement la variante de déplacement, et en change chaque
 * fois que l'alien atteint une extrémité de l'écran (pour éviter un déplacement
 * erratique).
 */
public class RandomCompositeMovementStrategy extends AbstractCompositeMovementStrategy {

    private final Random random = new Random();

    private int current;

    /**
     * Crée un nouveau composite à choix aléatoire.
     *
     * @param strategies Les variantes de déplacement.
     */
    public RandomCompositeMovementStrategy(IMovementStrategy... strategies) {
        super(strategies);
        this.current = random.nextInt(strategies.length);
    }

    @Override
    protected IMovementStrategy selectStrategy(VaisseauAlien alien) {
        return strategies.get(current);
    }

    @Override
    protected void afterStep(VaisseauAlien alien, boolean moved) {
        // Un pas non effectué signifie qu'un bord a été atteint : on change de variante.
        if (!moved && strategies.size() > 1) {
            // On tire parmi les autres variantes, pour que le changement soit réel.
            int next = random.nextInt(strategies.size() - 1);
            current = (next >= current) ? next + 1 : next;
        }
    }
}
