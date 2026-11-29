package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import java.util.Random;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;

/**
 * Stratégie de déplacement aléatoire : l'alien change parfois de direction.
 */
public class RandomMovementStrategy implements IMovementStrategy {

    private final Random random = new Random();

    @Override
    public boolean computeStep(VaisseauAlien alien, long delta) {
        // Une chance sur 120 par déplacement de changer de direction.
        if (random.nextInt(120) == 0) {
            alien.setHorizontalSpeed(-alien.getHorizontalSpeed());
        }

        int limitMaxX = alien.getGame().getWidth() - alien.getWidth();
        double newX = alien.xProperty().get() + (alien.getHorizontalSpeed() * delta) / 1000;
        if ((newX < 0) || (newX > limitMaxX)) {
            alien.setHorizontalSpeed(-alien.getHorizontalSpeed());
            alien.setVerticalSpeed(alien.getVerticalSpeed() * 1.02);
            return false;
        }

        int limitMaxY = alien.getGame().getHeight() - alien.getHeight();
        double newY = alien.yProperty().get() + (alien.getVerticalSpeed() * delta) / 1000;
        if ((newY < 0) || (newY > limitMaxY)) {
            alien.getGame().alienReachedPlanet();
            return false;
        }

        alien.setX(newX);
        alien.setY(newY);
        return true;
    }
}
