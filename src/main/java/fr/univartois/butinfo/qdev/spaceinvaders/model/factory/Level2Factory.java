package fr.univartois.butinfo.qdev.spaceinvaders.model.factory;

import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.BasicMovementStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.BasicShootStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.HalfScreenCompositeMovementStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.IMovementStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.IShootStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.RandomCompositeShootStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.RandomShootStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.SmartMovementStrategy;

/**
 * La classe Level2Factory crée les éléments du niveau 2 (difficulté moyenne) :
 * une escadrille plus grande, dont les aliens alternent entre ne pas tirer et tirer au hasard, changent de déplacement selon la
 * moitié de l'écran où ils se trouvent et résistent à deux coups.
 *
 * @author Maxence Beauvais
 *
 * @version 0.2.0
 */
public class Level2Factory extends AbstractGameElementFactory {

    /**
     * Le nombre de rangées d'aliens de l'escadrille de ce niveau.
     */
    private static final int SQUADRON_ROWS = 3;

    /**
     * Le nombre de colonnes d'aliens de l'escadrille de ce niveau.
     */
    private static final int SQUADRON_COLUMNS = 5;

    /**
     * Le nombre de points de vie d'un alien de ce niveau.
     */
    private static final int ALIEN_LIFE = 2;

    /**
     * Le délai entre deux changements de variante de tir (en millisecondes).
     */
    private static final long SHOOT_CHANGE_DELAY = 3_000;

    /**
     * Le délai entre deux bonus (en millisecondes).
     */
    private static final long BONUS_TEMPORIZATION = 20_000;

    @Override
    protected IMovementStrategy createMovementStrategy() {
        return new HalfScreenCompositeMovementStrategy(new BasicMovementStrategy(),
                new SmartMovementStrategy());
    }

    @Override
    protected IShootStrategy createShootStrategy() {
        // La variante de tir change régulièrement, entre ne pas tirer et tirer au hasard.
        return new RandomCompositeShootStrategy(SHOOT_CHANGE_DELAY,
                new BasicShootStrategy(), new RandomShootStrategy());
    }

    @Override
    protected int getAlienLife() {
        return ALIEN_LIFE;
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