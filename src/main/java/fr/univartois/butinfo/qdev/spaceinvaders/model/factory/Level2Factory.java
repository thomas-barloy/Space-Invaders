package fr.univartois.butinfo.qdev.spaceinvaders.model.factory;

import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.BasicMovementStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.HalfScreenCompositeMovementStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.IMovementStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.IShootStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.RandomShootStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.SmartMovementStrategy;

/**
 * La classe Level2Factory crée les éléments du niveau 2 (difficulté moyenne) :
 * davantage d'aliens, qui tirent au hasard, changent de déplacement selon la
 * moitié de l'écran où ils se trouvent et résistent à deux coups.
 *
 * @author Maxence Beauvais
 *
 * @version 0.2.0
 */
public class Level2Factory extends AbstractGameElementFactory {

    /**
     * Le nombre d'aliens de ce niveau.
     */
    private static final int ALIEN_COUNT = 4;

    /**
     * Le nombre de points de vie d'un alien de ce niveau.
     */
    private static final int ALIEN_LIFE = 2;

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
        return new RandomShootStrategy();
    }

    @Override
    protected int getAlienLife() {
        return ALIEN_LIFE;
    }

    @Override
    public int getAlienCount() {
        return ALIEN_COUNT;
    }

    @Override
    public long getBonusTemporization() {
        return BONUS_TEMPORIZATION;
    }

}