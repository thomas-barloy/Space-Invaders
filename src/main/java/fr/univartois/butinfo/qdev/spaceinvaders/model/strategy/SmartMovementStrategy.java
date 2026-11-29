package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;

public class SmartMovementStrategy implements IMovementStrategy {

    @Override
    public boolean computeStep(VaisseauAlien alien, long delta) {
        int limitMaxX = alien.getGame().getWidth() - alien.getWidth();
        double newX = alien.xProperty().get() + (alien.getHorizontalSpeed() * 1.25 * delta) / 1000;

        if ((newX < 0) || (newX > limitMaxX)) {
            alien.setHorizontalSpeed(-alien.getHorizontalSpeed());
            alien.setVerticalSpeed(alien.getVerticalSpeed() * 1.03);
            return false;
        }

        int limitMaxY = alien.getGame().getHeight() - alien.getHeight();
        double newY = alien.yProperty().get() + (alien.getVerticalSpeed() * 1.25 * delta) / 1000;
        if ((newY < 0) || (newY > limitMaxY)) {
            alien.getGame().alienReachedPlanet();
            return false;
        }

        alien.setX(newX);
        alien.setY(newY);
        return true;
    }
}
