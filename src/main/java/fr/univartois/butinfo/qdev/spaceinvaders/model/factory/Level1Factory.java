package fr.univartois.butinfo.qdev.spaceinvaders.model.factory;

import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.BasicMovementStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.BasicShootStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.IMovementStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.IShootStrategy;

/**
 * La classe Level1Factory crée les éléments du niveau 1 (le plus facile) :
 * une petite escadrille d'aliens qui ne tirent pas, se déplacent simplement et meurent en un coup.
 * Les bonus sont fréquents et plutôt des bonus de vie.
 *
 * @author Maxence Beauvais
 *
 * @version 0.2.0
 */
public class Level1Factory extends AbstractGameElementFactory {

    /**
     * Le nombre de rangées d'aliens de l'escadrille de ce niveau.
     */
    private static final int SQUADRON_ROWS = 2;

    /**
     * Le nombre de colonnes d'aliens de l'escadrille de ce niveau.
     */
    private static final int SQUADRON_COLUMNS = 4;

    /**
     * Le nombre de points de vie d'un alien de ce niveau.
     */
    private static final int ALIEN_LIFE = 1;

    /**
     * Le délai entre deux bonus (en millisecondes).
     */
    private static final long BONUS_TEMPORIZATION = 15_000;

    /**
     * La probabilité qu'un bonus soit un bonus de vie.
     */
    private static final double LIFE_BONUS_PROBABILITY = 0.7;

    @Override
    protected IMovementStrategy createMovementStrategy() {
        return new BasicMovementStrategy();
    }

    @Override
    protected IShootStrategy createShootStrategy() {
        return new BasicShootStrategy();
    }

    @Override
    protected int getAlienLife() {
        return ALIEN_LIFE;
    }

    @Override
    protected double getLifeBonusProbability() {
        return LIFE_BONUS_PROBABILITY;
    }

    @Override
    public int getSquadronRows() {
        return SQUADRON_ROWS;
    }

    @Override
    public int getSquadronColumns() {
        return SQUADRON_COLUMNS;
    }

    @Override
    public long getBonusTemporization() {
        return BONUS_TEMPORIZATION;
    }

}