package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.*;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

import java.util.List;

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
        this.shootStrategy = new ShootStrategy(
                List.of(new BasicShootStrategy(),new RandomShootStrategy(), new SmartShootStrategy() ));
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
        // This method is empty because the method from the parent class is called instead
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

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
