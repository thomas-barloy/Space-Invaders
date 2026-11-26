package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import java.util.List;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;

/**
 * Composant composite (patron Composite) regroupant plusieurs variantes de déplacement.
 * Il s'utilise exactement comme une seule {@link IMovementStrategy} : à chaque pas, le
 * déplacement est délégué à la variante désignée par {@link #selectStrategy}.
 * Les sous-classes définissent seulement la politique de choix de la variante.
 * Chaque alien doit avoir sa propre instance (le composite peut avoir un état).
 */
public abstract class AbstractCompositeMovementStrategy implements IMovementStrategy {

    /** Les variantes de déplacement parmi lesquelles choisir. */
    protected final List<IMovementStrategy> strategies;

    /**
     * Crée un nouveau composite.
     *
     * @param strategies Les variantes de déplacement (au moins une).
     */
    protected AbstractCompositeMovementStrategy(IMovementStrategy... strategies) {
        if (strategies.length == 0) {
            throw new IllegalArgumentException("Au moins une variante est nécessaire");
        }
        this.strategies = List.of(strategies);
    }

    @Override
    public final boolean computeStep(VaisseauAlien alien, long delta) {
        IMovementStrategy current = selectStrategy(alien);
        boolean moved = current.computeStep(alien, delta);
        afterStep(alien, moved);
        return moved;
    }

    /**
     * Choisit la variante à appliquer pour le prochain pas de l'alien donné.
     *
     * @param alien L'alien à déplacer.
     *
     * @return La variante à appliquer.
     */
    protected abstract IMovementStrategy selectStrategy(VaisseauAlien alien);

    /**
     * Permet de mettre à jour l'état du composite après un pas.
     * Par défaut, ne fait rien.
     *
     * @param alien L'alien qui vient d'être déplacé.
     * @param moved Si l'alien s'est effectivement déplacé (faux s'il a atteint un bord).
     */
    protected void afterStep(VaisseauAlien alien, boolean moved) {
        // Rien par défaut.
    }
}
