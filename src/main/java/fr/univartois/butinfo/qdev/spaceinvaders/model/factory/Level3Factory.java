package fr.univartois.butinfo.qdev.spaceinvaders.model.factory;

import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.BasicMovementStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.IMovementStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.IShootStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.RandomCompositeMovementStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.RandomMovementStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.RemainingAliensCompositeMovementStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.SmartMovementStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.RandomShootStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.ScreenHalfCompositeShootStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.SmartShootStrategy;

/**
 * La classe Level3Factory crée les éléments du niveau 3 (le plus difficile) :
 * une grande escadrille, dont les aliens tirent au hasard puis visent le joueur selon la moitié de l'écran, changent de déplacement et passent à
 * un déplacement rapide quand il en reste peu, et résistent à trois coups.
 * Les bonus sont rares et plutôt des bonus d'invulnérabilité.
 *
 * @author Maxence Beauvais
 *
 * @version 0.2.0
 */
public class Level3Factory extends AbstractGameElementFactory {

    /**
     * Le nombre de rangées d'aliens de l'escadrille de ce niveau.
     */
    private static final int SQUADRON_ROWS = 3;

    /**
     * Le nombre de colonnes d'aliens de l'escadrille de ce niveau.
     */
    private static final int SQUADRON_COLUMNS = 6;

    /**
     * Le nombre de points de vie d'un alien de ce niveau.
     */
    private static final int ALIEN_LIFE = 3;

    /**
     * Le nombre d'aliens restants en dessous duquel le déplacement s'accélère.
     */
    private static final int FEW_ALIENS_THRESHOLD = 3;

    /**
     * Le délai entre deux bonus (en millisecondes).
     */
    private static final long BONUS_TEMPORIZATION = 30_000;

    /**
     * La probabilité qu'un bonus soit un bonus de vie.
     */
    private static final double LIFE_BONUS_PROBABILITY = 0.3;

    @Override
    protected IMovementStrategy createMovementStrategy() {
        return new RemainingAliensCompositeMovementStrategy(FEW_ALIENS_THRESHOLD,
                new RandomCompositeMovementStrategy(new BasicMovementStrategy(),
                        new SmartMovementStrategy(), new RandomMovementStrategy()),
                new SmartMovementStrategy());
    }

    @Override
    protected IShootStrategy createShootStrategy() {
        // Les aliens tirent au hasard sur une moitié de l'écran, et visent sur l'autre.
        return new ScreenHalfCompositeShootStrategy(getGame().getWidth(),
                new RandomShootStrategy(), new SmartShootStrategy());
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