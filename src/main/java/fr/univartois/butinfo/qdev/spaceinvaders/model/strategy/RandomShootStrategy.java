package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import java.util.Random;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;

/**
 * Stratégie d'attaque aléatoire pour les aliens.
 */
public class RandomShootStrategy implements IShootStrategy {
    private final Random random = new Random();

    /**
     * Tire un projectile de l'alien avec une chance sur 300 à chaque déplacement.
     * @param alien L'alien qui tire
     * @param delta le temps écoulé depuis le dernier déplacement
     */
    @Override
    public void tryToShoot(VaisseauAlien alien, long delta) {
        if (random.nextInt(300) == 0) {
            alien.getGame().alienFireShot(alien.getX() + alien.getWidth() / 2, alien.getY() + alien.getHeight());
        }
    }
}