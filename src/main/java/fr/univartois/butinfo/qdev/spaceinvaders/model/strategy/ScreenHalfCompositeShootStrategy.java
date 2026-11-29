package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;

public class ScreenHalfCompositeShootStrategy implements IShootStrategy {

    private final IShootStrategy leftHalfStrategy;
    private final IShootStrategy rightHalfStrategy;

    public ScreenHalfCompositeShootStrategy(int width, IShootStrategy leftHalfStrategy, IShootStrategy rightHalfStrategy) {
        this.leftHalfStrategy = leftHalfStrategy;
        this.rightHalfStrategy = rightHalfStrategy;
    }

    @Override
    public void tryToShoot(VaisseauAlien alien, long delta) {
        // Selon les méthodes disponibles dans VaisseauAlien / AbstractAnimated :
        double screenWidth = alien.getGame().getWidth(); // ou alien.getBoardWidth() si protégé/encapsulé

        if (alien.getX() < screenWidth / 2.0) {
            leftHalfStrategy.tryToShoot(alien, delta);
        } else {
            rightHalfStrategy.tryToShoot(alien, delta);
        }
    }
}
