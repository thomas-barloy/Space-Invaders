package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import java.util.Random;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;

public class RandomShootStrategy implements IShootStrategy {
    private final Random random = new Random();

    @Override
    public void tryToShoot(VaisseauAlien alien, long delta) {
        // Par exemple une chance sur 300 à chaque pas d'animation
        if (random.nextInt(300) == 0) {
            alien.getGame().alienFireShot(alien.getX() + alien.getWidth() / 2, alien.getY() + alien.getHeight());
        }
    }
}