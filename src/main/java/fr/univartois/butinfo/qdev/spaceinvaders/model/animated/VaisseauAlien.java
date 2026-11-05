package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.BasicMovementStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.BasicShootStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.IMovementStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.IShootStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

public class VaisseauAlien extends AbstractAnimated {

    private final IMovementStrategy movementStrategy;
    private final IShootStrategy shootStrategy;

    public VaisseauAlien(SpaceInvadersGame game, double xPosition, double yPosition, Sprite sprite,
            IMovementStrategy movementStrategy, IShootStrategy shootStrategy) {
        super(game, xPosition, yPosition, sprite);
        this.horizontalSpeed = 75;
        this.verticalSpeed = 15;
        this.movementStrategy = movementStrategy;
        this.shootStrategy = shootStrategy;
    }

    public VaisseauAlien(SpaceInvadersGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
        this.horizontalSpeed = 75;
        this.verticalSpeed = 15;
        this.movementStrategy = new BasicMovementStrategy();
        this.shootStrategy = new BasicShootStrategy();
    }

    public SpaceInvadersGame getGame() {
        return game;
    }

    @Override
    public boolean onStep(long delta) {
        boolean moved = movementStrategy.computeStep(this, delta);
        shootStrategy.tryToShoot(this, delta);
        return moved;
    }

    @Override
    public void onCollisionWith(IAnimated other) {

    }

    @Override
    public boolean isAlien() {
        return true;
    }

    @Override
    public boolean isTir() {
        return false;
    }

    @Override
    public boolean isVaisseau() {
        return false;
    }
}
